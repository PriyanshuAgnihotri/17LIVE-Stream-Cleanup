import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class StreamDuplicateResolver {
    public static void main(String[] args) throws Exception {
        String content = new String(Files.readAllBytes(Paths.get("input.json")));
        JSONArray inputArray = new JSONArray(content);
        JSONArray outputArray = new JSONArray();

        for (int i = 0; i < inputArray.length(); i++) {
            JSONObject section = inputArray.getJSONObject(i);
            JSONArray sectionData = section.getJSONArray("sectionData");

            Set<String> seen = new HashSet<>();
            JSONArray newSectionData = new JSONArray();

            for (int j = 0; j < sectionData.length(); j++) {
                String id = sectionData.getJSONObject(j).getString("streamerID");
                if (!seen.contains(id)) {
                    seen.add(id);
                    newSectionData.put(sectionData.getJSONObject(j));
                    if (newSectionData.length() == 3) break;
                }
            }

            JSONObject newSection = new JSONObject(section.toString());
            newSection.put("sectionData", newSectionData);
            outputArray.put(newSection);
        }

        Files.write(Paths.get("output.json"), outputArray.toString(2).getBytes());
    }
}