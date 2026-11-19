package mayckgomes.com.dateplan.core.utils

import platform.Foundation.NSBundle

class GetVersionIOS : GetVersion {

    override fun getVersion(): String {
        return NSBundle.mainBundle.infoDictionary
            ?.get("CFBundleShortVersionString") as? String ?: "Unknown"
    }

    override fun getBuildCode(): Int {
        // CFBundleVersion é String no Info.plist; "as? Int" sempre dava null (0).
        return (NSBundle.mainBundle.infoDictionary
            ?.get("CFBundleVersion") as? String)?.toIntOrNull() ?: 0
    }

}
