package update2;
import java.util.*;
public class GenerateScriptStrength {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StringBuilder strbld = new StringBuilder();
		int scale = 0;
		while(1==1){
			//System.out.println("Use the same Metric? (0 to change metric; all other numbers continue with same metric)");
			
			
			scale = scale+1;
			System.out.println("Please input the minimum raw score: [-1 to switch scales, -3 to terminate the program.]");
			int sum = sc.nextInt();
			if(sum == -3){break;}
			/*else {System.out.println("Will continue using " + typeArray[currentType]);}
			System.out.println("Please input the maximum raw score:");
			int maxraw = sc.nextInt();*/
			System.out.println("Please input the corresponding percentile: [If the scale does not equal the floowing number, enter -. Number:" + scale + "]");
			int percent = sc.nextInt();
			System.out.println("Please input the corresponding scaled score:");
			scale = sc.nextInt();

			strbld.append("if(scoreDatabase[6][0] == " + sum + ") {scoreDatabase[6][1] = " + scale + "; scoreDatabase[6][2] = " + percent + ";} \n");
		}
		System.out.println("Program Terminated. Generating output...");
		System.out.println(strbld.toString());
	}

}
