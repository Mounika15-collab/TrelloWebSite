package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelReader
{
    private Workbook workbook;
    private FileInputStream fileInputStream;
    private Sheet sheet;
    private Row headerRow;
    private int rowCount=0;
    private Row row;
    private int colNum=0;
    private Cell cell;
    List<Map<String,String>> columnData;

    public String filePath;

    public ExcelReader(String filePath) throws IOException
    {
        columnData=new ArrayList<>();
        this.filePath=filePath;
        fileInputStream=new FileInputStream(filePath);
        workbook= WorkbookFactory.create(fileInputStream);
    }

    public List<Map<String, String>> readData(String sheetName) throws Exception
    {
        Sheet sheet = workbook.getSheet(sheetName);

        Row headerRow = sheet.getRow(0); // column names
        int lastRow = sheet.getLastRowNum();

        List<Map<String, String>> allData = new ArrayList<>();

        for (int r = 1; r <= lastRow; r++)
        {
            Row currentRow = sheet.getRow(r);
            Map<String, String> rowData = new HashMap<>();

            for (int c = 0; c < headerRow.getPhysicalNumberOfCells(); c++) {

                String key = headerRow.getCell(c).getStringCellValue();
                Cell cell = currentRow.getCell(c);

                String value = "";

                if (cell != null)
                {
                    switch (cell.getCellType())
                    {
                        case STRING:
                            value = cell.getStringCellValue();
                            break;
                        case NUMERIC:
                            value = String.valueOf(cell.getNumericCellValue());
                            break;
                        case BOOLEAN:
                            value = String.valueOf(cell.getBooleanCellValue());
                            break;
                        default:
                            value = "";
                    }
                }

                rowData.put(key, value);
            }

            allData.add(rowData);
        }

        return allData;
    }

    public void writeResultToExistingColumn(String sheetName,int rowIndex,String columnName,String value) throws Exception
    {
        sheet = workbook.getSheet(sheetName);

        headerRow = sheet.getRow(0);
        int resultColIndex = -1;

        for (int c = 0; c < headerRow.getLastCellNum(); c++)
        {
            String header = headerRow.getCell(c).getStringCellValue();
            if (header != null &&
                    header.equalsIgnoreCase(columnName))
            {
                resultColIndex = c;
                break;
            }
        }

        row = sheet.getRow(rowIndex);
        if (row == null) {
            row = sheet.createRow(rowIndex);
        }

        cell = row.getCell(resultColIndex);
        if (cell == null) {
            cell = row.createCell(resultColIndex);
        }
        cell.setCellValue(value);
    }

    public void saveAndClose() throws Exception {
        FileOutputStream fos = new FileOutputStream(filePath);
        workbook.write(fos);
        fos.close();
        workbook.close();
    }
}
