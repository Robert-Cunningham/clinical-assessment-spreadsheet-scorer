
public class progressThread implements Runnable{
static boolean run = false;
static int currentProg = 0;
	public void run(){
		while(true){
		if(run == true){
			 Spreadsheet.progress.setValue(Spreadsheet.currentProg);
			 System.out.println("borked");
		}
	}
	
}
