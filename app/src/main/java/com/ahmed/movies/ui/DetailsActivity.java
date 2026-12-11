package com.ahmed.movies.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.ahmed.movies.R;
import com.ahmed.movies.model.MediaItem;
import com.ahmed.movies.storage.LocalRepository;
import com.ahmed.movies.util.Constants;
import com.ahmed.movies.util.LocaleHelper;
import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class DetailsActivity extends AppCompatActivity {

    private LocalRepository repository;
    private MediaItem mediaItem;
    private MaterialButton btnDetailFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String lang = LocaleHelper.getSavedLanguage(this);
        LocaleHelper.applyLocale(this, lang);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        repository = new LocalRepository(this);
        mediaItem = (MediaItem) getIntent().getSerializableExtra(Constants.EXTRA_MEDIA_ITEM);
        if (mediaItem == null) {
            finish();
            return;
        }

        ImageButton btnBack = findViewById(R.id.btnBack);
        ImageView ivPoster = findViewById(R.id.ivDetailPoster);
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvYearType = findViewById(R.id.tvDetailYearType);
        TextView tvSource = findViewById(R.id.tvDetailSource);
        TextView tvOverview = findViewById(R.id.tvDetailOverview);
        MaterialButton btnWatchNow = findViewById(R.id.btnWatchNow);
        MaterialCardView cardUnavailable = findViewById(R.id.cardUnavailableNotice);
        btnDetailFavorite = findViewById(R.id.btnDetailFavorite);

        btnBack.setOnClickListener(v -> finish());

        tvTitle.setText(mediaItem.getDisplayTitle(lang));
        tvYearType.setText(mediaItem.getYear() + " • " + mediaItem.getCategory().toUpperCase());
        tvOverview.setText(mediaItem.getDisplayOverview(lang));

        if (mediaItem.getSourceProvider() != null && !mediaItem.getSourceProvider().isEmpty()) {
            tvSource.setText(getString(R.string.source_label, mediaItem.getSourceProvider()));
        } else {
            tvSource.setVisibility(View.GONE);
        }

        Glide.with(this)
                .load(mediaItem.getPosterUrl())
                .placeholder(R.drawable.ic_app_logo)
                .error(R.drawable.ic_app_logo)
                .into(ivPoster);

        if (mediaItem.isFreeOfficialAvailable()
                && mediaItem.getStreamUrl() != null
                && !mediaItem.getStreamUrl().isEmpty()) {
            btnWatchNow.setVisibility(View.VISIBLE);
            cardUnavailable.setVisibility(View.GONE);
            btnWatchNow.setOnClickListener(v -> {
                repository.addToHistory(mediaItem);
                Intent intent = new Intent(this, PlayerActivity.class);
                intent.putExtra(Constants.EXTRA_MEDIA_ITEM, mediaItem);
                startActivity(intent);
            });
        } else {
            btnWatchNow.setVisibility(View.GONE);
            cardUnavailable.setVisibility(View.VISIBLE);
        }

        updateFavoriteButton();
        btnDetailFavorite.setOnClickListener(v -> {
            boolean added = repository.toggleFavorite(mediaItem);
            updateFavoriteButton();
            Toast.makeText(this,
                    added ? R.string.added_to_favorites : R.string.removed_from_favorites,
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void updateFavoriteButton() {
        boolean isFav = repository.isFavorite(mediaItem.getId());
        btnDetailFavorite.setText(isFav ? R.string.remove_favorite : R.string.add_favorite);
    }
}
