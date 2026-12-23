package test.ExtractSheet;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import java.io.FileInputStream;
import java.io.IOException;

public class Getlast {
    public static void main(String[] args) throws IOException {
        String path = "C:/Users/Shrinath/Desktop/Book1.xlsx";  //file path
        FileInputStream file = new FileInputStream(path);

        //1.use method chaining to get the last row number (index starts from 0)
        int lastRow = WorkbookFactory.create(file).getSheet("Sheet1").getLastRowNum();
        System.out.println("Last row number: " + lastRow);

        //2.get the last cell number of a row (this is last cell index + 1)
        FileInputStream file2 = new FileInputStream(path);
        int lastCell = WorkbookFactory.create(file2).getSheet("Sheet1").getRow(0).getLastCellNum();
        System.out.println("Last cell number: " + lastCell);

//Note:-1]getLastRowNum() returns int & starts from 0, so total rows = getLastRowNum() + 1
// 2]getLastCellNum() returns short & it is the last cell index + 1, so it is already the total cells in that row
//3]getRow(0) is the first row, so this gives the total columns of the header row
    }
}

