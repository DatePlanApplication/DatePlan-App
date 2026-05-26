package mayckgomes.com.dateplan.core.utils

import kotlinx.coroutines.delay

suspend fun tryEverySecond(
    body: () -> Boolean,
    onSucess: () -> Unit,
    onError: () -> Unit
) {

    while (true) {

        if (body()) {

            onSucess()

            break

        } else {

            onError()

        }

        delay(1000)

    }

}