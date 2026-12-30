import java.util.*;

public class StreamingCollection {
    static void main() {
        // maintain my watch list
        List<String> watchList = new ArrayList<>();
        watchList.add("Stranger things");
        watchList.add("Dark");
        watchList.add("Naruto");
        watchList.add("Stranger things");

        String recentlyWatchedShow = watchList.get(0);
        watchList.remove("Naruto");

        System.out.println(watchList);

        // maintain our game achievement
        Set<String> achievementsStore = new LinkedHashSet<>();
        achievementsStore.add("Defeat Ender Dragon");
        achievementsStore.add("Build First House");
        achievementsStore.add("Defeat Ender Dragon");

        System.out.println(achievementsStore);

        // profile page
        Map<String, String> profilePreferences = new HashMap<>();
        profilePreferences.put("Riya", "Anime");
        profilePreferences.put("Anirudh", "Comedy");

        System.out.println(profilePreferences.get("Anirudh"));
        System.out.println(profilePreferences);
    }
}
