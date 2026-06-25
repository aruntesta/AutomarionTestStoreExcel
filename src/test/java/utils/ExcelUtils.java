package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    private XSSFWorkbook workbook;
    private DataFormatter formatter = new DataFormatter();

    public ExcelUtils(String filePath) {

        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
        } catch (IOException e) {
            throw new RuntimeException("Unable to open Excel file : " + filePath);
        }

    }

    public String getCellData(String sheetName, int rowNum, int colNum) {

        XSSFSheet sheet = workbook.getSheet(sheetName);

        return formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));

    }

    public void closeWorkbook() {

        try {
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}