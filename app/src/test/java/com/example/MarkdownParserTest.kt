package com.example

import com.example.data.local.AssetBookLoader
import com.example.ui.components.MarkdownBlock
import com.example.ui.components.MarkdownParser
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MarkdownParserTest {

    @Test
    fun parsesBanglaPhysicsMarkdownWithOrderedListMathAndSvgImage() {
        val sample = """
            # অধ্যায় ১: তাপ ও তাপমাত্রা (Heat and Temperature)

            1. **নিম্ন স্থিরাঙ্ক:** বিশুদ্ধ বরফ $0^\circ\text{C}$ তাপমাত্রায় গলে।

            $$\frac{C}{5} = \frac{F - 32}{9} \approx \alpha$$

            ![চিত্র ১.১: তাপ প্রবাহ](file:///android_asset/books/25922-physics-2/figures/fig-01-heat-vs-temperature.svg)
        """.trimIndent()

        val blocks = MarkdownParser.parse(sample)
        assertEquals(4, blocks.size)
        assertTrue(blocks[0] is MarkdownBlock.Heading)
        assertTrue(blocks[1] is MarkdownBlock.OrderedItem)
        assertTrue(blocks[2] is MarkdownBlock.MathBlock)
        assertTrue(blocks[3] is MarkdownBlock.ImageBlock)

        val math = (blocks[2] as MarkdownBlock.MathBlock).formula
        assertTrue(math.contains("≈"))
        assertTrue(math.contains("α"))

        val image = blocks[3] as MarkdownBlock.ImageBlock
        assertTrue(image.source.endsWith(".svg"))
    }

    @Test
    fun detectsAssetMarkersCorrectly() {
        assertTrue(AssetBookLoader.isAssetMarker(AssetBookLoader.fullMarker("25922-physics-2")))
        assertTrue(AssetBookLoader.isAssetMarker(AssetBookLoader.previewMarker("25922-physics-2")))
        assertFalse(AssetBookLoader.isAssetMarker("# Chapter 1"))
    }
}
