package com.example.ui.components

sealed interface MarkdownBlock {
    data class Heading(val level: Int, val text: String) : MarkdownBlock
    data class Paragraph(val text: String) : MarkdownBlock
    data class BulletItem(val text: String) : MarkdownBlock
    data class Quote(val text: String) : MarkdownBlock
    data class CodeBlock(val language: String, val code: String) : MarkdownBlock
    data class DiagramBlock(val title: String, val diagram: String) : MarkdownBlock
    data class MathBlock(val formula: String) : MarkdownBlock
    data class TableBlock(val headers: List<String>, val rows: List<List<String>>) : MarkdownBlock
    data class ImageBlock(val alt: String, val source: String) : MarkdownBlock
    data object Divider : MarkdownBlock
}

object MarkdownParser {

    fun parse(markdown: String): List<MarkdownBlock> {
        val lines = markdown.replace("\r\n", "\n").split("\n")
        val blocks = mutableListOf<MarkdownBlock>()
        var i = 0

        while (i < lines.size) {
            val raw = lines[i]
            val trimmed = raw.trim()

            if (trimmed.isEmpty()) {
                i++
                continue
            }

            // Horizontal divider
            if (trimmed == "---" || trimmed == "***" || trimmed == "___") {
                blocks.add(MarkdownBlock.Divider)
                i++
                continue
            }

            // Fenced code / diagram block
            if (trimmed.startsWith("```")) {
                val lang = trimmed.removePrefix("```").trim()
                val sb = StringBuilder()
                i++
                while (i < lines.size && !lines[i].trim().startsWith("```")) {
                    sb.append(lines[i]).append('\n')
                    i++
                }
                if (i < lines.size) i++ // consume closing ```
                val content = sb.toString().trimEnd()
                if (lang.equals("diagram", ignoreCase = true) || lang.equals("mermaid", ignoreCase = true)) {
                    blocks.add(MarkdownBlock.DiagramBlock("Technical Diagram", content))
                } else {
                    blocks.add(MarkdownBlock.CodeBlock(lang.ifBlank { "code" }, content))
                }
                continue
            }

            // Display Math block $$ ... $$
            if (trimmed.startsWith("$$")) {
                if (trimmed.endsWith("$$") && trimmed.length > 4) {
                    val expr = trimmed.removePrefix("$$").removeSuffix("$$").trim()
                    blocks.add(MarkdownBlock.MathBlock(formatLatexToReadable(expr)))
                    i++
                } else {
                    val sb = StringBuilder(trimmed.removePrefix("$$"))
                    i++
                    while (i < lines.size && !lines[i].trim().endsWith("$$")) {
                        sb.append('\n').append(lines[i])
                        i++
                    }
                    if (i < lines.size) {
                        sb.append('\n').append(lines[i].trim().removeSuffix("$$"))
                        i++
                    }
                    blocks.add(MarkdownBlock.MathBlock(formatLatexToReadable(sb.toString().trim())))
                }
                continue
            }

            // Image syntax ![alt](src)
            if (trimmed.startsWith("![") && trimmed.contains("](") && trimmed.endsWith(")")) {
                val alt = trimmed.substringAfter("![").substringBefore("](")
                val src = trimmed.substringAfter("](").substringBeforeLast(")")
                blocks.add(MarkdownBlock.ImageBlock(alt, src))
                i++
                continue
            }

            // Headings #, ##, ###
            if (trimmed.startsWith("#")) {
                val level = trimmed.takeWhile { it == '#' }.length.coerceIn(1, 3)
                val text = trimmed.drop(level).trim()
                if (text.isNotEmpty()) {
                    blocks.add(MarkdownBlock.Heading(level, text))
                }
                i++
                continue
            }

            // Blockquote >
            if (trimmed.startsWith(">")) {
                val quoteLines = mutableListOf<String>()
                while (i < lines.size && lines[i].trim().startsWith(">")) {
                    quoteLines.add(lines[i].trim().removePrefix(">").trim())
                    i++
                }
                blocks.add(MarkdownBlock.Quote(quoteLines.joinToString(" ")))
                continue
            }

            // Markdown Table
            if (trimmed.startsWith("|") && i + 1 < lines.size && lines[i + 1].trim().contains("---")) {
                val headers = parseTableRow(trimmed)
                i += 2 // skip header and separator row
                val rows = mutableListOf<List<String>>()
                while (i < lines.size && lines[i].trim().startsWith("|")) {
                    rows.add(parseTableRow(lines[i].trim()))
                    i++
                }
                blocks.add(MarkdownBlock.TableBlock(headers, rows))
                continue
            }

            // Bullet list
            if (trimmed.startsWith("- ") || trimmed.startsWith("* ")) {
                blocks.add(MarkdownBlock.BulletItem(trimmed.drop(2).trim()))
                i++
                continue
            }

            // Standard paragraph (join consecutive plain lines)
            val paraLines = mutableListOf<String>()
            while (
                i < lines.size &&
                lines[i].trim().isNotEmpty() &&
                !lines[i].trim().startsWith("#") &&
                !lines[i].trim().startsWith("```") &&
                !lines[i].trim().startsWith("$$") &&
                !lines[i].trim().startsWith(">") &&
                !lines[i].trim().startsWith("|") &&
                !lines[i].trim().startsWith("- ") &&
                !lines[i].trim().startsWith("* ") &&
                !lines[i].trim().startsWith("![") &&
                lines[i].trim() != "---"
            ) {
                paraLines.add(lines[i].trim())
                i++
            }
            if (paraLines.isNotEmpty()) {
                blocks.add(MarkdownBlock.Paragraph(paraLines.joinToString(" ")))
            }
        }

        return blocks
    }

