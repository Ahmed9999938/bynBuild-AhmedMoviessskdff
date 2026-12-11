package com.ahmed.movies.model;

import java.io.Serializable;

public class MediaItem implements Serializable {
    private String id;
    private String title;
    private String titleAr;
    private String year;
    private String category;
    private String posterUrl;
    private String overview;
    private String overviewAr;
    private boolean freeOfficialAvailable;
    private String streamMode;
    private String streamUrl;
    private String sourceProvider;
    private long watchedAt;

    public MediaItem() {}

    public MediaItem(String id, String title, String titleAr, String year, String category,
                     String posterUrl, String overview, String overviewAr,
                     boolean freeOfficialAvailable, String streamMode,
                     String streamUrl, String sourceProvider) {
        this.id = id;
        this.title = title;
        this.titleAr = titleAr;
        this.year = year;
        this.category = category;
        this.posterUrl = posterUrl;
        this.overview = overview;
        this.overviewAr = overviewAr;
        this.freeOfficialAvailable = freeOfficialAvailable;
        this.streamMode = streamMode;
        this.streamUrl = streamUrl;
        this.sourceProvider = sourceProvider;
    }

    public String getDisplayTitle(String lang) {
        if ("ar".equals(lang) && titleAr != null && !titleAr.isEmpty()) {
            return titleAr;
        }
        return title != null ? title : "";
    }

    public String getDisplayOverview(String lang) {
        if ("ar".equals(lang) && overviewAr != null && !overviewAr.isEmpty()) {
            return overviewAr;
        }
        return overview != null ? overview : "";
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTitleAr() { return titleAr; }
    public void setTitleAr(String titleAr) { this.titleAr = titleAr; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }

    public String getOverview() { return overview; }
    public void setOverview(String overview) { this.overview = overview; }

    public String getOverviewAr() { return overviewAr; }
    public void setOverviewAr(String overviewAr) { this.overview = overviewAr; }

    public boolean isFreeOfficialAvailable() { return freeOfficialAvailable; }
    public void setFreeOfficialAvailable(boolean freeOfficialAvailable) { this.freeOfficialAvailable = freeOfficialAvailable; }

    public String getStreamMode() { return streamMode; }
    public void setStreamMode(String streamMode) { this.streamMode = streamMode; }

    public String getStreamUrl() { return streamUrl; }
    public void setStreamUrl(String streamUrl) { this.streamUrl = streamUrl; }

    public String getSourceProvider() { return sourceProvider; }
    public void setSourceProvider(String sourceProvider) { this.sourceProvider = sourceProvider; }

    public long getWatchedAt() { return watchedAt; }
    public void setWatchedAt(long watchedAt) { this.watchedAt = watchedAt; }
}
