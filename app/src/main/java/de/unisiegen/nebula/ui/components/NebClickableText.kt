package de.unisiegen.nebula.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.unisiegen.nebula.ui.theme.AppTheme
import de.unisiegen.nebula.ui.theme.UITheme
import de.unisiegen.nebula.ui.theme.toColor

@Composable
fun NebClickableText(
    text: String,
    clickablePart: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = UITheme.Typography.CaptionRegular,
    color: Color = Color.Unspecified,
    underlined: Boolean = false
) {
    val annotatedString = clickableAnnotatedString(
        text = text,
        clickablePart = clickablePart,
        onClick = onClick,
        underlined = underlined
    )
    CompositionLocalProvider(LocalTextStyle provides textStyle) {
        Text(
            text = annotatedString,
            modifier = modifier,
            color = color
        )
    }
}

@Composable
private fun clickableAnnotatedString(
    text: String,
    clickablePart: String,
    underlined: Boolean = false,
    onClick: () -> Unit
): AnnotatedString {
    return buildAnnotatedString {
        with(text) {
            append(substringBefore(clickablePart))
            withLink(
                link = LinkAnnotation.Clickable(
                    tag = "clickable",
                    styles = TextLinkStyles(
                        style = SpanStyle(color = AppTheme.colors.buttonBackgroundColorPrimaryActive.toColor())
                    ),
                    linkInteractionListener = { onClick() }
                )
            ) {
                withStyle(
                    style = SpanStyle(textDecoration =
                        if (underlined) TextDecoration.Underline else TextDecoration.None)
                ) {
                    append(clickablePart)
                }
            }
            append(substringAfter(clickablePart))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewClickableText() {
    AppTheme {
        NebClickableText(
            text = "This is a clickable text",
            clickablePart = "clickable",
            onClick = {},
            modifier = Modifier.padding(16.dp),
            underlined = false
        )
    }
}