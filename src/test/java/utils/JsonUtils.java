package utils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

public class JsonUtils {

    public static String readFileAsString(String filePath) throws Exception {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }

    public static String encodeFileToBase64(String filePath) throws Exception {
        byte[] fileContent = Files.readAllBytes(Paths.get(filePath));
        return Base64.getEncoder().encodeToString(fileContent);
    }

    public static String prepareRequestWithBase64Data(String requestTemplateFilePath, String dataFilePath, String dataFileName) throws Exception {
        // Read request template
        String requestJson = readFileAsString(requestTemplateFilePath);
        JSONObject jsonObject = new JSONObject(requestJson);

        // Encode yy data in Base64
        String base64Data = encodeFileToBase64(dataFilePath + dataFileName);
        JSONArray yyArray = new JSONArray();
        yyArray.put(base64Data);
        // Replace the placeholder in the request JSON
        jsonObject.getJSONObject("data").put("X12_837_xxxxxx", yyArray);

        return jsonObject.toString();
    }

    public static String prepareRequestWithBase64Data(String requestTemplateFilePath, String updatedxyzFilePath) throws Exception {
        // Read request template
        String requestJson = readFileAsString(requestTemplateFilePath);
        JSONObject jsonObject = new JSONObject(requestJson);

        // Encode updated xyz file to Base64
        String base64Data = encodeFileToBase64(updatedxyzFilePath);
        JSONArray yyArray = new JSONArray();
        yyArray.put(base64Data);

        // Replace the placeholder in the request JSON
        jsonObject.getJSONObject("data").put("X12_837_xxxxx", yyArray);

        return jsonObject.toString();
    }

}

