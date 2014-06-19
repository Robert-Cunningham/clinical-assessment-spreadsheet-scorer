

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;
import java.util.List;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.*;
import java.awt.event.*;

import org.apache.poi.xssf.usermodel.*;
public class Spreadsheet extends JFrame{

	//deal with the GUI
	boolean[] availableToAnalyze = new boolean[3];
	String debugInput;
	String[] selectedFileLocations;
	JLabel[] labelsForChoose;
	JButton[] buttonForChoose;
	JPanel[] panelForChoose;
	JButton analyzeButton;
	JTextField debug;
	JFileChooser fc;
	JPanel analyzeAndDebug;
	JPanel everything;
	static int currentProg;
	int maxProg;
	JTextArea debugOutput;
	boolean isFirst = true;
	static boolean needsToUpdate = false;
	static boolean debugModeActive = true;
	public static JProgressBar progress = new JProgressBar();
	Spreadsheet(){
		super("Spreadsheet Scorer");
		debugOutput = new JTextArea();
		
		try {
		UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		}
		catch(Exception e){
			debugOutput.append("botrked");
		}
		
		getContentPane().setLayout(new GridLayout(0,1));
		GridLayout mainGrid = new GridLayout(0, 2);
		everything = new JPanel();
		everything.setLayout(mainGrid);
		getContentPane().add(everything);
		
		progress = new JProgressBar();
		
		fc = new JFileChooser();
		FileNameExtensionFilter filter = new FileNameExtensionFilter("Excel", "xlsx");
		fc.setFileFilter(filter);
		selectedFileLocations = new String[3];
		panelForChoose = new JPanel[3];
		labelsForChoose = new JLabel[3];
		labelsForChoose[0] = new JLabel("Student");
		labelsForChoose[1] = new JLabel("Parent");
		labelsForChoose[2] = new JLabel("Teacher");
		buttonForChoose = new JButton[3];
		debug = new JTextField("debug", 5);
		analyzeAndDebug = new JPanel();
		
		for(int i = 0; i<3; i++){
			buttonForChoose[i] = new JButton("Browse...");
			buttonForChoose[i].addActionListener(handler);
			debug.addActionListener(handler);
			panelForChoose[i] = new JPanel();
			everything.add(panelForChoose[i]);
			panelForChoose[i].add(buttonForChoose[i]);
			everything.add(labelsForChoose[i]);
		}
		getContentPane().add(analyzeAndDebug);
		analyzeButton = new JButton("Analyze");
		analyzeAndDebug.add(analyzeButton);
		//analyzeAndDebug.add(progress);
		analyzeAndDebug.add(debug);
		analyzeButton.addActionListener(handler);
		
		buttonForChoose[0].setMnemonic(KeyEvent.VK_S);
		buttonForChoose[1].setMnemonic(KeyEvent.VK_P);
		buttonForChoose[2].setMnemonic(KeyEvent.VK_T);

		}
	
	handlerClass handler = new handlerClass();
	
