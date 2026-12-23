package test.ExtractSheet;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class AllData_Retrive {
        public static void main(String[] args) throws IOException {
            String path = "C:/Users/Shrinath/Desktop/Book1.xlsx";  //file path
            FileInputStream file = new FileInputStream(path);

            //get the sheet
            Sheet sheet = WorkbookFactory.create(file).getSheet("Sheet1");

            //rows: use <= with getLastRowNum()
            for (int i = 0; i <= sheet.getLastRowNum(); i++)
            {

                String line = "";

                //cells: use < with getLastCellNum()
                for (int j = 0; j < sheet.getRow(i).getLastCellNum(); j++)
                {
                    line = line + sheet.getRow(i).getCell(j).getStringCellValue() + ", ";
                }
                System.out.println(line.trim());   //trim() removes the last extra space
            }
        }
    }