    private fun parseTableRow(line: String): List<String> {
        return line.trim().trim('|').split("|").map { it.trim() }
    }

    fun formatLatexToReadable(latex: String): String {
        var result = latex
        // Replace \frac{a}{b} -> (a) / (b)
        val fracRegex = Regex("""\\frac\{([^{}]+)\}\{([^{}]+)\}""")
        repeat(3) {
            result = fracRegex.replace(result) { m ->
                "(${m.groupValues[1]}) / (${m.groupValues[2]})"
            }
        }
        val textRegex = Regex("""\\text\{([^{}]+)\}""")
        result = textRegex.replace(result) { it.groupValues[1] }

        val overlineRegex = Regex("""\\overline\{([^{}]+)\}""")
        result = overlineRegex.replace(result) { "NOT(${it.groupValues[1]})" }

        val sqrtRegex = Regex("""\\sqrt\{([^{}]+)\}""")
        result = sqrtRegex.replace(result) { "√(${it.groupValues[1]})" }

        val replacements = listOf(
            "\\Rightarrow" to "⇒",
            "\\rightarrow" to "→",
            "\\times" to "×",
            "\\cdot" to "·",
            "\\le" to "≤",
            "\\ge" to "≥",
            "\\neq" to "≠",
            "\\pm" to "±",
            "\\sum" to "∑",
            "\\int" to "∫",
            "\\pi" to "π",
            "\\theta" to "θ",
            "\\Theta" to "Θ",
            "\\Omega" to "Ω",
            "\\sigma" to "σ",
            "\\Delta" to "Δ",
            "\\eta" to "η",
            "\\gamma" to "γ",
            "\\rho" to "ρ",
            "\\phi" to "φ",
            "\\epsilon" to "ε",
            "\\cos" to "cos",
            "\\sin" to "sin",
            "\\log" to "log",
            "\\quad" to "   ",
            "\\;" to " ",
            "\\left(" to "(",
            "\\right)" to ")",
            "\\{" to "{",
            "\\}" to "}"
        )
        replacements.forEach { (k, v) -> result = result.replace(k, v) }
        return result.replace("{", "").replace("}", "").trim()
    }
}
