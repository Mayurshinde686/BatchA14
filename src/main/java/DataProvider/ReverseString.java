package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReverseString 
{
	public void readExcel2() throws IOException 
	{
		FileInputStream fls=new FileInputStream("D:\\Selenium\\Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fls);
		Sheet sh=wb.getSheet("Sheet2");
		int row= sh.getPhysicalNumberOfRows();
		int col=sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("Reverse the string");
		for(int i=0;i<row;i++) 
		{
			for(int j=0;j<col;j++) 
			{
				String str=sh.getRow(i).getCell(j).toString();
				String str1="";
				for(int l=str.length()-1;l>=0;l--)
				{
					str1+=str.charAt(l);
				}
				System.out.println("Original: "+str+" Reverse: "+str1);
			}
		}
		
		System.out.println("Remove Duplicate");
		for(int i=0;i<col;i++) 
		{
			for(int j=0;j<col;j++) 
			{
				String str=sh.getRow(i).getCell(j).toString();
				System.out.println(removeDuplicate(str));
			}
		}
		System.out.println(" Frequency ");
		for(int j=0;j<col;j++) {

		String stresh.getRow(i).getCell(j).toString();

		frequency(str);

		System.out.println("

		}

		");

		} public String removeDuplicate(String str){

		String res

		boolean[]banew boolean[str.length()); T for(int lentilstr.length();i++,cnt) {

		if(b[i])continue;

		for(int j=i+1;j<str.length();j++) {

		cnt++; b[3]=true;

		if(cnt==1)reseestr.charAt(1);

		return res;

		public wold frequency(String str) {
		boolean[]b=new boolean[str.length()]; oolean[str.length()]; I

		int cnt=1;

		for(int i=0;i<str.length();i++,cnt=1) { if(b[i])continue; for(int j=i+1;j<str.length();j++) { if(str.charAt(i)==str.charAt(j)) {

		}

		}

		cnt++;

		b[j]=true;

		System.out.println(str.charAt(i)+":"+cnt);

}
