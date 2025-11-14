package utilities;

import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilities {

    private Workbook workbook;
    private Sheet sheet;
    private int rowNumber = 0;

    public ExcelUtilities(String sheetName) {
        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet(sheetName);
        createHeaderRow();
    }

    /** Create header row */
    private void createHeaderRow() {
        Row header = sheet.createRow(rowNumber++);

        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);

        Cell cell1 = header.createCell(0);
        cell1.setCellValue("Test Name");
        cell1.setCellStyle(style);

        Cell cell2 = header.createCell(1);
        cell2.setCellValue("Status");
        cell2.setCellStyle(style);
    }

    /** Add data row */
    public void addRowData(String testName, String status) {
        Row row = sheet.createRow(rowNumber++);

        row.createCell(0).setCellValue(testName);
        row.createCell(1).setCellValue(status);
    }

    /** Save file */
    public void saveFile(String filePath) {
        try {
            // Autosize columns before saving
            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);

            FileOutputStream fileOut = new FileOutputStream(filePath);
            workbook.write(fileOut);
            fileOut.close();
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
