package com.royal_news.newsapp

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.initialization.InitializationStatus

import android.widget.Button

class MainActivity : AppCompatActivity() {
    private lateinit var webView: WebView
    private lateinit var adView: AdView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // WebViewの設定
        webView = findViewById<WebView>(R.id.webView)
        webView.setWebViewClient(WebViewClient())
        webView.loadUrl("https://koushitsublog.wordpress.com/") // 任意のURLに変更
        webView.settings.javaScriptEnabled = true

        // 各リンク
        val linkAll = "https://koushitsublog.wordpress.com/"
        val linkYuhito = "https://koushitsublog.wordpress.com/tag/%E6%82%A0%E4%BB%81%E6%A7%98/"
        val linkAiko = "https://koushitsublog.wordpress.com/tag/%E6%84%9B%E5%AD%90%E6%A7%98/"

        val linkKako = "https://koushitsublog.wordpress.com/tag/%E4%BD%B3%E5%AD%90%E6%A7%98/"
        val linkKei = "https://koushitsublog.wordpress.com/tag/%E5%B0%8F%E5%AE%A4%E5%9C%AD/"

        // ボタンにクリックリスナー設定
        findViewById<Button>(R.id.buttonAll).setOnClickListener { webView.loadUrl(linkAll) }
        findViewById<Button>(R.id.buttonYuhito).setOnClickListener { webView.loadUrl(linkYuhito) }
        findViewById<Button>(R.id.buttonAiko).setOnClickListener { webView.loadUrl(linkAiko) }
        findViewById<Button>(R.id.buttonKako).setOnClickListener { webView.loadUrl(linkKako) }
        findViewById<Button>(R.id.buttonKei).setOnClickListener { webView.loadUrl(linkKei) }

        // AdMobの初期化
        MobileAds.initialize(
            this
        ) { initializationStatus: InitializationStatus? -> }

        // 広告バナーの設定
        adView = findViewById<AdView>(R.id.adView)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        if (adView != null) {
            adView!!.destroy()
        }
        super.onDestroy()
    }
}
