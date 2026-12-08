package com.example.firstprojectmobile.presentation.home

import android.view.View
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs

class CarouselTransformer : ViewPager2.PageTransformer {
    companion object {
        private const val MIN_SCALE = 0.85f
        private const val MIN_ALPHA = 0.70f
    }

    override fun transformPage(page: View, position: Float) {
        val absPosition = abs(position)
        page.apply {
            val scale = MIN_SCALE + (1f - MIN_SCALE) * (1f - absPosition)
            scaleX = scale
            scaleY = scale
            alpha = MIN_ALPHA + (1f - MIN_ALPHA) * (1f - absPosition)
            val lostWidth = page.width * (1f - scale)
            translationX = if (position < 0) lostWidth / 2f else -lostWidth / 2f
        }
    }
}
