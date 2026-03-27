package DataProvider;

import java.io.FileInputStream;
import java.util.Iterator;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class DataProviderLoop 
{
	@DataProvider(name = "dwslogin")
	Object[][]obj=new Object[3][2];
	FileInputStream fls=new FileInputStream("D:\\\\New folder\\\\Book1.xlsx");
	Workbook wb=WorkbookFactory.create(fls);
	Sheet sh=wb.getSheet("Sheet1");
	int row=sh.getPhysicalNumberOfRows();
	int colom=sh.getRow(0).getPhysicalNumberOfCells();
	System.out.println(row+" --- "+colom);
	Object[][]obj=new Object[row][colom];
	for(int i=0;i<row;i++)
	{
		for(int j=0;j<colom;j++)
		{
			obj
		}
	}
}
