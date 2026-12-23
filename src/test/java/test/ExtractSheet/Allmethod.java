package test.ExtractSheet;

import org.apache.poi.ss.usermodel.*;
import java.io.*;

public class Allmethod {

    //user defined method:-accept sheet name, row number, cell number & return the data
    public static Object getData(String sheetName, int rowNum, int cellNum) {
        try {
            FileInputStream file = new FileInputStream("C:/Users/Shrinath/Desktop/Book1.xlsx");
            Cell cell = WorkbookFactory.create(file).getSheet(sheetName).getRow(2).getCell(1);

            if (cell.getCellType() == CellType.STRING)
                return cell.getStringCellValue();      //String
            else if (DateUtil.isCellDateFormatted(cell))
                return cell.getDateCellValue();        //Date
            else
                return cell.getNumericCellValue();     //double
        } catch (Exception e) {
            return e;                                  //return the error if anything fails
        }
    }

    public static void main(String[] args)
    {
        System.out.println(getData("Sheet1", 1, 0));

    }
}