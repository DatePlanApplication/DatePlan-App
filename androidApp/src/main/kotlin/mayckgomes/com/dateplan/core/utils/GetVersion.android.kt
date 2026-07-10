package mayckgomes.com.dateplan.core.utils

import mayckgomes.com.dateplan.BuildConfig

class GetVersionAndroid() : GetVersion {

    override fun getVersion(): String = BuildConfig.VERSION_NAME
    override fun getBuildCode(): Int =  BuildConfig.VERSION_CODE
}