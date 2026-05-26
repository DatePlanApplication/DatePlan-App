package mayckgomes.com.dateplan.core.utils

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class Counter {

    fun start(
        onTimeTarget: () -> Unit,
        target: Int
    ) {

        val initial = 0
        var actual = initial

        CoroutineScope(Dispatchers.Default).launch {

            while (actual != target) {

                delay(1000)

                actual++

            }

            onTimeTarget()

        }

    }

}