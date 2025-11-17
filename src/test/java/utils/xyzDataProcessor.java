package utils;

import dto.ScenarioData;

import java.io.File;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class xyzDataProcessor {

    private static final List<String> generatedTempFiles = new ArrayList<>();

    public static String updatexyzWithScenarioData(String basexyzPath, String tempxyzPath, ScenarioData scenarioData) throws Exception {

        String xyzContent = FileOperations.readFileAsString(basexyzPath);

        Map<String, String> placeHolderValues = createPlaceHolderMap(scenarioData);

        for (Map.Entry<String, String> entry : placeHolderValues.entrySet()) {
            xyzContent = xyzContent.replace(entry.getKey(), entry.getValue());
        }

        // Generate file name (e.g., SC001_28_03_2025_14_30_15_123_837P.dat)
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss_SSS"));
        String tempxyzFileName = scenarioData.getScenarioId() + "_" + timestamp + "_837P.dat";
        String tempxyzFilePath = tempxyzPath + File.separator + tempxyzFileName;

        FileOperations.writeFile(Paths.get(tempxyzFilePath), xyzContent.getBytes());

        generatedTempFiles.add(tempxyzFilePath);

        return tempxyzFilePath;
    }

    private static Map<String, String> createPlaceHolderMap(ScenarioData scenarioData) {
        Map<String, String> map = new HashMap<>();
        map.put("{{yyId}}", scenarioData.getyyId());
        map.put("{{MId}}", scenarioData.getMemberId());

        // Handle missing values with defaults
        map.replaceAll((key, value) -> (value == null || value.isEmpty()) ? getDefaultForPlaceholder(key) : value);
        return map;
    }

    private static String getDefaultForPlaceholder(String placeholder) {
        switch (placeholder) {
            case "{{MId}}":
                return "12345";
            default:
                return ""; // Empty string if no specific default needed
        }
    }

    public static List<String> getGeneratedTempFiles() {
        return generatedTempFiles;
    }
}