	class handlerClass implements ActionListener{
		public void actionPerformed(ActionEvent e){
			if(e.getSource() == buttonForChoose[0]) { //deals with file choosing for browse buttons
				if(fc.showOpenDialog(getContentPane()) == JFileChooser.APPROVE_OPTION){
					selectedFileLocations[0] = fc.getSelectedFile().getPath();
					labelsForChoose[0].setText("<html> Student current Location : " + selectedFileLocations[0] + "</html>");
				}
			}
			
			if(e.getSource() == buttonForChoose[1]) {
				if(fc.showOpenDialog(getContentPane()) == JFileChooser.APPROVE_OPTION){
					selectedFileLocations[1] = fc.getSelectedFile().getPath();
					labelsForChoose[1].setText("<html> Student current Location : " + selectedFileLocations[1] + "</html>");
				}
			}
		
			if(e.getSource() == buttonForChoose[2]) {
				if(fc.showOpenDialog(getContentPane()) == JFileChooser.APPROVE_OPTION){
					selectedFileLocations[2] = fc.getSelectedFile().getPath();
					labelsForChoose[2].setText("<html> Student current Location : " + selectedFileLocations[2] + "</html>");
				}
			}
			
			if(e.getSource() == debug){
				debugInput = debug.getText();
			}
			
			if(e.getSource() == analyzeButton){
				for(int i = 0; i<3; i++){
					if(selectedFileLocations[i] != null){
						availableToAnalyze[i] = true;
					}
				}
				progress.setValue(0);
				needsToUpdate = true;
				if(debugInput != null && debugInput.equals("output")){
					debugModeActive = true;
					debugOutput.setFont(new Font("Courier new", Font.PLAIN, 8));
					analyzeAndDebug.add(debugOutput);
					getContentPane().add(analyzeAndDebug);
					debugOutput.append("Detected debugging mode: OUTPUT \n");
				}
				System.out.println("run");
				analyze(availableToAnalyze, debugInput, selectedFileLocations);
			}
	}}

	
	
	int numberToAnalyze(){
		int output = 0;
		for(int i = 0; i<availableToAnalyze.length; i++){
			if(availableToAnalyze[i]){output++;}
		}
		return output;
	}
	
