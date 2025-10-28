package mayckgomes.com.dateplan.domain.compromissos

import android.app.AlarmManager
import android.content.Context
import android.os.Build
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import mayckgomes.com.dateplan.domain.models.date.CompromissoResponse
import mayckgomes.com.dateplan.domain.repository.CompromissosDataBase
import mayckgomes.com.dateplan.domain.repository.ScheduledCompromissosDataBase
import mayckgomes.com.dateplan.domain.repository.UserTimeNotification
import mayckgomes.com.dateplan.domain.useCases.compromissos.ScheduleCompromissosInterface
import mayckgomes.com.dateplan.utils.DateParse
import mayckgomes.com.dateplan.utils.TimeParse
import mayckgomes.com.dateplan.utils.generatePendingIntent
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import kotlin.time.ExperimentalTime

class ScheduleCompromissosAndroid(
    private val repositoryNotification: UserTimeNotification,
    private val repository: ScheduledCompromissosDataBase,
    private val context: Context
): ScheduleCompromissosInterface, KoinComponent {

    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    @OptIn(ExperimentalTime::class)
    override fun setCompromissoAlarm(compromissos: List<CompromissoResponse>) {

        CoroutineScope(Dispatchers.Default).launch {

            compromissos.forEach { compromisso ->

                val date = DateParse(compromisso.data)
                val time = TimeParse(compromisso.hora)

                val timeInMili = LocalDateTime(date, time)
                    .toInstant(TimeZone.currentSystemDefault())
                    .toEpochMilliseconds()

                // se é no futuro
                if (timeInMili > System.currentTimeMillis()){

                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()) {

                        // Lembrete
                        val antecipacao = repositoryNotification.getTimeNotificationInMiliseconds()
                        val lembreteTime = timeInMili - antecipacao


                        if (lembreteTime > System.currentTimeMillis()) {


                            val pendingIntentAntecipado = generatePendingIntent(
                                context = context,
                                id = compromisso.id,
                                titulo = compromisso.titulo,
                                isAnteciped = true,
                                timeForAlarm = repositoryNotification.getTimeNotificationInString()
                            )

                            if (compromisso.id in repository.getScheduledCompromissosHistory()){

                                alarmManager.cancel(pendingIntentAntecipado)
                                Log.d("alarm", "pendingIntentAntecipado: cancelado")
                            }

                            scheduleNotification(
                                context,
                                pendingIntent = pendingIntentAntecipado,
                                timeInMillis = lembreteTime
                            )
                            Log.d("alarm", "pendingIntentAntecipado: Criado")
                            repository.addScheduledCompromisso(compromisso.copy(id = compromisso.id))

                        }

                        // id tem 1000 somado, para se diferenciar
                        val pendingIntent = generatePendingIntent(
                            context = context,
                            id = compromisso.id,
                            titulo = compromisso.titulo,
                        )

                        if ((compromisso.id + 1000) in repository.getScheduledCompromissosHistory()){

                            alarmManager.cancel(pendingIntent)
                            Log.d("alarm", "pendingIntent: cancelado")

                        }

                        scheduleNotification(
                            context,
                            pendingIntent = pendingIntent,
                            timeInMillis = timeInMili
                        )

                        Log.d("alarm", "pendingIntent: Criado")
                        repository.addScheduledCompromisso(compromisso.copy(id = compromisso.id + 1000))

                    } else {
                        Log.d("alarm", "setCompromissoAlarm: não permitido")
                    }
                }
            }
        }
    }

    override fun deleteSingleCompromissoAlarm(id: Int, titulo: String) {

        CoroutineScope(Dispatchers.Default).launch{

            try {

                val pendingIntent = generatePendingIntent(
                    context = context,
                    id = id,
                    titulo = titulo
                )

                val pendingIntentAnteciped = generatePendingIntent(
                    context = context,
                    id = id,
                    titulo = titulo,
                    isAnteciped = true,
                    timeForAlarm = repositoryNotification.getTimeNotificationInString()
                )

                alarmManager.cancel(pendingIntent)

                Log.d("alarm", "pendingIntent: cancelado")

                alarmManager.cancel(pendingIntentAnteciped)

                Log.d("alarm", "pendingIntentAntecipado: cancelado")

            } catch (_: Exception){

                Log.d("alarm", "deleteSingleCompromissoAlarm: Não foi possivel deletar esse alarm")

            }

        }
    }

    override fun deleteAllCompromissoAlarm() {

        val db = inject<CompromissosDataBase>().value

        val compromissos = db.data.value

        CoroutineScope(Dispatchers.IO).launch {

            db.getAll()

            compromissos.forEach {

                deleteSingleCompromissoAlarm(it.id,it.titulo)

            }
        }

    }

    @OptIn(ExperimentalTime::class)
    override fun setSingleCompromissoAlarm(compromisso: CompromissoResponse) {

        CoroutineScope(Dispatchers.Default).launch{

            val date = DateParse(compromisso.data)
            val time = TimeParse(compromisso.hora)

            val timeInMili = LocalDateTime(date, time)
                .toInstant(TimeZone.currentSystemDefault())
                .toEpochMilliseconds()

            // se é no futuro
            if (timeInMili > System.currentTimeMillis()) {


                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()) {

                    // Lembrete
                    val antecipacao = repositoryNotification.getTimeNotificationInMiliseconds()
                    val lembreteTime = timeInMili - antecipacao


                    if (lembreteTime > System.currentTimeMillis()) {


                        val pendingIntentAntecipado = generatePendingIntent(
                            context = context,
                            id = compromisso.id,
                            titulo = compromisso.titulo,
                            isAnteciped = true,
                            timeForAlarm = repositoryNotification.getTimeNotificationInString()
                        )

                        if (compromisso.id in repository.getScheduledCompromissosHistory()) {

                            alarmManager.cancel(pendingIntentAntecipado)
                            Log.d("alarm", "pendingIntentAntecipado: cancelado")
                        }

                        scheduleNotification(
                            context,
                            pendingIntent = pendingIntentAntecipado,
                            timeInMillis = lembreteTime
                        )
                        Log.d("alarm", "pendingIntentAntecipado: Criado")
                        repository.addScheduledCompromisso(compromisso.copy(id = compromisso.id))

                    }

                    // id tem 1000 somado, para se diferenciar
                    val pendingIntent = generatePendingIntent(
                        context = context,
                        id = compromisso.id,
                        titulo = compromisso.titulo,
                    )

                    if ((compromisso.id + 1000) in repository.getScheduledCompromissosHistory()) {

                        alarmManager.cancel(pendingIntent)
                        Log.d("alarm", "pendingIntent: cancelado")

                    }

                    scheduleNotification(
                        context,
                        pendingIntent = pendingIntent,
                        timeInMillis = timeInMili
                    )

                    Log.d("alarm", "pendingIntent: Criado")
                    repository.addScheduledCompromisso(compromisso.copy(id = compromisso.id + 1000))

                } else {
                    Log.d("alarm", "setCompromissoAlarm: não permitido")
                }
            }

        }

    }
}