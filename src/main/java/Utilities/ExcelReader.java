package Utilities;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {

    private static final String FILE_PATH = "D:\\My Learnings\\Selenium+Cucumber+Java\\Booking.com_Selenium_Practice\\booking_app_selenium_practice\\src\\main\\java\\TestData\\TestDataSheet.xlsx";
    private static final DataFormatter FORMATTER = new DataFormatter();

    public static Map<String, String> getRowData(String sheetName, String testCaseId) {
        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) 
                {
                    throw new RuntimeException("Sheet not found: " + sheetName);
                }
            else{
                Row header = sheet.getRow(0);

                for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                    Row row = sheet.getRow(i);
                    if (row == null) continue;
                    if (FORMATTER.formatCellValue(row.getCell(0)).equalsIgnoreCase(testCaseId)) {
                        Map<String, String> data = new HashMap<>();
                        for (int c = 0; c < header.getLastCellNum(); c++) {
                            data.put(FORMATTER.formatCellValue(header.getCell(c)),
                                    FORMATTER.formatCellValue(row.getCell(c)));
                        }
                        return data;
                    }
                }
            }
            throw new RuntimeException("TestCaseID not found: " + testCaseId);
        } 
        catch (Exception e) {
            throw new RuntimeException("Excel read failed: " + e.getMessage(), e);
        }
    }

}
