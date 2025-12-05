
package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {
    
    public static Object[][] getLoginTestData() {
        System.out.println(" Loading test data from Excel...");
        List<Object[]> testData = new ArrayList<>();
        
        try {
            String filePath = "test-data/test_data.xlsx";
            File file = new File(filePath);
            
            if (!file.exists()) {
                System.out.println(" Excel file not found at: " + file.getAbsolutePath());
                System.out.println(" Using default test data");
                return getDefaultTestData();
            }
            
            FileInputStream inputStream = new FileInputStream(file);
            Workbook workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheetAt(0); // Pehla sheet use karenge
            
            // Header row skip karenge, data row 1 se start karenge
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    String username = getCellValue(row.getCell(0));
                    String password = getCellValue(row.getCell(1));
                    String expectedResult = getCellValue(row.getCell(2));
                    
                    if (!username.isEmpty() && !username.equals("username")) {
                        testData.add(new Object[]{username, password, expectedResult});
                        System.out.println(" Loaded: " + username + " | " + password + " | " + expectedResult);
                    }
                }
            }
            
            workbook.close();
            inputStream.close();
            
            System.out.println(" Total test cases loaded: " + testData.size());
            
        } catch (Exception e) {
            System.out.println(" Error reading Excel file: " + e.getMessage());
            return getDefaultTestData();
        }
        
        if (testData.isEmpty()) {
            System.out.println(" No data found in Excel, using default data");
            return getDefaultTestData();
        }
        
        return testData.toArray(new Object[0][0]);
    }
    
    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                return String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }
    
    private static Object[][] getDefaultTestData() {
        System.out.println(" Using default test data");
        List<Object[]> defaultData = new ArrayList<>();
        defaultData.add(new Object[]{"standard_user", "secret_sauce", "success"});
        defaultData.add(new Object[]{"locked_out_user", "secret_sauce", "error"});
        defaultData.add(new Object[]{"problem_user", "secret_sauce", "success"});
        return defaultData.toArray(new Object[0][0]);
    }
}