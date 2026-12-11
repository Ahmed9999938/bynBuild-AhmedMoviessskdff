package com.ahmed.movies.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ahmed.movies.R;
import com.ahmed.movies.adapter.MediaAdapter;
import com.ahmed.movies.model.MediaItem;
import com.ahmed.movies.network.OfficialMediaSearchService;
import com.ahmed.movies.storage.LocalRepository;
import com.ahmed.movies.util.Constants;
import com.ahmed.movies.util.LocaleHelper;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;

import java.util.List;

public class MainActivity extends AppCompatActivity implements MediaAdapter.OnItemInteractionListener {

    private LocalRepository repository;
    private OfficialMediaSearchService searchService;
    private MediaAdapter adapter;

    private ChipGroup chipGroupCategories;
    private LinearLayout searchContainer;
    private EditText etSearch;
    private TextView tvSectionTitle, tvClearHistory, tvEmptyState;
    private ProgressBar progressBar;
    private BottomNavigationView bottomNav;

    private String currentCategory = Constants.TYPE_ALL;
    private int currentNavId = R.id.menu_home;
    private String currentLang = "ar";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        currentLang = LocaleHelper.getSavedLanguage(this);
        LocaleHelper.applyLocale(this, currentLang);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = new LocalRepository(this);
        searchService = new OfficialMediaSearchService();

        initViews();
        loadCurrentScreen();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (currentNavId == R.id.menu_favorites || currentNavId == R.id.menu_history) {
            loadCurrentScreen();
        } else if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private void initViews() {
        chipGroupCategories = findViewById(R.id.chipGroupCategories);
        searchContainer = findViewById(R.id.searchContainer);
        etSearch = findViewById(R.id.etSearch);
        tvSectionTitle = findViewById(R.id.tvSectionTitle);
        tvClearHistory = findViewById(R.id.tvClearHistory);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        progressBar = findViewById(R.id.progressBar);
        bottomNav = findViewById(R.id.bottomNav);
        MaterialButton btnLanguage = findViewById(R.id.btnLanguage);

        RecyclerView recyclerMedia = findViewById(R.id.recyclerMedia);
        recyclerMedia.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MediaAdapter(this, repository, this);
        recyclerMedia.setAdapter(adapter);

        btnLanguage.setOnClickListener(v -> {
            String nextLang = "ar".equals(currentLang) ? "en" : "ar";
            LocaleHelper.setLanguage(this, nextLang);
            recreate();
        });

        chipGroupCategories.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            int id = checkedIds.get(0);
            if (id == R.id.chipMovies) {
                currentCategory = Constants.TYPE_MOVIE;
            } else if (id == R.id.chipSeries) {
                currentCategory = Constants.TYPE_SERIES;
            } else if (id == R.id.chipAnime) {
                currentCategory = Constants.TYPE_ANIME;
            } else {
                currentCategory = Constants.TYPE_ALL;
            }
            loadCurrentScreen();
        });

        bottomNav.setOnItemSelectedListener(item -> {
            currentNavId = item.getItemId();
            loadCurrentScreen();
            return true;
        });

        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSmartSearch(etSearch.getText().toString());
                return true;
            }
            return false;
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (currentNavId == R.id.menu_search) {
                    performSmartSearch(s.toString());
                }
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        tvClearHistory.setOnClickListener(v -> {
            repository.clearHistory();
            loadCurrentScreen();
        });
    }

    private void loadCurrentScreen() {
        tvClearHistory.setVisibility(View.GONE);
        tvEmptyState.setVisibility(View.GONE);

        if (currentNavId == R.id.menu_home) {
            chipGroupCategories.setVisibility(View.VISIBLE);
            searchContainer.setVisibility(View.GONE);
            tvSectionTitle.setText(Constants.TYPE_ALL.equals(currentCategory)
                    ? R.string.section_featured : R.string.section_catalog);
            performSmartSearch("");
        } else if (currentNavId == R.id.menu_search) {
            chipGroupCategories.setVisibility(View.VISIBLE);
            searchContainer.setVisibility(View.VISIBLE);
            tvSectionTitle.setText(R.string.nav_search);
            performSmartSearch(etSearch.getText().toString());
        } else if (currentNavId == R.id.menu_favorites) {
            chipGroupCategories.setVisibility(View.GONE);
            searchContainer.setVisibility(View.GONE);
            tvSectionTitle.setText(R.string.nav_favorites);
            List<MediaItem> favs = repository.getFavorites();
            adapter.setItems(favs, currentLang);
            if (favs.isEmpty()) {
                tvEmptyState.setText(R.string.empty_favorites);
                tvEmptyState.setVisibility(View.VISIBLE);
            }
        } else if (currentNavId == R.id.menu_history) {
            chipGroupCategories.setVisibility(View.GONE);
            searchContainer.setVisibility(View.GONE);
            tvSectionTitle.setText(R.string.nav_history);
            List<MediaItem> history = repository.getHistory();
            adapter.setItems(history, currentLang);
            if (history.isEmpty()) {
                tvEmptyState.setText(R.string.empty_history);
                tvEmptyState.setVisibility(View.VISIBLE);
            } else {
                tvClearHistory.setVisibility(View.VISIBLE);
            }
        }
    }

    private void performSmartSearch(String query) {
        progressBar.setVisibility(View.VISIBLE);
        tvEmptyState.setVisibility(View.GONE);
        searchService.smartSearch(query, currentCategory, new OfficialMediaSearchService.SearchCallback() {
            @Override
            public void onResults(List<MediaItem> results) {
                progressBar.setVisibility(View.GONE);
                adapter.setItems(results, currentLang);
                if (results.isEmpty()) {
                    tvEmptyState.setText(R.string.no_results);
                    tvEmptyState.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onError(String message) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onItemClick(MediaItem item) {
        Intent intent = new Intent(this, DetailsActivity.class);
        intent.putExtra(Constants.EXTRA_MEDIA_ITEM, item);
        startActivity(intent);
    }

    @Override
    public void onFavoriteToggle(MediaItem item, boolean isNowFavorite) {
        Toast.makeText(this,
                isNowFavorite ? R.string.added_to_favorites : R.string.removed_from_favorites,
                Toast.LENGTH_SHORT).show();
        if (currentNavId == R.id.menu_favorites) {
            loadCurrentScreen();
        }
    }
}
