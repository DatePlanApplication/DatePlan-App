package mayckgomes.com.dateplan.utils

import kotlinx.coroutines.delay

suspend fun TryEverySecond(
    body: () -> Boolean,
    onSucess: () -> Unit,
    onError: () -> Unit
){

    while (true){

        if (body()){

            onSucess()

            break

        }else{

            onError()

        }

        delay(1000)

    }

}