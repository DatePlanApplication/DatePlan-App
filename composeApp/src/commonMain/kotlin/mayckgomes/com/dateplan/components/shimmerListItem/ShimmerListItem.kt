package mayckgomes.com.dateplan.components.shimmerListItem

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.components.ShimmerBox
import mayckgomes.com.dateplan.theme.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun ShimmerListItem(
    modifier: Modifier = Modifier
){

    AppTheme {

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = modifier
                .fillMaxWidth(),
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
            ) {

                ShimmerBox(modifier.size(46.dp))

                Spacer(modifier.size(24.dp))

                Column(
                    modifier.fillMaxSize()
                ) {

                    ShimmerBox(
                        modifier
                            .fillMaxWidth(0.4f)
                            .fillMaxHeight(0.1f)
                    )

                    Spacer(modifier.size(5.dp))

                    ShimmerBox(
                        modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.1f)
                    )

                    Spacer(modifier.size(5.dp))

                    ShimmerBox(
                        modifier
                            .fillMaxWidth(0.4f)
                            .fillMaxHeight(0.1f)
                    )

                }

            }

        }

    }

}