package utilities;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Reads test data from an Excel file in src/test/resources.
 * The TestData sheet has two columns, Key and Value. The first row is the header.
 * If you pass -Dkey=value it wins over the Excel value.
 */
public class ExcelReader {

    private static final String SHEET_NAME = "TestData";

    private final Map<String, String> data = new HashMap<>();

    public ExcelReader(String fileName) {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                throw new IllegalStateException("File not found in resources: " + fileName);
            }
            try (Workbook workbook = new XSSFWorkbook(input)) {
                Sheet sheet = workbook.getSheet(SHEET_NAME);
                if (sheet == null) {
                    throw new IllegalStateException("Sheet not found: " + SHEET_NAME);
                }
                // DataFormatter returns the cell as text, like it shows in Excel
                DataFormatter formatter = new DataFormatter();
                for (Row row : sheet) {
                    if (row.getRowNum() == 0) {
                        continue; // header
                    }
                    String key = formatter.formatCellValue(row.getCell(0)).trim();
                    if (!key.isEmpty()) {
                        data.put(key, formatter.formatCellValue(row.getCell(1)));
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + fileName, e);
        }
    }

    public String get(String key) {
        String value = System.getProperty(key, data.get(key));
        // isBlank() is also true for a value with only spaces
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing or empty test data: " + key);
        }
        return value.trim();
    }

    /** same as get(key) but fills the %s with the values */
    public String get(String key, Object... values) {
        return String.format(get(key), values);
    }
}
