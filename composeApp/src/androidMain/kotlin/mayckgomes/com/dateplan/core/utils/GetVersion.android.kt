package mayckgomes.com.dateplan.core.utils

import android.content.Context
import com.google.firebase.BuildConfig
import mayckgomes.com.dateplan.core.utils.GetVersion

class GetVersionAndroid(private val context: Context): GetVersion {

    override fun getValue(): String {

        val packageInfo = context.packageManager.getPackageInfo(context.packageName,0)

        return packageInfo.versionName ?: BuildConfig.VERSION_NAME
    }

}