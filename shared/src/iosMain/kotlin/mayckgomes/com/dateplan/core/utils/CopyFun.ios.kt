package mayckgomes.com.dateplan.core.utils

import androidx.compose.runtime.Composable
import platform.UIKit.UIPasteboard

@Composable
actual fun CopyFun(text: String) {

    UIPasteboard.generalPasteboard.string = text

}