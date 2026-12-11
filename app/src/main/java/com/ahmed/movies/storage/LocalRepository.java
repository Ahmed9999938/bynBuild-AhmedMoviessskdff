package com.ahmed.movies.storage;

import android.content.Context;
import android.content.SharedPreferences;

import com.ahmed.movies.model.MediaItem;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class LocalRepository {
    private static final String PREFS_NAME = "ahmed_movies_storage";
    private static final String KEY_FAVORITES = "favorites_list";
    private static final String KEY_HISTORY = "watch_history_list";

    private final SharedPreferences prefs;
    private final Gson gson;

    public LocalRepository(Context context) {
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.gson = new Gson();
    }

    public List<MediaItem> getFavorites() {
        String json = prefs.getString(KEY_FAVORITES, "[]");
        Type type = new TypeToken<ArrayList<MediaItem>>() {}.getType();
        List<MediaItem> list = gson.fromJson(json, type);
        return list != null ? list : new ArrayList<>();
    }

    public boolean isFavorite(String id) {
        for (MediaItem item : getFavorites()) {
            if (item.getId() != null && item.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public boolean toggleFavorite(MediaItem item) {
        List<MediaItem> list = getFavorites();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(item.getId())) {
                list.remove(i);
                saveFavorites(list);
                return false;
            }
        }
        list.add(0, item);
        saveFavorites(list);
        return true;
    }

    private void saveFavorites(List<MediaItem> list) {
        prefs.edit().putString(KEY_FAVORITES, gson.toJson(list)).apply();
    }

    public List<MediaItem> getHistory() {
        String json = prefs.getString(KEY_HISTORY, "[]");
        Type type = new TypeToken<ArrayList<MediaItem>>() {}.getType();
        List<MediaItem> list = gson.fromJson(json, type);
        return list != null ? list : new ArrayList<>();
    }

    public void addToHistory(MediaItem item) {
        List<MediaItem> list = getHistory();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(item.getId())) {
                list.remove(i);
                break;
            }
        }
        item.setWatchedAt(System.currentTimeMillis());
        list.add(0, item);
        if (list.size() > 50) {
            list = list.subList(0, 50);
        }
        prefs.edit().putString(KEY_HISTORY, gson.toJson(list)).apply();
    }

    public void clearHistory() {
        prefs.edit().putString(KEY_HISTORY, "[]").apply();
    }
}
