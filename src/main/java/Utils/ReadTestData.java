package Utils;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ReadTestData {

    String homeDir = System.getProperty("user.dir");
    String filePath = "src/main/java/TestData/TestData.xlsx";
    InputStream inputStream = new FileInputStream(filePath);
    XSSFWorkbook workbook = new XSSFWorkbook(inputStream);

    public ReadTestData() throws IOException {
    }

    XSSFSheet sheet = workbook.getSheetAt(0);

    public String username = sheet.getRow(1).getCell(0).getStringCellValue();
    public String password = sheet.getRow(1).getCell(1).getStringCellValue();

}


