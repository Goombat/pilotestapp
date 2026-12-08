package fr.pilotest.enac

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private var webView: WebView? = null
    private var showingWebsite = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(16, 43, 73)
        window.navigationBarColor = Color.rgb(8, 25, 43)
        window.decorView.systemUiVisibility = 0

        if (savedInstanceState != null && savedInstanceState.getBoolean(KEY_WEBSITE, false)) {
            showWebsite()
            webView?.restoreState(savedInstanceState)
        } else {
            showHome()
        }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun rounded(color: Int, radius: Int): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
    }

    private fun label(text: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            includeFontPadding = true
        }

    private fun showHome() {
        showingWebsite = false
        val navy = Color.rgb(16, 43, 73)
        val blue = Color.rgb(91, 183, 244)
        val ink = Color.rgb(24, 42, 60)
        val muted = Color.rgb(103, 119, 137)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(246, 248, 251))
        }

        val scroll = ScrollView(this).apply { isFillViewport = true }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(18), dp(20), dp(28))
        }

        val brandRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val plane = label("✈", 25f, blue, true).apply {
            gravity = Gravity.CENTER
            background = rounded(Color.rgb(35, 72, 108), 14)
            layoutParams = LinearLayout.LayoutParams(dp(48), dp(48))
        }
        brandRow.addView(plane)
        val brandText = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
        }
        brandText.addView(label("ENAC TRAINING", 16f, Color.WHITE, true))
        brandText.addView(label("PRÉPARATION EPL", 10f, Color.rgb(184, 209, 231), true))
        brandRow.addView(brandText, LinearLayout.LayoutParams(0, -2, 1f))
        val pill = label("EPL-S", 11f, Color.rgb(198, 232, 255), true).apply {
            setPadding(dp(12), dp(7), dp(12), dp(7))
            background = rounded(Color.rgb(35, 72, 108), 30)
        }
        brandRow.addView(pill)
        content.addView(brandRow)

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(22))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(16, 43, 73), Color.rgb(28, 76, 116))
            ).apply { cornerRadius = dp(24).toFloat() }
        }
        val eyebrow = label("CONCOURS ENAC · EPL", 11f, Color.rgb(150, 211, 250), true)
        hero.addView(eyebrow)
        val title = label("Bienvenue\nà bord.", 34f, Color.WHITE, true).apply {
            setPadding(0, dp(10), 0, dp(8))
            setLineSpacing(0f, 0.98f)
        }
        hero.addView(title)
        hero.addView(label(
            "Entraîne-toi aux tests psychotechniques et psychomoteurs du concours ENAC.",
            15f, Color.rgb(218, 231, 243)
        ))

        val start = Button(this).apply {
            text = "COMMENCER L’ENTRAÎNEMENT   →"
            textSize = 13f
            setTextColor(navy)
            typeface = Typeface.DEFAULT_BOLD
            isAllCaps = false
            background = rounded(Color.WHITE, 14)
            setPadding(dp(14), dp(8), dp(14), dp(8))
            setOnClickListener { showWebsite() }
        }
        val startParams = LinearLayout.LayoutParams(-1, dp(54)).apply { topMargin = dp(22) }
        hero.addView(start, startParams)
        content.addView(hero, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(24) })

        content.addView(label("TES DOMAINES D’ENTRAÎNEMENT", 12f, ink, true).apply {
            setPadding(dp(2), dp(26), 0, dp(12))
        })
        val row1 = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        row1.addView(domainCard("◈", "Psychotechnique", "Raisonnement · attention", Color.rgb(232, 242, 251)),
            LinearLayout.LayoutParams(0, dp(126), 1f))
        row1.addView(domainCard("◎", "Psychomoteur", "Coordination · précision", Color.rgb(237, 243, 240)),
            LinearLayout.LayoutParams(0, dp(126), 1f).apply { leftMargin = dp(12) })
        content.addView(row1)

        val note = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(14), dp(14), dp(14), dp(14))
            background = rounded(Color.WHITE, 16)
        }
        note.addView(label("ⓘ", 20f, Color.rgb(54, 126, 181), true))
        note.addView(label(
            "  Les exercices, ton compte et tes résultats restent sur le site officiel Pilotest.",
            12f, muted
        ))
        content.addView(note, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(18) })
        content.addView(label("PILOTEST · PLATEFORME OFFICIELLE", 10f, muted, true).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(24), 0, dp(4))
        })

        scroll.addView(content)
        page.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(page)
    }

    private fun domainCard(symbol: String, title: String, subtitle: String, tint: Int): View {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(13), dp(10), dp(10))
            background = rounded(Color.WHITE, 17)
        }
        val icon = label(symbol, 22f, Color.rgb(38, 104, 158), true).apply {
            gravity = Gravity.CENTER
            background = rounded(tint, 12)
            layoutParams = LinearLayout.LayoutParams(dp(40), dp(40))
        }
        card.addView(icon)
        card.addView(label(title, 14f, Color.rgb(24, 42, 60), true).apply {
            setPadding(0, dp(9), 0, dp(2))
        })
        card.addView(label(subtitle, 10f, Color.rgb(103, 119, 137)))
        return card
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun showWebsite() {
        showingWebsite = true
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
        }
        val toolbar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12), dp(8), dp(12), dp(8))
            setBackgroundColor(Color.rgb(16, 43, 73))
        }
        val home = Button(this).apply {
            text = "←  Accueil"
            textSize = 13f
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(Color.rgb(35, 72, 108), 12)
            setOnClickListener { showHome() }
        }
        toolbar.addView(home, LinearLayout.LayoutParams(-2, dp(42)))
        toolbar.addView(label("  PILOTEST · ENAC EPL", 12f, Color.WHITE, true).apply {
            gravity = Gravity.CENTER_VERTICAL
        }, LinearLayout.LayoutParams(0, -1, 1f))

        val wv = WebView(this)
        webView = wv
        CookieManager.getInstance().apply {
            setAcceptCookie(true)
            setAcceptThirdPartyCookies(wv, true)
        }
        wv.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
            javaScriptCanOpenWindowsAutomatically = true
            setSupportMultipleWindows(false)
            allowFileAccess = false
            allowContentAccess = false
            loadsImagesAutomatically = true
            mediaPlaybackRequiresUserGesture = false
        }
        wv.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                val uri = request.url
                val host = uri.host.orEmpty()
                return if (uri.scheme == "https" && (host == "pilotest.com" || host.endsWith(".pilotest.com"))) {
                    false
                } else {
                    try { startActivity(Intent(Intent.ACTION_VIEW, uri)) } catch (_: Exception) { }
                    true
                }
            }
        }
        wv.webChromeClient = WebChromeClient()
        root.addView(toolbar, LinearLayout.LayoutParams(-1, -2))
        root.addView(wv, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
        wv.loadUrl(START_URL)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean(KEY_WEBSITE, showingWebsite)
        webView?.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    @Deprecated("Deprecated in Android API")
    override fun onBackPressed() {
        val current = webView
        if (showingWebsite && current != null) {
            if (current.canGoBack()) current.goBack() else showHome()
        } else {
            super.onBackPressed()
        }
    }

    companion object {
        private const val KEY_WEBSITE = "showing_website"
        private const val START_URL = "https://www.pilotest.com/fr/selections/preparez-les-tests-psychotechniques-et-psychomoteurs-du-concours-enac-epl"
    }
}
