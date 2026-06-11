package mayckgomes.com.dateplan.core.utils

import platform.Foundation.NSBundle

class GetVersionIOS : GetVersion {

    override fun getVersion(): String {
        return NSBundle.mainBundle.infoDictionary
        ?.get("CFBundleShortVersionString") as? String ?: "Unknown"
    }

    override fun getBuildCode(): Int {
        return NSBundle.mainBundle.infoDictionary
            ?.get("CFBundleVersion") as? Int ?: 0
    }

}