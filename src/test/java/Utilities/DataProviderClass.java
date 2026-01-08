package Utilities;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;

public class DataProviderClass {
    @DataProvider(name = "dp")
    public Object [][]getDataFromExcel() throws IOException {
        String path="/home/policyx/Downloads/Starcart.xlsx";
        ExcelUtilityFile file=new ExcelUtilityFile(path);
        int row=file.getRowCount("Sheet2");
        int cell=file.getCellCount("Sheet2",0);
        Object data[][]=new Object[row][cell];
        System.out.println("totalrow"+row+"total"+cell);
        for(int r=1; r<row; r++){
            for(int c=0;c<cell-1;c++){


                data[r-1][c]=file.getCellData("Sheet2",r,c);
                System.out.println("Row: " + r + " Col: " + c + " Data: " + data[r-1][c]);
            }
            data[r-1][11] = r;
        }
        return data;
    }
}
