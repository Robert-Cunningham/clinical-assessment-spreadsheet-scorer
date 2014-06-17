import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class SpreadsheetScorer_GUI extends JFrame{
	public static void main(String[] args){
		
		//Thread progressThread = new Thread(new progressThread());
		
		//progressThread.start();
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run(){
				try{
				Spreadsheet lewindow = new Spreadsheet();
				lewindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				lewindow.setSize(300, 200);
				lewindow.setVisible(true);
				lewindow.setResizable(false);
				}catch(Exception e){}
				}
		});
	}
}
