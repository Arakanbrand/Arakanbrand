package com.arakanmedia.tv.screensaver

import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.service.dreams.DreamService
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageView
import com.arakanmedia.tv.R

class ArakanMediaScreensaver : DreamService() {
    private var breathingAnimator: ObjectAnimator? = null

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        isInteractive = false
        isFullscreen = true
        setContentView(R.layout.screensaver_arakan)

        val banner = findViewById<ImageView>(R.id.screensaver_banner)
        breathingAnimator = ObjectAnimator.ofPropertyValuesHolder(
            banner,
            PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.06f),
            PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.06f)
        ).apply {
            duration = 9000L
            repeatMode = ObjectAnimator.REVERSE
            repeatCount = ObjectAnimator.INFINITE
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }

    override fun onDetachedFromWindow() {
        breathingAnimator?.cancel()
        breathingAnimator = null
        super.onDetachedFromWindow()
    }
}
