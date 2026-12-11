package com.ahmed.movies.network;

import android.os.Handler;
import android.os.Looper;

import com.ahmed.movies.model.MediaItem;
import com.ahmed.movies.util.Constants;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class OfficialMediaSearchService {

    public interface SearchCallback {
        void onResults(List<MediaItem> results);
        void onError(String message);
    }

    private final OkHttpClient client = new OkHttpClient();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public List<MediaItem> getCuratedCatalog() {
        List<MediaItem> items = new ArrayList<>();

        items.add(new MediaItem(
                "blender_sintel",
                "Sintel",
                "سينتل (Sintel)",
                "2010",
                Constants.TYPE_MOVIE,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8f/Sintel_poster.jpg/440px-Sintel_poster.jpg",
                "A lonely young woman, Sintel, helps and befriends a dragon, whom she names Scales, before he is kidnapped.",
                "فتاة شابة وحيدة تُدعى سينتل تصادق تنيناً صغيراً وتنطلق في رحلة محفوفة بالمخاطر لإنقاذه بعد اختطافه.",
                true,
                Constants.STREAM_MODE_EXO,
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4",
                "Blender Open Movies (CC-BY)"
        ));

        items.add(new MediaItem(
                "blender_tears_of_steel",
                "Tears of Steel",
                "دموع الفولاذ (Tears of Steel)",
                "2012",
                Constants.TYPE_MOVIE,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/7/70/Tears_of_Steel_in_the_Oude_Kerk_-_5.jpg/440px-Tears_of_Steel_in_the_Oude_Kerk_-_5.jpg",
                "In a dystopian future Amsterdam, a group of warriors and scientists gather to save the world from destructive robots.",
                "في أمستردام المستقبلية، يجتمع فريق من المحاربين والعلماء لإنقاذ العالم من الروبوتات المدمرة.",
                true,
                Constants.STREAM_MODE_EXO,
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4",
                "Blender Open Movies (CC-BY)"
        ));

        items.add(new MediaItem(
                "blender_big_buck_bunny",
                "Big Buck Bunny",
                "الأرنب العملاق (Big Buck Bunny)",
                "2008",
                Constants.TYPE_ANIME,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c5/Big_buck_bunny_poster_big.jpg/440px-Big_buck_bunny_poster_big.jpg",
                "A giant, gentle rabbit deals with three bullying rodents in a colorful forest adventure.",
                "أرنب ضخم لطيف يواجه ثلاثة قوارض مشاغبة في مغامرة رسوم متحركة ممتعة داخل الغابة.",
                true,
                Constants.STREAM_MODE_EXO,
                "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                "Blender Institute (Open Movie)"
        ));

        items.add(new MediaItem(
                "pd_night_living_dead",
                "Night of the Living Dead",
                "ليلة الموتى الأحياء (1968)",
                "1968",
                Constants.TYPE_MOVIE,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6b/Night_of_the_Living_Dead_%281968%29_theatrical_poster.jpg/440px-Night_of_the_Living_Dead_%281968%29_theatrical_poster.jpg",
                "Seven strangers trapped in a rural farmhouse struggle to survive the night against mysterious undead attackers.",
                "سبعة غرباء محاصرون في منزل ريفي يكافحون للبقاء على قيد الحياة طوال الليل.",
                true,
                Constants.STREAM_MODE_EMBED,
                "https://archive.org/embed/night_of_the_living_dead",
                "Internet Archive (Public Domain)"
        ));

        items.add(new MediaItem(
                "pd_sherlock_holmes_series",
                "Sherlock Holmes (1954 Classic Series)",
                "شيرلوك هولمز (المسلسل الكلاسيكي)",
                "1954",
                Constants.TYPE_SERIES,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/c/cd/Sherlock_Holmes_1954.jpg/440px-Sherlock_Holmes_1954.jpg",
                "Detective Sherlock Holmes and Dr. Watson investigate mysteries across Victorian London.",
                "المحقق شيرلوك هولمز والدكتور واطسون يحققان في القضايا الغامضة في لندن الفيكتورية.",
                true,
                Constants.STREAM_MODE_EMBED,
                "https://archive.org/embed/SherlockHolmes1954",
                "Internet Archive (Public Domain)"
        ));

        items.add(new MediaItem(
                "anime_sol_levante",
                "Sol Levante (4K Anime Short)",
                "سول ليفانتي (أنمي قصير)",
                "2020",
                Constants.TYPE_ANIME,
                "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4e/Kitsune_mask_icon.svg/440px-Kitsune_mask_icon.svg.png",
                "A young warrior and her familiar spirit search for a sacred shrine in a hand-drawn experimental anime.",
                "محاربة شابة وروحها المرافقة يبحثان عن معبد مقدس في عمل أنمي مرسوم يدوياً.",
                true,
                Constants.STREAM_MODE_EMBED,
                "https://www.youtube.com/embed/01g26462140",
                "Official Open Anime Showcase"
        ));

        items.add(new MediaItem(
                "info_only_inception",
                "Inception",
                "استهلال (Inception)",
                "2010",
                Constants.TYPE_MOVIE,
                "https://upload.wikimedia.org/wikipedia/en/2/2e/Inception_%282010%29_theatrical_poster.jpg",
                "A skilled thief who steals corporate secrets through dream-sharing technology is given the inverse task of planting an idea.",
                "لص محترف يسرق الأسرار عبر تقنية مشاركة الأحلام يُكلّف بمهمة عكسية وهي زرع فكرة داخل عقل هدفه.",
                false,
                Constants.STREAM_MODE_NONE,
                "",
                "Subscription / Paid Platforms Only"
        ));

        items.add(new MediaItem(
                "info_only_attack_on_titan",
                "Attack on Titan",
                "هجوم العمالقة (Attack on Titan)",
                "2013",
                Constants.TYPE_ANIME,
                "https://upload.wikimedia.org/wikipedia/en/d/d6/Shingeki_no_Kyojin_manga_volume_1.jpg",
                "Humanity lives inside cities surrounded by enormous walls that protect them from gigantic man-eating humanoids.",
                "تعيش البشرية داخل مدن محاطة بأسوار عملاقة تحميها من العمالقة، قبل أن يتغير كل شيء.",
                false,
                Constants.STREAM_MODE_NONE,
                "",
                "Licensed Subscription Platforms"
        ));

        return items;
    }

    public void smartSearch(String query, String categoryFilter, SearchCallback callback) {
        executor.execute(() -> {
            List<MediaItem> combined = new ArrayList<>();
            String cleanQuery = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);

            for (MediaItem item : getCuratedCatalog()) {
                boolean matchesCategory = Constants.TYPE_ALL.equals(categoryFilter)
                        || item.getCategory().equalsIgnoreCase(categoryFilter);
                boolean matchesText = cleanQuery.isEmpty()
                        || item.getTitle().toLowerCase(Locale.ROOT).contains(cleanQuery)
                        || (item.getTitleAr() != null && item.getTitleAr().toLowerCase(Locale.ROOT).contains(cleanQuery));
                if (matchesCategory && matchesText) {
                    combined.add(item);
                }
            }

            if (!cleanQuery.isEmpty()) {
                try {
                    String encoded = URLEncoder.encode(cleanQuery, StandardCharsets.UTF_8.name());
                    String iaUrl = "https://archive.org/advancedsearch.php?q=title:(" + encoded + ")+AND+mediatype:(movies)&fl[]=identifier,title,year,description&rows=8&page=1&output=json";
                    Request request = new Request.Builder().url(iaUrl).build();
                    try (Response response = client.newCall(request).execute()) {
                        if (response.isSuccessful() && response.body() != null) {
                            String body = response.body().string();
                            JSONObject root = new JSONObject(body);
                            JSONObject respObj = root.optJSONObject("response");
                            if (respObj != null) {
                                JSONArray docs = respObj.optJSONArray("docs");
                                if (docs != null) {
                                    for (int i = 0; i < docs.length(); i++) {
                                        JSONObject doc = docs.getJSONObject(i);
                                        String identifier = doc.optString("identifier");
                                        String title = doc.optString("title", identifier);
                                        String year = doc.optString("year", "N/A");
                                        String desc = doc.optString("description", "Official free public-domain video available via Internet Archive.");

                                        combined.add(new MediaItem(
                                                "ia_" + identifier,
                                                title,
                                                title,
                                                year,
                                                Constants.TYPE_MOVIE,
                                                "https://archive.org/services/img/" + identifier,
                                                desc,
                                                desc,
                                                true,
                                                Constants.STREAM_MODE_EMBED,
                                                "https://archive.org/embed/" + identifier,
                                                "Internet Archive (Official Free)"
                                        ));
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception ignored) {
                }
            }

            mainHandler.post(() -> callback.onResults(combined));
        });
    }
}
