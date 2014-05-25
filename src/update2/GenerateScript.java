package update2;
import java.util.*;
public class GenerateScript {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String [] typeArray = {"IS", "FI", "IaS", "FS", "AS", "CS", "STR"};
		int currentType = 0; //current type of score that data is begin entered for.
		Scanner sc = new Scanner(System.in);
		StringBuilder strbld = new StringBuilder();
		int scale = 0;
		while(1==1){
			//System.out.println("Use the same Metric? (0 to change metric; all other numbers continue with same metric)");
			
			
			scale = scale+1;
			System.out.println("Please input the minimum raw score: [-1 to switch scales, -3 to terminate the program.]");
			int minraw = sc.nextInt();
			if(minraw == -3){break;}
			if(minraw == -1) {
				System.out.println("Moving to next type of test. Next Type is " + typeArray[currentType+1]);  //Test for changing scale
				currentType = currentType+1;
				scale = 1;
				System.out.println("Please input the minimum raw score:");
				minraw = sc.nextInt();}
			else {System.out.println("Will continue using " + typeArray[currentType]);}
			System.out.println("Please input the maximum raw score:");
			int maxraw = sc.nextInt();
			/*System.out.println("Please input the corresponding percentile: [If the scale does not equal the floowing number, enter -. Number:" + scale + "]");
			int percent = sc.nextInt();
			if(percent < 0){
			System.out.println("Please input the corresponding scaled score:");
			scale = sc.nextInt();
			percent = percent*-1; */
			int percent = 0;
			if(scale == 1){percent = 1;}
			if(scale == 2){percent = 1;}
			if(scale == 3){percent = 1;}
			if(scale == 4){percent = 2;}
			if(scale == 5){percent = 5;}
			if(scale == 6){percent = 9;}
			if(scale == 7){percent = 16;}
			if(scale == 8){percent = 25;}
			if(scale == 9){percent = 37;}
			if(scale == 10){percent = 50;}
			if(scale == 11){percent = 63;}
			if(scale == 12){percent = 75;}
			if(scale == 13){percent = 84;}
			if(scale == 14){percent = 91;}
			if(scale == 15){percent = 95;}
			if(scale == 16){percent = 98;}
			if(scale == 17){percent = 99;}
			if(scale == 18){percent = 99;}
			if(scale == 19){percent = 99;}
			if(scale == 20){percent = 99;}
			strbld.append("if(scoreDatabase[" + currentType + "][0] >= " + minraw + " && scoreDatabase[" + currentType + "][0] <= " + maxraw + ") {scoreDatabase[" + currentType + "][1] = " + scale + "; scoreDatabase[" + currentType + "][2] = " + percent + ";} \n");
		}
		System.out.println("Program Terminated. Generating output...");
		System.out.println(strbld.toString());
	}

}