	//deal with the processing
	//public static void main(String[] args) throws IOException, ClassNotFoundException{
	void analyze(boolean[] toAnalyze, String debug, String[] inputFileLocations){ //toAnalyze - which types do we need to do? 0-student 1-parent 2-teacher
		try{
			FileInputStream file;
			boolean[] hasCompleted = new boolean [3];
			int surveyType = -1;
			
			//Deal with input for which files to analyze, without the GUI
			/*
			Scanner sc = new Scanner(System.in);
			System.out.println("Please enter the types of data you wish to analyze. Example: parent student. If you want help, type 'help'.");
			String analyzeTypes = sc.nextLine();
			analyzeTypes = analyzeTypes.toLowerCase();
			
			if(analyzeTypes.contains("help")){
				System.out.println("Welcome to help. \nSpreadsheet Calculator [Version 1.2] \nProgram written by Robert Cunningham \nPlease ensure the following: \nThe files that you wish to input are named Parent.xlsx, Student.xlsx, and Teacher.xlsx, and are all XLSX file formats. \nSaid files are in the same folder as SpreadsheetScorer.jar. \nYour command prompt or terminal is pointed toward said folder. \nAll input files are not corrupted (can be opened by Excel). \n Help still a work in progress.");
			}
			else{
			System.out.println("Reading data... Understood the following: [Student: " + analyzeTypes.contains("student") + "][Parent: " + analyzeTypes.contains("parent") + "][Teacher: " + analyzeTypes.contains("teacher") + "]");}
			*/
			for(int i = 0; i<=2; i++){
			if(toAnalyze[0] && hasCompleted[0] == false){file = new FileInputStream(new File(inputFileLocations[0])); hasCompleted[0] = true; surveyType = 0;}
			else if(toAnalyze[1] && hasCompleted[1] == false){file = new FileInputStream(new File(inputFileLocations[1])); hasCompleted[1] = true; surveyType = 1;}
			else if(toAnalyze[2] && hasCompleted[2] == false){file = new FileInputStream(new File(inputFileLocations[2])); hasCompleted[2] = true; surveyType = 2;}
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
		            	if(isFirst){
		            		isFirst = false;
		            		progress.setMaximum(rows*numberToAnalyze());
		            		progress.setMinimum(0);
		            		System.out.println(rows*cols*numberToAnalyze());
		            		debugOutput.append(rows*cols*numberToAnalyze() + "\n");
		            	}
		                cell = row.getCell(c);
		                if(cell != null) {
		                	//if(c==0 && cell.getStringCellValue().equals("Parent Rating Scale")){derp.responseType = 1;}
		                	//if(c==0 && cell.getStringCellValue().equals("Workers Rating Scale")){derp.responseType = 2;}
		                	//if(c==0 && cell.getStringCellValue().equals("Student Scale")){derp.responseType = 0;}
		                	
		                	derp.responseType = surveyType;
		                	
		                	if(c==13){derp.scoreDatabase[0][0] = (int) cell.getNumericCellValue();}
		                	if(c==16){derp.scoreDatabase[1][0] = (int) cell.getNumericCellValue();}
		                	if(c==19){derp.scoreDatabase[2][0] = (int) cell.getNumericCellValue();}
		                	if(c==22){derp.scoreDatabase[3][0] = (int) cell.getNumericCellValue();}
		                	if(c==25){derp.scoreDatabase[4][0] = (int) cell.getNumericCellValue();}
		                	if(c==28 && (derp.responseType == 0 || derp.responseType == 1)){derp.scoreDatabase[5][0] = (int) cell.getNumericCellValue();}
		                	
		                	if(c==4 && cell.getStringCellValue().equals("Male")){derp.gender = false;}//set gender of derp, 5 is the gender column.
		                	
		                	
		                
		derp.calculate();
		derp.calculateStrength();
		list.add(derp);

		
		if(c==14){cell.setCellValue(derp.scoreDatabase[0][2]);}//begin adding scores for current row
		if(c==15){cell.setCellValue(derp.scoreDatabase[0][1]);}
		if(c==17){cell.setCellValue(derp.scoreDatabase[1][2]);}
		if(c==18){cell.setCellValue(derp.scoreDatabase[1][1]);}
		if(c==20){cell.setCellValue(derp.scoreDatabase[2][2]);}
		if(c==21){cell.setCellValue(derp.scoreDatabase[2][1]);}
		if(c==23){cell.setCellValue(derp.scoreDatabase[3][2]);}
		if(c==24){cell.setCellValue(derp.scoreDatabase[3][1]);}
		if(c==26){cell.setCellValue(derp.scoreDatabase[4][2]);}
		if(c==27){cell.setCellValue(derp.scoreDatabase[4][1]);}
		if(c==29){cell.setCellValue(derp.scoreDatabase[5][2]);}
		if(c==30){cell.setCellValue(derp.scoreDatabase[5][1]);} 
		if(c==28){cell.setCellValue(derp.scoreDatabase[6][2]);}
		if(c==29){cell.setCellValue(derp.scoreDatabase[6][1]);}
		if(c==30){cell.setCellValue(derp.scoreDatabase[6][0]);}

		//else{cell.setCellValue(0);} 

		   }
		            }}
		        currentProg++;
		        progressThread.currentProg++;
		   }
		   debugOutput.append("Scores analyzed. \n");
		   //for(int n = 0; n < 100; n++){
	//System.out.println(list.get(n).scoreDatabase[0][0]);
	//System.out.println(list.get(n).scoreDatabase[0][1]);
	//System.out.println(list.get(n).scoreDatabase[0][2]);}
	//list.get(35).responsenumber = 1;
		   
		   //begin writing data to file
		   debugOutput.append("Adding data to spreadsheet... \n");
		   
		   if(surveyType == 0){
		    FileOutputStream outputStream = new FileOutputStream("StudentOutput.xlsx");
		   wb.write(outputStream);}
		   
		   if(surveyType == 1){
			    FileOutputStream outputStream = new FileOutputStream("ParentOutput.xlsx");
			   wb.write(outputStream);}
		   
		   if(surveyType == 2){
			    FileOutputStream outputStream = new FileOutputStream("TeacherOutput.xlsx");
			   wb.write(outputStream);}
		  debugOutput.append("Spreadsheet write sucessful. Program terminating. \n");
			}
		  
		} catch (Throwable e) {
			debugOutput.append(e.getMessage());
			JOptionPane.showMessageDialog(null, e.getStackTrace());
		}
	}

}
