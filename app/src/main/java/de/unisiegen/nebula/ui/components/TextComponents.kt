package de.unisiegen.nebula.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import de.nanogiants.nebula.shared.SharedRes
import de.unisiegen.nebula.ui.theme.UITheme
import de.unisiegen.nebula.ui.theme.toColor

@Composable
fun TextH2Bold(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = SharedRes.colors.textFillColorPrimary.toColor(),
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    textAlign: TextAlign? = null,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    Text(
        text = text,
        modifier = modifier,
        style = UITheme.Typography.Headline2Bold,
        color = color,
        maxLines = maxLines,
        minLines = minLines,
        textAlign = textAlign,
        overflow = overflow,
    )
}

@Composable
fun TextBodyRegular(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = SharedRes.colors.textFillColorPrimary.toColor(),
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    textAlign: TextAlign? = null,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    Text(
        text = text,
        modifier = modifier,
        style = UITheme.Typography.BodyRegular,
        color = color,
        maxLines = maxLines,
        minLines = minLines,
        textAlign = textAlign,
        overflow = overflow,
    )
}

@Composable
fun TextBodyRegular(
    annotatedText: AnnotatedString,
    modifier: Modifier = Modifier,
    color: Color = SharedRes.colors.textFillColorPrimary.toColor(),
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    textAlign: TextAlign? = null,
    overflow: TextOverflow = TextOverflow.Ellipsis,
    onTextLayout: (TextLayoutResult) -> Unit,
    softWrap: Boolean,
) {
    Text(
        text = annotatedText,
        modifier = modifier,
        style = UITheme.Typography.BodyRegular,
        color = color,
        maxLines = maxLines,
        minLines = minLines,
        textAlign = textAlign,
        overflow = overflow,
        onTextLayout = onTextLayout,
        softWrap = softWrap,
    )
}

@Composable
fun TextBodyBold(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = SharedRes.colors.textFillColorPrimary.toColor(),
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    textAlign: TextAlign? = null,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    Text(
        text = text,
        modifier = modifier,
        style = UITheme.Typography.BodyBold,
        color = color,
        maxLines = maxLines,
        minLines = minLines,
        textAlign = textAlign,
        overflow = overflow,
    )
}

@Composable
fun TextCaptionRegular(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = SharedRes.colors.textFillColorPrimary.toColor(),
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    textAlign: TextAlign? = null,
    overflow: TextOverflow = TextOverflow.Ellipsis,
    textDecoration: androidx.compose.ui.text.style.TextDecoration? = null,
) {
    Text(
        text = text,
        modifier = modifier,
        style = UITheme.Typography.CaptionRegular,
        color = color,
        maxLines = maxLines,
        minLines = minLines,
        textAlign = textAlign,
        overflow = overflow,
        textDecoration = textDecoration,
    )
}