package utils;

import dto.ScenarioData;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtils {
    private static final String RESOURCES_PATH = "src/main/resources/";
    private static final String SCENARIO_DATA_PATH = "src/test/resources/tenants/testdata/" + ConfigManager.getProperty("tentant") + "/excel/";
    private static Workbook workbook;
    private static Sheet sheet;
//    private static final String SCENARIO_FILE_PATH = "src/main/resources/tentant/testdata/tenant2/excel/test_scenarios.xlsx";

    public static List<ScenarioData> readScenarios(String fileName, String sheetName) {
        List<ScenarioData> scenariosList = new ArrayList<>();
        try {
            openExcelFile(SCENARIO_DATA_PATH + fileName, sheetName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Iterator<Row> iterator = sheet.iterator();
        iterator.next(); //skip header row

        while (iterator.hasNext()) {
            Row row = iterator.next();

            ScenarioData scenarioData = new ScenarioData.Builder()
                    .setScenarioId(getCellValue(row.getCell(0)))
                    .setyyId(getCellValue(row.getCell(1)))
                    .build();

            scenariosList.add(scenarioData);
        }

        return scenariosList;
    }

    public static ScenarioData getScenarioById(String fileName, String sheetName, String scenarioId) {
        List<ScenarioData> scenarioDataList = readScenarios(fileName, sheetName);
        return scenarioDataList.stream()
                .filter(scenarioData -> scenarioData.getScenarioId().equalsIgnoreCase(scenarioId))
                .findFirst()
                .orElse(null);
    }

    public static void openExcelFile(String filePath, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            throw new IllegalArgumentException("Sheet not found: " + sheetName);
        }
    }

    private static String getCellValue(Cell cell) {
        if (cell == null)
            return "";

        if (cell.getCellType() == CellType.STRING) {
            return cell.getStringCellValue();
        } else if (cell.getCellType() == CellType.NUMERIC) {
            return String.valueOf((int) cell.getNumericCellValue());
        }

        return "";
    }

    public static String getCellValue(int rowNum, int colNum) {
        Row row = sheet.getRow(rowNum);
        Cell cell = row.getCell(colNum);
        return cell.getStringCellValue();
    }

    public static void setCellValue(int rowNum, int colNum, String data) throws IOException {
        Row row = sheet.getRow(rowNum);
        Cell cell = row.createCell(colNum);
        cell.setCellValue(data);
        FileOutputStream fos = new FileOutputStream(RESOURCES_PATH + "path/to/excel/file.xlsx");
        workbook.write(fos);
        fos.close();
    }

    public static void closeExcelFile() throws IOException {
        workbook.close();
    }
}
