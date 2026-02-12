package de.unisiegen.nebula.ui.components

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import de.unisiegen.nebula.extension.unorderedListAnnotatedString
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.UITheme

@Composable
fun NebUnorderedListText(
    text: String,
    modifier: Modifier = Modifier,
    bullet: String = "\u2022\t\t",
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    style: TextStyle = UITheme.Typography.BodyRegular,
) {
    val textMeasurer = rememberTextMeasurer()
    val bulletWidth = remember(key1 = bullet, key2 = style) {
        textMeasurer.measure(text = bullet, style = style).size.width
    }
    val restLine = with(LocalDensity.current) { bulletWidth.toSp() }

    TextBodyRegular(
        annotatedText = remember(
            text,
            bullet,
            restLine
        ) {
            text.unorderedListAnnotatedString(bullet, restLine)
        },
        modifier = modifier,
        overflow = overflow,
        softWrap = softWrap,
        maxLines = maxLines,
        minLines = minLines,
        onTextLayout = onTextLayout,
    )
}

@Preview
@Composable
fun PreviewUnorderedListText() {
    AppTheme {
        Surface {
            NebUnorderedListText(
                text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\n" +
                        "\u2022\t\tEtiam lipsums et metus vel mauris scelerisque molestie eget nec ligula.\n" +
                        "\u2022\t\tNulla scelerisque, magna id aliquam rhoncus, ipsumx turpis risus sodales mi, " +
                        "sit ipsum amet malesuada nibh lacus sit amet libero.\n" +
                        "\u2022\t\tCras in sem euismod, vulputate ligula in, egestas enim ipsum.",
                overflow = TextOverflow.Ellipsis,
                onTextLayout = {},
            )
        }
    }
}