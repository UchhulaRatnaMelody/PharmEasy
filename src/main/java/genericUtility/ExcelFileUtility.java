package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	public String readDataFromExcel(String sheetName, int rowNum, int cellNum) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/PharmEasy.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
        Cell cell = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum);

        String data;
        switch (cell.getCellType()) {
            case STRING:
                data = cell.getStringCellValue();
                break;
            case NUMERIC:
                data = String.valueOf(cell.getNumericCellValue());
                break;
            case BOOLEAN:
                data = String.valueOf(cell.getBooleanCellValue());
                break;
            default:
                data = "";
        }

        wb.close();
        return data;
    }

    /**
     * Get total row count from a sheet.
     */
    public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {
        FileInputStream fis = new FileInputStream("./src/test/resources/PharmEasy.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        int rowCount = wb.getSheet(sheetName).getLastRowNum();
        wb.close();
        return rowCount;
    }
    
    public Object[][] readAllData(String sheetName) throws EncryptedDocumentException, IOException {
        FileInputStream fis = new FileInputStream("./src/test/resources/PharmEasy.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetName);
        int rowCount = sheet.getPhysicalNumberOfRows();
        int cellCount = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rowCount - 1][cellCount];

        for (int i = 1; i < rowCount; i++) { // Start from 1 to skip header
            for (int j = 0; j < cellCount; j++) {
                data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
            }
        }

        wb.close();
        return data;
    }



}
