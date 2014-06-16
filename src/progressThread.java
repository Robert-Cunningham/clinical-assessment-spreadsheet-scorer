
public class progressThread implements Runnable{
static boolean run = false;
static int currentProg = 0;
	public void run(){
		while(true){
		if(Spreadsheet.progress != null){
			 Spreadsheet.progress.setValue(currentProg);
		}
	}
	}
}

