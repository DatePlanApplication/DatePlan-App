package mayckgomes.com.dateplan.utils

import android.content.Context
import com.google.android.datatransport.BuildConfig

class GetVersionAndroid(private val context: Context): GetVersion{

    override fun getValue(): String {

        val packageInfo = context.packageManager.getPackageInfo(context.packageName,0)

        return packageInfo.versionName ?: BuildConfig.VERSION_NAME
    }

}