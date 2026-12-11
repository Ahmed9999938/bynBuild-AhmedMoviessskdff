package com.ahmed.movies.ui;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;

import com.ahmed.movies.R;
import com.ahmed.movies.util.Constants;
import com.ahmed.movies.util.LocaleHelper;

public class PlayerActivity extends AppCompatActivity {

    private ExoPlayer exoPlayer;
    private PlayerView playerView;
    private WebView webViewPlayer;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String lang = LocaleHelper.getSavedLanguage(this);
        LocaleHelper.applyLocale(this, lang);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        com.ahmed.movies.model.MediaItem item =
                (com.ahmed.movies.model.MediaItem) getIntent().getSerializableExtra(Constants.EXTRA_MEDIA_ITEM);
        if (item == null || item.getStreamUrl() == null) {
            finish();
            return;
        }

        ImageButton btnClose = findViewById(R.id.btnClosePlayer);
        TextView tvTitle = findViewById(R.id.tvPlayerTitle);
        playerView = findViewById(R.id.playerView);
        webViewPlayer = findViewById(R.id.webViewPlayer);

        btnClose.setOnClickListener(v -> finish());
        tvTitle.setText(item.getDisplayTitle(lang));

        if (Constants.STREAM_MODE_EXO.equals(item.getStreamMode())) {
            playerView.setVisibility(View.VISIBLE);
            webViewPlayer.setVisibility(View.GONE);
            exoPlayer = new ExoPlayer.Builder(this).build();
            playerView.setPlayer(exoPlayer);
            MediaItem mediaItem = MediaItem.fromUri(Uri.parse(item.getStreamUrl()));
            exoPlayer.setMediaItem(mediaItem);
            exoPlayer.prepare();
            exoPlayer.play();
        } else {
            playerView.setVisibility(View.GONE);
            webViewPlayer.setVisibility(View.VISIBLE);
            WebSettings settings = webViewPlayer.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            webViewPlayer.setWebChromeClient(new WebChromeClient());
            webViewPlayer.setWebViewClient(new WebViewClient() {
                @Override
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    return false;
                }
            });
            webViewPlayer.loadUrl(item.getStreamUrl());
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (exoPlayer != null) {
            exoPlayer.release();
            exoPlayer = null;
        }
        if (webViewPlayer != null) {
            webViewPlayer.destroy();
        }
    }
}
