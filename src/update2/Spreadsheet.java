package update2;
/*
 * Version 1.3
 * Bugs:
 * Does not work for parent and teacher data
 * Issues calculating Strength index data
 */

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

import org.apache.poi.xssf.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class Spreadsheet {

	/**
	 * @param args
	 */
	public static void main(String[] args) throws IOException, ClassNotFoundException{
		try{
			Scanner sc = new Scanner(System.in);
			System.out.println("Please enter the types of data you wish to analyze. Example: parent student. If you want help, type 'help'.");
			String analyzeTypes = sc.nextLine();
			boolean[] hasCompleted = new boolean [3];
			analyzeTypes = analyzeTypes.toLowerCase();
			FileInputStream file;
			int surveyType = -1;
			if(analyzeTypes.contains("help")){
				System.out.println("Welcome to help. \nSpreadsheet Calculator [Version 1.2] \nProgram written by Robert Cunningham \nPlease ensure the following: \nThe files that you wish to input are named Parent.xlsx, Student.xlsx, and Teacher.xlsx, and are all XLSX file formats. \nSaid files are in the same folder as SpreadsheetScorer.jar. \nYour command prompt or terminal is pointed toward said folder. \nAll input files are not corrupted (can be opened by Excel). \n Help still a work in progress.");
			}
			else{
			System.out.println("Reading data... Understood the following: [Student: " + analyzeTypes.contains("student") + "][Parent: " + analyzeTypes.contains("parent") + "][Teacher: " + analyzeTypes.contains("teacher") + "]");
			for(int i = 0; i<=2; i++){
			if(analyzeTypes.contains("student") && hasCompleted[0] == false){file = new FileInputStream(new File("Student.xlsx")); hasCompleted[0] = true; surveyType = 0;}
			else if(analyzeTypes.contains("parent") && hasCompleted[1] == false){file = new FileInputStream(new File("Parent.xlsx")); hasCompleted[1] = true; surveyType = 1;}
			else if(analyzeTypes.contains("teacher") && hasCompleted[2] == false){file = new FileInputStream(new File("Teacher.xlsx")); hasCompleted[2] = true; surveyType = 2;}
			else{break;}
		XSSFWorkbook wb = new XSSFWorkbook(file);
	    XSSFSheet sheet = wb.getSheetAt(0);
	    XSSFRow row;
	    XSSFCell cell;
	    int rows = sheet.getPhysicalNumberOfRows();

	    int cols = sheet.getRow(0).getPhysicalNumberOfCells(); //number of columns in row 0.
		List<Response> list = new ArrayList<Response>(); //main list of respondents

		   for(int r = 1; r < rows; r++) {
		      Response derp = new Response(); //for each row, make a new response object
		       row = sheet.getRow(r);
		        if(row != null) {
		            for(int c = 0; c < cols; c++) {
		                cell = row.getCell(c);
		                if(cell != null) {
		                	//if(c==0 && cell.getStringCellValue().equals("Parent Rating Scale")){derp.responseType = 1;}
		                	//if(c==0 && cell.getStringCellValue().equals("Workers Rating Scale")){derp.responseType = 2;}
		                	//if(c==0 && cell.getStringCellValue().equals("Student Scale")){derp.responseType = 0;}
		                	
		                	derp.responseType = surveyType;
		                	
		                	if(c==19){derp.scoreDatabase[0][0] = (int) cell.getNumericCellValue();}
		                	if(c==22){derp.scoreDatabase[1][0] = (int) cell.getNumericCellValue();}
		                	if(c==25){derp.scoreDatabase[2][0] = (int) cell.getNumericCellValue();}
		                	if(c==28){derp.scoreDatabase[3][0] = (int) cell.getNumericCellValue();}
		                	if(c==31){derp.scoreDatabase[4][0] = (int) cell.getNumericCellValue();}
		                	if(c==34 && (derp.responseType == 0 || derp.responseType == 1)){derp.scoreDatabase[5][0] = (int) cell.getNumericCellValue();}
		                	
		                	if(c==9 && cell.getStringCellValue().equals("Male")){derp.gender = false;}//set gender of derp, 5 is the gender column.
		                	
		                	
		                
		derp.calculate();
		derp.calculateStrength();
		list.add(derp);

		
		if(c==20){cell.setCellValue(derp.scoreDatabase[0][2]);}//begin adding scores for current row
		if(c==21){cell.setCellValue(derp.scoreDatabase[0][1]);}
		if(c==23){cell.setCellValue(derp.scoreDatabase[1][2]);}
		if(c==24){cell.setCellValue(derp.scoreDatabase[1][1]);}
		if(c==26){cell.setCellValue(derp.scoreDatabase[2][2]);}
		if(c==27){cell.setCellValue(derp.scoreDatabase[2][1]);}
		if(c==29){cell.setCellValue(derp.scoreDatabase[3][2]);}
		if(c==30){cell.setCellValue(derp.scoreDatabase[3][1]);}
		if(c==32){cell.setCellValue(derp.scoreDatabase[4][2]);}
		if(c==33){cell.setCellValue(derp.scoreDatabase[4][1]);}
		if(c==35){cell.setCellValue(derp.scoreDatabase[5][2]);}
		if(c==36){cell.setCellValue(derp.scoreDatabase[5][1]);} 
		if(c==93){cell.setCellValue(derp.scoreDatabase[6][2]);}
		if(c==94){cell.setCellValue(derp.scoreDatabase[6][1]);}
		if(c==92){cell.setCellValue(derp.scoreDatabase[6][0]);}

		//else{cell.setCellValue(0);} 

		   }}}}
		   System.out.println("Scores analyzed.");
		   //for(int n = 0; n < 100; n++){
	//System.out.println(list.get(n).scoreDatabase[0][0]);
	//System.out.println(list.get(n).scoreDatabase[0][1]);
	//System.out.println(list.get(n).scoreDatabase[0][2]);}
	//list.get(35).responsenumber = 1;
		   
		   //begin writing data to file
		   System.out.println("Adding data to spreadsheet...");
		   
		   if(surveyType == 0){
		    FileOutputStream outputStream = new FileOutputStream("StudentOutput.xlsx");
		   wb.write(outputStream);}
		   
		   if(surveyType == 1){
			    FileOutputStream outputStream = new FileOutputStream("ParentOutput.xlsx");
			   wb.write(outputStream);}
		   
		   if(surveyType == 2){
			    FileOutputStream outputStream = new FileOutputStream("TeacherOutput.xlsx");
			   wb.write(outputStream);}
		  System.out.println("Spreadsheet write sucessful. Program terminating.");
			}}
		  
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
