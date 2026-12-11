package com.ahmed.movies.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.ahmed.movies.R;
import com.ahmed.movies.model.MediaItem;
import com.ahmed.movies.storage.LocalRepository;
import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class MediaAdapter extends RecyclerView.Adapter<MediaAdapter.MediaViewHolder> {

    public interface OnItemInteractionListener {
        void onItemClick(MediaItem item);
        void onFavoriteToggle(MediaItem item, boolean isNowFavorite);
    }

    private final Context context;
    private final LocalRepository repository;
    private final OnItemInteractionListener listener;
    private final List<MediaItem> items = new ArrayList<>();
    private String lang = "ar";

    public MediaAdapter(Context context, LocalRepository repository, OnItemInteractionListener listener) {
        this.context = context;
        this.repository = repository;
        this.listener = listener;
    }

    public void setItems(List<MediaItem> newItems, String lang) {
        this.lang = lang;
        this.items.clear();
        if (newItems != null) {
            this.items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MediaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_media_card, parent, false);
        return new MediaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MediaViewHolder holder, int position) {
        MediaItem item = items.get(position);

        holder.tvTitle.setText(item.getDisplayTitle(lang));
        holder.tvMeta.setText(item.getYear() + " • " + item.getCategory().toUpperCase());
        holder.tvOverview.setText(item.getDisplayOverview(lang));

        Glide.with(context)
                .load(item.getPosterUrl())
                .placeholder(R.drawable.ic_app_logo)
                .error(R.drawable.ic_app_logo)
                .into(holder.ivPoster);

        if (item.isFreeOfficialAvailable()) {
            holder.tvBadge.setText(R.string.badge_free_official);
            holder.tvBadge.setBackgroundResource(R.drawable.bg_badge_available);
            holder.tvBadge.setTextColor(ContextCompat.getColor(context, R.color.accent_emerald));
        } else {
            holder.tvBadge.setText(R.string.badge_info_only);
            holder.tvBadge.setBackgroundResource(R.drawable.bg_badge_unavailable);
            holder.tvBadge.setTextColor(ContextCompat.getColor(context, R.color.accent_crimson));
        }

        boolean fav = repository.isFavorite(item.getId());
        holder.btnFav.setColorFilter(ContextCompat.getColor(context,
                fav ? R.color.accent_crimson : R.color.text_secondary));

        holder.btnFav.setOnClickListener(v -> {
            boolean nowFav = repository.toggleFavorite(item);
            holder.btnFav.setColorFilter(ContextCompat.getColor(context,
                    nowFav ? R.color.accent_crimson : R.color.text_secondary));
            if (listener != null) {
                listener.onFavoriteToggle(item, nowFav);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class MediaViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPoster;
        TextView tvTitle, tvMeta, tvOverview, tvBadge;
        ImageButton btnFav;

        MediaViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.ivPoster);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvMeta = itemView.findViewById(R.id.tvMeta);
            tvOverview = itemView.findViewById(R.id.tvOverview);
            tvBadge = itemView.findViewById(R.id.tvAvailabilityBadge);
            btnFav = itemView.findViewById(R.id.btnFavoriteCard);
        }
    }
}
