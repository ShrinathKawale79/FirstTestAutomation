package test.ExtractSheet;

import org.apache.poi.ss.usermodel.*;
import java.io.*;
import java.util.Date;

public class Demo {
    public static void main(String[] args) throws IOException {
        String path = "C:/Users/Shrinath/Desktop/Book1.xlsx";  //file path
        FileInputStream file = new FileInputStream(path);//TO get the data in sheet use this method

        //use method chaining to extract the data in sheet:-get the Date/Time data in excelsheet
        Date data = WorkbookFactory.create(file).getSheet("Sheet1").getRow(18).getCell(1).getDateCellValue();
        System.out.println(data);
//Note:-1]if the inside table string type data so it will declared with (string) Data Type & method declared -getStringCellValue();
// 2]if inside the table the data is integer it will be declared by (double) Data type & method declared -getNumericCellValue();
//3]if inside table data type is Date/Time so it will be declared (Date) Data type & method declared -getDateCellValue();

    }
}

