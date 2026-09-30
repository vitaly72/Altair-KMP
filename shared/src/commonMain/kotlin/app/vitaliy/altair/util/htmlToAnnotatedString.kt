package app.vitaliy.altair.util

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration

private val tagRegex = Regex("<(/?)([a-zA-Z0-9]+)([^>]*)>")
private val hrefRegex = Regex("""href\s*=\s*["']([^"']*)["']""", RegexOption.IGNORE_CASE)
private val whitespaceRegex = Regex("\\s+")

fun htmlToAnnotatedString(
    html: String,
    linkStyle: SpanStyle = SpanStyle(textDecoration = TextDecoration.Underline),
): AnnotatedString = buildAnnotatedString {
    val openTags = ArrayDeque<String>()
    var cursor = 0

    fun appendText(raw: String) {
        if (raw.isNotEmpty()) append(decodeHtmlEntities(raw.replace(whitespaceRegex, " ")))
    }

    for (match in tagRegex.findAll(html)) {
        appendText(html.substring(cursor, match.range.first))
        cursor = match.range.last + 1

        val isClosing = match.groupValues[1] == "/"
        val name = match.groupValues[2].lowercase()
        val attributes = match.groupValues[3]

        if (isClosing) {
            if (openTags.lastOrNull() == name) {
                openTags.removeLast()
                pop()
            }
            continue
        }

        when (name) {
            "br" -> append('\n')
            "p" -> if (length > 0) append("\n\n")
            "b", "strong" -> {
                pushStyle(SpanStyle(fontWeight = FontWeight.Bold)); openTags.addLast(name)
            }

            "i", "em" -> {
                pushStyle(SpanStyle(fontStyle = FontStyle.Italic)); openTags.addLast(name)
            }

            "u" -> {
                pushStyle(SpanStyle(textDecoration = TextDecoration.Underline)); openTags.addLast(
                    name
                )
            }

            "a" -> {
                val url = hrefRegex.find(attributes)?.groupValues?.get(1)
                if (url != null) {
                    pushLink(LinkAnnotation.Url(url, TextLinkStyles(style = linkStyle)))
                    openTags.addLast(name)
                }
            }
        }
    }
    appendText(html.substring(cursor))
}

private fun decodeHtmlEntities(text: String): String =
    text
        .replace("&nbsp;", " ")
        .replace("&lt;", "<")
        .replace("&gt;", ">")
        .replace("&quot;", "\"")
        .replace("&#39;", "'")
        .replace("&apos;", "'")
        .replace("&amp;", "&")