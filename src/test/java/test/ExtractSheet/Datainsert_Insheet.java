package test.ExtractSheet;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

public class Datainsert_Insheet {
        public static void main(String[] args) throws IOException {
            String path = "C:/Users/Shrinath/Desktop/Book1.xlsx";  //file path
            FileInputStream file = new FileInputStream(path);

            Workbook workbook = WorkbookFactory.create(file);
            Sheet sheet = workbook.getSheet("Sheet1");
            file.close();                                          //close before writing

            //create a new row & cells, then set the data
            Row row = sheet.createRow(20);
            row.createCell(0).setCellValue("Tester_6");            //String
            row.createCell(1).setCellValue(12345.67);              //Number (double)
            row.createCell(2).setCellValue(new Date());            //Date/Time

            //Date needs a date format, or Excel shows it as a plain number
            CellStyle style = workbook.createCellStyle();
            style.setDataFormat(workbook.createDataFormat().getFormat("dd-MM-yyyy HH:mm:ss"));
            row.getCell(2).setCellStyle(style);

            //send the data to the excel sheet (save the file)
            FileOutputStream out = new FileOutputStream(path);
            workbook.write(out);
            out.close();
            workbook.close();

            System.out.println("Data written successfully");
        }
    }

