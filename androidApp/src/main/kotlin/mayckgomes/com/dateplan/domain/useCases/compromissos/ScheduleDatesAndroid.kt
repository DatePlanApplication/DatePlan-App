package mayckgomes.com.dateplan.domain.useCases.compromissos

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.compose.ui.util.fastAny
import androidx.compose.ui.util.fastForEach
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import mayckgomes.com.dateplan.core.utils.DateParse
import mayckgomes.com.dateplan.core.utils.TimeParse
import mayckgomes.com.dateplan.core.utils.generatePendingIntent
import mayckgomes.com.dateplan.domain.models.date.DateResponse
import mayckgomes.com.dateplan.domain.repository.ScheduledDateDataBase
import mayckgomes.com.dateplan.domain.repository.UserTimeNotificationRepository
import mayckgomes.com.dateplan.domain.useCases.dates.ScheduleDatesInterface
import org.koin.core.component.KoinComponent
import kotlin.time.ExperimentalTime


class ScheduleDatesAndroid(
    private val repositoryNotification: UserTimeNotificationRepository,
    private val repository: ScheduledDateDataBase,
    private val context: Context
) : ScheduleDatesInterface, KoinComponent {

    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    @SuppressLint("MissingPermission")
    override fun setDateAlarm(compromissos: List<DateResponse>) {

        CoroutineScope(Dispatchers.IO).launch {

            compromissos.forEach { compromisso ->

                setSingleDateAlarm(compromisso)

            }
        }
    }

    @SuppressLint("MissingPermission")
    override fun deleteSingleDateAlarm(idDate: Long, titulo: String) {

        CoroutineScope(Dispatchers.IO).launch {

            try {

                val alarms = repository.getScheduledDateByDateId(idDate)

                alarms.forEach { alarm ->

                    val pendingIntent = generatePendingIntent(
                        context = context,
                        id = alarm.id.toInt(),
                        titulo = titulo,
                        isAnteciped = alarm.isAnteciped
                    )

                    alarmManager.cancel(pendingIntent)

                    Log.d("Alarm", "deleteSingleDateAlarm idDate = $idDate: cancelado")
                }

            } catch (_: Exception) {

                Log.d("Alarm", "deleteSingleDateAlarm: Não foi possivel deletar esse Alarm")

            }

        }
    }

    @SuppressLint("MissingPermission")
    override fun deleteSingleAlarm(idAlarm: Int, titulo: String) {

        try {

            val pendingIntent = generatePendingIntent(
                context = context,
                id = idAlarm,
                titulo = titulo
            )

            alarmManager.cancel(pendingIntent)

            Log.d("Alarm", "deleteSingleDateAlarm idAlarm = $idAlarm: cancelado")

        } catch (_: Exception) {

            Log.d("Alarm", "deleteSingleDateAlarm: Não foi possivel deletar esse Alarm")

        }

    }

    @SuppressLint("MissingPermission")
    override fun deleteAllDateAlarm() {

        CoroutineScope(Dispatchers.IO).launch {

            val dates = repository.getAll()

            dates.forEach {

                deleteSingleDateAlarm(it.id, it.title)

            }
        }

    }


    @SuppressLint("MissingPermission")
    @OptIn(ExperimentalTime::class)
    override suspend fun setSingleDateAlarm(compromisso: DateResponse) {

        val date = DateParse(compromisso.date)
        val time = TimeParse(compromisso.time)

        val timeInMili = LocalDateTime(date, time)
            .toInstant(TimeZone.currentSystemDefault())
            .toEpochMilliseconds()

        val antecipacao = repositoryNotification.getTimeNotificationInMiliseconds()

        Log.d("Alarm", "antecipação = ${antecipacao / 60000} minutos: ")

        val antecipedTime = timeInMili - antecipacao

        val alarmByDb = repository.getScheduledDateByDateId(compromisso.id)

        val haveAnteciped = alarmByDb.fastAny { it.isAnteciped }

        Log.d("alarm", "haveAnteciped: $haveAnteciped ")

        if (alarmByDb.isNotEmpty()) {

            if (!haveAnteciped && System.currentTimeMillis() < antecipedTime) {

                val alarmIdAnteciped = repository.addScheduledDate(
                    id = compromisso.id,
                    title = compromisso.title,
                    date = compromisso.date,
                    time = compromisso.time,
                    isAnteciped = true
                )
                val pendingIntentAnteciped = generatePendingIntent(
                    context = context,
                    id = alarmIdAnteciped.toInt(),
                    titulo = compromisso.title,
                    isAnteciped = true,
                    timeForAlarm = repositoryNotification.getTimeNotificationInString()
                )
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()) {
                    scheduleNotification(context, pendingIntentAnteciped, antecipedTime)
                    Log.d("Alarm", "setSingleAlarm id = $alarmIdAnteciped isAnteciped: agendado")
                }
            }

            Log.d("Alarm", "alarm db list: ${alarmByDb.size}")

            alarmByDb.fastForEach  { alarm ->

                deleteSingleAlarm(alarm.id.toInt(), alarm.title)

                val time = if (alarm.isAnteciped) antecipedTime else timeInMili

                if (System.currentTimeMillis() < time) {

                    val pendingIntent = generatePendingIntent(
                        context = context,
                        id = alarm.id.toInt(),
                        titulo = compromisso.title,
                        isAnteciped = alarm.isAnteciped,
                        timeForAlarm = repositoryNotification.getTimeNotificationInString()
                    )

                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()) {
                        scheduleNotification(
                            context = context,
                            pendingIntent = pendingIntent,
                            timeInMillis = time
                        )

                        Log.d(
                            "Alarm",
                            "setSingleAlarm idAlarm = ${alarm.id} idDate = ${alarm.idDate} isanteciped = ${alarm.isAnteciped} : reagendado"
                        )

                    }

                } else {

                    repository.deleteById(alarm.id.toInt())

                    Log.d(
                        "Alarm",
                        "setSingleAlarm id = ${alarm.id} idDate = ${alarm.idDate} isanteciped = ${alarm.isAnteciped} : invalido"
                    )

                }

            }

        } else {

            if (System.currentTimeMillis() < antecipedTime) {

                val alarmIdAnteciped = repository.addScheduledDate(
                    id = compromisso.id,
                    title = compromisso.title,
                    date = compromisso.date,
                    time = compromisso.time,
                    isAnteciped = true
                )

                val pendingIntentAnteciped = generatePendingIntent(
                    context = context,
                    id = alarmIdAnteciped.toInt(),
                    titulo = compromisso.title,
                    isAnteciped = true,
                    timeForAlarm = repositoryNotification.getTimeNotificationInString()
                )

                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()) {
                    scheduleNotification(
                        context = context,
                        pendingIntent = pendingIntentAnteciped,
                        timeInMillis = antecipedTime
                    )

                    Log.d(
                        "Alarm",
                        "setSingleAlarm id = ${alarmIdAnteciped} idDate = ${compromisso.id} isAnteciped: agendado"
                    )

                } else {

                    Log.d(
                        "Alarm",
                        "setSingleAlarm id = ${alarmIdAnteciped} idDate = ${compromisso.id} isAnteciped: invalido"
                    )

                }
            }

            if (System.currentTimeMillis() < timeInMili) {

                val alarmId = repository.addScheduledDate(
                    id = compromisso.id,
                    title = compromisso.title,
                    date = compromisso.date,
                    time = compromisso.time,
                    isAnteciped = false
                )

                val pendingIntent = generatePendingIntent(
                    context = context,
                    id = alarmId.toInt(),
                    titulo = compromisso.title,
                    isAnteciped = false,
                    timeForAlarm = repositoryNotification.getTimeNotificationInString()
                )

                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()) {
                    scheduleNotification(
                        context = context,
                        pendingIntent = pendingIntent,
                        timeInMillis = timeInMili
                    )

                    Log.d(
                        "Alarm",
                        "setSingleAlarm id = ${alarmId} idDate = ${compromisso.id} : agendado"
                    )

                } else {

                    Log.d(
                        "Alarm",
                        "setSingleAlarm id = ${alarmId} idDate = ${compromisso.id} : invalido"
                    )

                }
            }

        }
    }
}