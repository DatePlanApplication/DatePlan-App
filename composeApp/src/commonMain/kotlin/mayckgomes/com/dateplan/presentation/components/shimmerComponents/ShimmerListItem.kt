package mayckgomes.com.dateplan.presentation.components.shimmerComponents

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.presentation.components.shimmerComponents.shimmerEffect

@Preview
@Composable
fun ShimmerListItem(
    modifier: Modifier = Modifier
){

    AppTheme{

        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
        ) {

            Row (
                modifier = Modifier.padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(modifier
                    .size(46.dp)
                    .shimmerEffect())

                Spacer(Modifier.size(24.dp))

                Column {

                    Text(
                        text = "                                            ",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = modifier.shimmerEffect()
                    )

                    Spacer(Modifier.size(9.dp))

                    Text(
                        text = "                                            ",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = modifier.shimmerEffect()
                    )

                    Spacer(Modifier.size(9.dp))

                    Text(
                        text = "                                            ",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = modifier.shimmerEffect()
                    )
                }
            }

        }
    }

}