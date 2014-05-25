package update2;

public class Response {
int responsenumber = 0;
String kidName = "Not Specified";
boolean gender = true; //0 for male, 1 for female.
int responseType = 3;
int sumofscores = 0;
 /*int ISRaw = 4;
int FIRaw = 0;
int IaSRaw = 0;
int FSRaw = 0;
int ASRaw = 0;
int CSRaw = 0;
int STRRaw = 0;
int ISScale = 0;
int FIScale = 0;
int IaSScale = 0;
int FSScale = 0;
int ASScale = 0;
int CSScale = 0;
int STRSclae = 0;
int ISPercent = 0;
int FIPercent = 0;
int IaSPercent = 0;
int FSPercent = 0;
int ASPercent = 0;
int CSPercent = 0;
int STRPercent = 0;
*/

int[][] scoreDatabase = new int[7][3];
void calculate(){
	//System.out.println("ResponseType:" + responseType);
	if(this.gender == false){ //male
		if(responseType == 0){ //student
			//System.out.println("ResponseType Still Equals 40!" + responseType);
			if(scoreDatabase[0][0] >= 0 && scoreDatabase[0][0] <= 2) {scoreDatabase[0][1] = 1; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 3 && scoreDatabase[0][0] <= 6) {scoreDatabase[0][1] = 2; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 7 && scoreDatabase[0][0] <= 10) {scoreDatabase[0][1] = 3; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 11 && scoreDatabase[0][0] <= 14) {scoreDatabase[0][1] = 4; scoreDatabase[0][2] = 2;} 
			if(scoreDatabase[0][0] >= 15 && scoreDatabase[0][0] <= 18) {scoreDatabase[0][1] = 5; scoreDatabase[0][2] = 5;} 
			if(scoreDatabase[0][0] >= 19 && scoreDatabase[0][0] <= 22) {scoreDatabase[0][1] = 6; scoreDatabase[0][2] = 9;} 
			if(scoreDatabase[0][0] >= 23 && scoreDatabase[0][0] <= 25) {scoreDatabase[0][1] = 7; scoreDatabase[0][2] = 16;} 
			if(scoreDatabase[0][0] >= 26 && scoreDatabase[0][0] <= 27) {scoreDatabase[0][1] = 8; scoreDatabase[0][2] = 25;} 
			if(scoreDatabase[0][0] >= 28 && scoreDatabase[0][0] <= 30) {scoreDatabase[0][1] = 9; scoreDatabase[0][2] = 37;} 
			if(scoreDatabase[0][0] >= 31 && scoreDatabase[0][0] <= 32) {scoreDatabase[0][1] = 10; scoreDatabase[0][2] = 50;} 
			if(scoreDatabase[0][0] >= 33 && scoreDatabase[0][0] <= 34) {scoreDatabase[0][1] = 11; scoreDatabase[0][2] = 63;} 
			if(scoreDatabase[0][0] >= 35 && scoreDatabase[0][0] <= 35) {scoreDatabase[0][1] = 12; scoreDatabase[0][2] = 75;} 
			if(scoreDatabase[0][0] >= 36 && scoreDatabase[0][0] <= 37) {scoreDatabase[0][1] = 13; scoreDatabase[0][2] = 84;} 
			if(scoreDatabase[0][0] >= 38 && scoreDatabase[0][0] <= 39) {scoreDatabase[0][1] = 14; scoreDatabase[0][2] = 91;} 
			if(scoreDatabase[0][0] >= 40 && scoreDatabase[0][0] <= 41) {scoreDatabase[0][1] = 15; scoreDatabase[0][2] = 95;
			System.out.println("Printed a score greater than 40 and less than 41.");} 
			if(scoreDatabase[0][0] >= 42 && scoreDatabase[0][0] <= 42) {scoreDatabase[0][1] = 16; scoreDatabase[0][2] = 98;} 
			if(scoreDatabase[0][0] >= 45 && scoreDatabase[0][0] <= 45) {scoreDatabase[0][1] = 17; scoreDatabase[0][2] = 99;} //End IS
			if(scoreDatabase[1][0] >= 0 && scoreDatabase[1][0] <= 0) {scoreDatabase[1][1] = 1; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 1 && scoreDatabase[1][0] <= 3) {scoreDatabase[1][1] = 2; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 4 && scoreDatabase[1][0] <= 6) {scoreDatabase[1][1] = 3; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 7 && scoreDatabase[1][0] <= 9) {scoreDatabase[1][1] = 4; scoreDatabase[1][2] = 2;} 
			if(scoreDatabase[1][0] >= 10 && scoreDatabase[1][0] <= 12) {scoreDatabase[1][1] = 5; scoreDatabase[1][2] = 5;} 
			if(scoreDatabase[1][0] >= 13 && scoreDatabase[1][0] <= 14) {scoreDatabase[1][1] = 6; scoreDatabase[1][2] = 9;} 
			if(scoreDatabase[1][0] >= 15 && scoreDatabase[1][0] <= 17) {scoreDatabase[1][1] = 7; scoreDatabase[1][2] = 16;} 
			if(scoreDatabase[1][0] >= 18 && scoreDatabase[1][0] <= 19) {scoreDatabase[1][1] = 8; scoreDatabase[1][2] = 25;} 
			if(scoreDatabase[1][0] >= 20 && scoreDatabase[1][0] <= 21) {scoreDatabase[1][1] = 9; scoreDatabase[1][2] = 37;} 
			if(scoreDatabase[1][0] >= 22 && scoreDatabase[1][0] <= 22) {scoreDatabase[1][1] = 10; scoreDatabase[1][2] = 50;} 
			if(scoreDatabase[1][0] >= 23 && scoreDatabase[1][0] <= 24) {scoreDatabase[1][1] = 11; scoreDatabase[1][2] = 63;} 
			if(scoreDatabase[1][0] >= 25 && scoreDatabase[1][0] <= 25) {scoreDatabase[1][1] = 12; scoreDatabase[1][2] = 75;} 
			if(scoreDatabase[1][0] >= 26 && scoreDatabase[1][0] <= 26) {scoreDatabase[1][1] = 13; scoreDatabase[1][2] = 84;} 
			if(scoreDatabase[1][0] >= 27 && scoreDatabase[1][0] <= 27) {scoreDatabase[1][1] = 14; scoreDatabase[1][2] = 91;} 
			if(scoreDatabase[1][0] >= 28 && scoreDatabase[1][0] <= 28) {scoreDatabase[1][1] = 15; scoreDatabase[1][2] = 95;} 
			if(scoreDatabase[1][0] >= 29 && scoreDatabase[1][0] <= 29) {scoreDatabase[1][1] = 16; scoreDatabase[1][2] = 98;} 
			if(scoreDatabase[1][0] >= 30 && scoreDatabase[1][0] <= 30) {scoreDatabase[1][1] = 17; scoreDatabase[1][2] = 99;} //end FI
			if(scoreDatabase[2][0] >= 0 && scoreDatabase[2][0] <= 6) {scoreDatabase[2][1] = 1; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 7 && scoreDatabase[2][0] <= 8) {scoreDatabase[2][1] = 2; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 9 && scoreDatabase[2][0] <= 10) {scoreDatabase[2][1] = 3; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 11 && scoreDatabase[2][0] <= 14) {scoreDatabase[2][1] = 4; scoreDatabase[2][2] = 2;} 
			if(scoreDatabase[2][0] >= 15 && scoreDatabase[2][0] <= 18) {scoreDatabase[2][1] = 5; scoreDatabase[2][2] = 5;} 
			if(scoreDatabase[2][0] >= 19 && scoreDatabase[2][0] <= 20) {scoreDatabase[2][1] = 6; scoreDatabase[2][2] = 9;} 
			if(scoreDatabase[2][0] >= 21 && scoreDatabase[2][0] <= 22) {scoreDatabase[2][1] = 7; scoreDatabase[2][2] = 16;} 
			if(scoreDatabase[2][0] >= 23 && scoreDatabase[2][0] <= 24) {scoreDatabase[2][1] = 8; scoreDatabase[2][2] = 25;} 
			if(scoreDatabase[2][0] >= 25 && scoreDatabase[2][0] <= 26) {scoreDatabase[2][1] = 9; scoreDatabase[2][2] = 37;} 
			if(scoreDatabase[2][0] >= 27 && scoreDatabase[2][0] <= 28) {scoreDatabase[2][1] = 10; scoreDatabase[2][2] = 50;} 
			if(scoreDatabase[2][0] >= 29 && scoreDatabase[2][0] <= 29) {scoreDatabase[2][1] = 11; scoreDatabase[2][2] = 63;} 
			if(scoreDatabase[2][0] >= 30 && scoreDatabase[2][0] <= 30) {scoreDatabase[2][1] = 12; scoreDatabase[2][2] = 75;} 
			if(scoreDatabase[2][0] >= 31 && scoreDatabase[2][0] <= 31) {scoreDatabase[2][1] = 13; scoreDatabase[2][2] = 84;} 
			if(scoreDatabase[2][0] >= 32 && scoreDatabase[2][0] <= 32) {scoreDatabase[2][1] = 14; scoreDatabase[2][2] = 91;} 
			if(scoreDatabase[2][0] >= 33 && scoreDatabase[2][0] <= 33) {scoreDatabase[2][1] = 15; scoreDatabase[2][2] = 95;} //End Ias
			if(scoreDatabase[3][0] >= 0 && scoreDatabase[3][0] <= 0) {scoreDatabase[3][1] = 1; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 1 && scoreDatabase[3][0] <= 1) {scoreDatabase[3][1] = 2; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 2 && scoreDatabase[3][0] <= 4) {scoreDatabase[3][1] = 3; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 5 && scoreDatabase[3][0] <= 7) {scoreDatabase[3][1] = 4; scoreDatabase[3][2] = 2;} 
			if(scoreDatabase[3][0] >= 8 && scoreDatabase[3][0] <= 9) {scoreDatabase[3][1] = 5; scoreDatabase[3][2] = 5;} 
			if(scoreDatabase[3][0] >= 10 && scoreDatabase[3][0] <= 12) {scoreDatabase[3][1] = 6; scoreDatabase[3][2] = 9;} 
			if(scoreDatabase[3][0] >= 13 && scoreDatabase[3][0] <= 14) {scoreDatabase[3][1] = 7; scoreDatabase[3][2] = 16;} 
			if(scoreDatabase[3][0] >= 15 && scoreDatabase[3][0] <= 16) {scoreDatabase[3][1] = 8; scoreDatabase[3][2] = 25;} 
			if(scoreDatabase[3][0] >= 17 && scoreDatabase[3][0] <= 18) {scoreDatabase[3][1] = 9; scoreDatabase[3][2] = 37;} 
			if(scoreDatabase[3][0] >= 19 && scoreDatabase[3][0] <= 20) {scoreDatabase[3][1] = 10; scoreDatabase[3][2] = 50;} 
			if(scoreDatabase[3][0] >= 21 && scoreDatabase[3][0] <= 21) {scoreDatabase[3][1] = 11; scoreDatabase[3][2] = 63;} 
			if(scoreDatabase[3][0] >= 22 && scoreDatabase[3][0] <= 22) {scoreDatabase[3][1] = 12; scoreDatabase[3][2] = 75;} 
			if(scoreDatabase[3][0] >= 23 && scoreDatabase[3][0] <= 24) {scoreDatabase[3][1] = 13; scoreDatabase[3][2] = 84;} 
			if(scoreDatabase[3][0] >= 25 && scoreDatabase[3][0] <= 25) {scoreDatabase[3][1] = 14; scoreDatabase[3][2] = 91;} 
			if(scoreDatabase[3][0] >= 26 && scoreDatabase[3][0] <= 26) {scoreDatabase[3][1] = 15; scoreDatabase[3][2] = 95;} 
			if(scoreDatabase[3][0] >= 27 && scoreDatabase[3][0] <= 27) {scoreDatabase[3][1] = 16; scoreDatabase[3][2] = 98;} //End SF
			if(scoreDatabase[4][0] >= 0 && scoreDatabase[4][0] <= 0) {scoreDatabase[4][1] = 1; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 1 && scoreDatabase[4][0] <= 1) {scoreDatabase[4][1] = 2; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 2 && scoreDatabase[4][0] <= 3) {scoreDatabase[4][1] = 3; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 4 && scoreDatabase[4][0] <= 5) {scoreDatabase[4][1] = 4; scoreDatabase[4][2] = 2;} 
			if(scoreDatabase[4][0] >= 6 && scoreDatabase[4][0] <= 7) {scoreDatabase[4][1] = 5; scoreDatabase[4][2] = 5;} 
			if(scoreDatabase[4][0] >= 8 && scoreDatabase[4][0] <= 8) {scoreDatabase[4][1] = 6; scoreDatabase[4][2] = 9;} 
			if(scoreDatabase[4][0] >= 9 && scoreDatabase[4][0] <= 10) {scoreDatabase[4][1] = 7; scoreDatabase[4][2] = 16;} 
			if(scoreDatabase[4][0] >= 11 && scoreDatabase[4][0] <= 11) {scoreDatabase[4][1] = 8; scoreDatabase[4][2] = 25;} 
			if(scoreDatabase[4][0] >= 12 && scoreDatabase[4][0] <= 13) {scoreDatabase[4][1] = 9; scoreDatabase[4][2] = 37;} 
			if(scoreDatabase[4][0] >= 14 && scoreDatabase[4][0] <= 14) {scoreDatabase[4][1] = 10; scoreDatabase[4][2] = 50;} 
			if(scoreDatabase[4][0] >= 15 && scoreDatabase[4][0] <= 15) {scoreDatabase[4][1] = 11; scoreDatabase[4][2] = 63;} 
			if(scoreDatabase[4][0] >= 16 && scoreDatabase[4][0] <= 17) {scoreDatabase[4][1] = 12; scoreDatabase[4][2] = 75;} 
			if(scoreDatabase[4][0] >= 18 && scoreDatabase[4][0] <= 18) {scoreDatabase[4][1] = 13; scoreDatabase[4][2] = 84;} 
			if(scoreDatabase[4][0] >= 19 && scoreDatabase[4][0] <= 19) {scoreDatabase[4][1] = 14; scoreDatabase[4][2] = 91;} 
			if(scoreDatabase[4][0] >= 20 && scoreDatabase[4][0] <= 20) {scoreDatabase[4][1] = 15; scoreDatabase[4][2] = 95;} 
			if(scoreDatabase[4][0] >= 21 && scoreDatabase[4][0] <= 21) {scoreDatabase[4][1] = 16; scoreDatabase[4][2] = 98;} 
			if(scoreDatabase[5][0] >= 0 && scoreDatabase[5][0] <= 0) {scoreDatabase[5][1] = 1; scoreDatabase[5][2] = 1;} //end AS
			if(scoreDatabase[5][0] >= 1 && scoreDatabase[5][0] <= 1) {scoreDatabase[5][1] = 2; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 2 && scoreDatabase[5][0] <= 2) {scoreDatabase[5][1] = 3; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 3 && scoreDatabase[5][0] <= 4) {scoreDatabase[5][1] = 4; scoreDatabase[5][2] = 2;} 
			if(scoreDatabase[5][0] >= 5 && scoreDatabase[5][0] <= 6) {scoreDatabase[5][1] = 5; scoreDatabase[5][2] = 5;} 
			if(scoreDatabase[5][0] >= 7 && scoreDatabase[5][0] <= 8) {scoreDatabase[5][1] = 6; scoreDatabase[5][2] = 9;} 
			if(scoreDatabase[5][0] >= 9 && scoreDatabase[5][0] <= 9) {scoreDatabase[5][1] = 7; scoreDatabase[5][2] = 16;} 
			if(scoreDatabase[5][0] >= 10 && scoreDatabase[5][0] <= 10) {scoreDatabase[5][1] = 8; scoreDatabase[5][2] = 25;} 
			if(scoreDatabase[5][0] >= 11 && scoreDatabase[5][0] <= 11) {scoreDatabase[5][1] = 9; scoreDatabase[5][2] = 37;} 
			if(scoreDatabase[5][0] >= 12 && scoreDatabase[5][0] <= 12) {scoreDatabase[5][1] = 10; scoreDatabase[5][2] = 50;} 
			if(scoreDatabase[5][0] >= 13 && scoreDatabase[5][0] <= 13) {scoreDatabase[5][1] = 11; scoreDatabase[5][2] = 63;} 
			if(scoreDatabase[5][0] >= 14 && scoreDatabase[5][0] <= 14) {scoreDatabase[5][1] = 12; scoreDatabase[5][2] = 75;} 
			if(scoreDatabase[5][0] >= 15 && scoreDatabase[5][0] <= 15) {scoreDatabase[5][1] = 13; scoreDatabase[5][2] = 84;} //end CS

		}
		if(this.responseType == 1){ //parent
			if(scoreDatabase[0][0] >= 0 && scoreDatabase[0][0] <= 2) {scoreDatabase[0][1] = 1; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 3 && scoreDatabase[0][0] <= 5) {scoreDatabase[0][1] = 2; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 6 && scoreDatabase[0][0] <= 9) {scoreDatabase[0][1] = 3; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 10 && scoreDatabase[0][0] <= 13) {scoreDatabase[0][1] = 4; scoreDatabase[0][2] = 2;} 
			if(scoreDatabase[0][0] >= 14 && scoreDatabase[0][0] <= 17) {scoreDatabase[0][1] = 5; scoreDatabase[0][2] = 5;} 
			if(scoreDatabase[0][0] >= 18 && scoreDatabase[0][0] <= 20) {scoreDatabase[0][1] = 6; scoreDatabase[0][2] = 9;} 
			if(scoreDatabase[0][0] >= 21 && scoreDatabase[0][0] <= 23) {scoreDatabase[0][1] = 7; scoreDatabase[0][2] = 16;} 
			if(scoreDatabase[0][0] >= 24 && scoreDatabase[0][0] <= 26) {scoreDatabase[0][1] = 8; scoreDatabase[0][2] = 25;} 
			if(scoreDatabase[0][0] >= 27 && scoreDatabase[0][0] <= 29) {scoreDatabase[0][1] = 9; scoreDatabase[0][2] = 37;} 
			if(scoreDatabase[0][0] >= 30 && scoreDatabase[0][0] <= 31) {scoreDatabase[0][1] = 10; scoreDatabase[0][2] = 50;} 
			if(scoreDatabase[0][0] >= 32 && scoreDatabase[0][0] <= 34) {scoreDatabase[0][1] = 11; scoreDatabase[0][2] = 63;} 
			if(scoreDatabase[0][0] >= 35 && scoreDatabase[0][0] <= 36) {scoreDatabase[0][1] = 12; scoreDatabase[0][2] = 75;} 
			if(scoreDatabase[0][0] >= 37 && scoreDatabase[0][0] <= 39) {scoreDatabase[0][1] = 13; scoreDatabase[0][2] = 84;} 
			if(scoreDatabase[0][0] >= 40 && scoreDatabase[0][0] <= 41) {scoreDatabase[0][1] = 14; scoreDatabase[0][2] = 91;} 
			if(scoreDatabase[0][0] >= 42 && scoreDatabase[0][0] <= 43) {scoreDatabase[0][1] = 15; scoreDatabase[0][2] = 95;} 
			if(scoreDatabase[0][0] >= 44 && scoreDatabase[0][0] <= 45) {scoreDatabase[0][1] = 16; scoreDatabase[0][2] = 98;} 
			if(scoreDatabase[1][0] >= 0 && scoreDatabase[1][0] <= 3) {scoreDatabase[1][1] = 1; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 4 && scoreDatabase[1][0] <= 5) {scoreDatabase[1][1] = 2; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 6 && scoreDatabase[1][0] <= 8) {scoreDatabase[1][1] = 3; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 9 && scoreDatabase[1][0] <= 11) {scoreDatabase[1][1] = 4; scoreDatabase[1][2] = 2;} 
			if(scoreDatabase[1][0] >= 12 && scoreDatabase[1][0] <= 14) {scoreDatabase[1][1] = 5; scoreDatabase[1][2] = 5;} 
			if(scoreDatabase[1][0] >= 15 && scoreDatabase[1][0] <= 17) {scoreDatabase[1][1] = 6; scoreDatabase[1][2] = 9;} 
			if(scoreDatabase[1][0] >= 18 && scoreDatabase[1][0] <= 19) {scoreDatabase[1][1] = 7; scoreDatabase[1][2] = 16;} 
			if(scoreDatabase[1][0] >= 20 && scoreDatabase[1][0] <= 21) {scoreDatabase[1][1] = 8; scoreDatabase[1][2] = 25;} 
			if(scoreDatabase[1][0] >= 22 && scoreDatabase[1][0] <= 22) {scoreDatabase[1][1] = 9; scoreDatabase[1][2] = 37;} 
			if(scoreDatabase[1][0] >= 23 && scoreDatabase[1][0] <= 24) {scoreDatabase[1][1] = 10; scoreDatabase[1][2] = 50;} 
			if(scoreDatabase[1][0] >= 25 && scoreDatabase[1][0] <= 25) {scoreDatabase[1][1] = 11; scoreDatabase[1][2] = 63;} 
			if(scoreDatabase[1][0] >= 26 && scoreDatabase[1][0] <= 27) {scoreDatabase[1][1] = 12; scoreDatabase[1][2] = 75;} 
			if(scoreDatabase[1][0] >= 28 && scoreDatabase[1][0] <= 28) {scoreDatabase[1][1] = 13; scoreDatabase[1][2] = 84;} 
			if(scoreDatabase[1][0] >= 29 && scoreDatabase[1][0] <= 29) {scoreDatabase[1][1] = 14; scoreDatabase[1][2] = 91;} 
			if(scoreDatabase[1][0] >= 30 && scoreDatabase[1][0] <= 30) {scoreDatabase[1][1] = 15; scoreDatabase[1][2] = 95;} 
			if(scoreDatabase[2][0] >= 0 && scoreDatabase[2][0] <= 5) {scoreDatabase[2][1] = 1; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 6 && scoreDatabase[2][0] <= 7) {scoreDatabase[2][1] = 2; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 8 && scoreDatabase[2][0] <= 10) {scoreDatabase[2][1] = 3; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 11 && scoreDatabase[2][0] <= 13) {scoreDatabase[2][1] = 4; scoreDatabase[2][2] = 2;} 
			if(scoreDatabase[2][0] >= 14 && scoreDatabase[2][0] <= 16) {scoreDatabase[2][1] = 5; scoreDatabase[2][2] = 5;} 
			if(scoreDatabase[2][0] >= 17 && scoreDatabase[2][0] <= 19) {scoreDatabase[2][1] = 6; scoreDatabase[2][2] = 9;} 
			if(scoreDatabase[2][0] >= 20 && scoreDatabase[2][0] <= 21) {scoreDatabase[2][1] = 7; scoreDatabase[2][2] = 16;} 
			if(scoreDatabase[2][0] >= 22 && scoreDatabase[2][0] <= 23) {scoreDatabase[2][1] = 8; scoreDatabase[2][2] = 25;} 
			if(scoreDatabase[2][0] >= 24 && scoreDatabase[2][0] <= 24) {scoreDatabase[2][1] = 9; scoreDatabase[2][2] = 37;} 
			if(scoreDatabase[2][0] >= 25 && scoreDatabase[2][0] <= 26) {scoreDatabase[2][1] = 10; scoreDatabase[2][2] = 50;} 
			if(scoreDatabase[2][0] >= 27 && scoreDatabase[2][0] <= 27) {scoreDatabase[2][1] = 11; scoreDatabase[2][2] = 63;} 
			if(scoreDatabase[2][0] >= 28 && scoreDatabase[2][0] <= 28) {scoreDatabase[2][1] = 12; scoreDatabase[2][2] = 75;} 
			if(scoreDatabase[2][0] >= 29 && scoreDatabase[2][0] <= 29) {scoreDatabase[2][1] = 13; scoreDatabase[2][2] = 84;} 
			if(scoreDatabase[2][0] >= 30 && scoreDatabase[2][0] <= 30) {scoreDatabase[2][1] = 14; scoreDatabase[2][2] = 91;} 
			if(scoreDatabase[2][0] >= 31 && scoreDatabase[2][0] <= 31) {scoreDatabase[2][1] = 15; scoreDatabase[2][2] = 95;} 
			if(scoreDatabase[2][0] >= 32 && scoreDatabase[2][0] <= 33) {scoreDatabase[2][1] = 16; scoreDatabase[2][2] = 98;} 
			if(scoreDatabase[3][0] >= 0 && scoreDatabase[3][0] <= 1) {scoreDatabase[3][1] = 1; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 2 && scoreDatabase[3][0] <= 4) {scoreDatabase[3][1] = 2; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 5 && scoreDatabase[3][0] <= 6) {scoreDatabase[3][1] = 3; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 7 && scoreDatabase[3][0] <= 8) {scoreDatabase[3][1] = 4; scoreDatabase[3][2] = 2;} 
			if(scoreDatabase[3][0] >= 9 && scoreDatabase[3][0] <= 10) {scoreDatabase[3][1] = 5; scoreDatabase[3][2] = 5;} 
			if(scoreDatabase[3][0] >= 11 && scoreDatabase[3][0] <= 12) {scoreDatabase[3][1] = 6; scoreDatabase[3][2] = 9;} 
			if(scoreDatabase[3][0] >= 13 && scoreDatabase[3][0] <= 14) {scoreDatabase[3][1] = 7; scoreDatabase[3][2] = 16;} 
			if(scoreDatabase[3][0] >= 15 && scoreDatabase[3][0] <= 16) {scoreDatabase[3][1] = 8; scoreDatabase[3][2] = 25;} 
			if(scoreDatabase[3][0] >= 17 && scoreDatabase[3][0] <= 18) {scoreDatabase[3][1] = 9; scoreDatabase[3][2] = 37;} 
			if(scoreDatabase[3][0] >= 19 && scoreDatabase[3][0] <= 20) {scoreDatabase[3][1] = 10; scoreDatabase[3][2] = 50;} 
			if(scoreDatabase[3][0] >= 21 && scoreDatabase[3][0] <= 21) {scoreDatabase[3][1] = 11; scoreDatabase[3][2] = 63;} 
			if(scoreDatabase[3][0] >= 22 && scoreDatabase[3][0] <= 23) {scoreDatabase[3][1] = 12; scoreDatabase[3][2] = 75;} 
			if(scoreDatabase[3][0] >= 24 && scoreDatabase[3][0] <= 24) {scoreDatabase[3][1] = 13; scoreDatabase[3][2] = 84;} 
			if(scoreDatabase[3][0] >= 25 && scoreDatabase[3][0] <= 26) {scoreDatabase[3][1] = 14; scoreDatabase[3][2] = 91;} 
			if(scoreDatabase[3][0] >= 27 && scoreDatabase[3][0] <= 27) {scoreDatabase[3][1] = 15; scoreDatabase[3][2] = 95;} 
			if(scoreDatabase[4][0] >= 0 && scoreDatabase[4][0] <= 1) {scoreDatabase[4][1] = 1; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 2 && scoreDatabase[4][0] <= 3) {scoreDatabase[4][1] = 2; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 4 && scoreDatabase[4][0] <= 5) {scoreDatabase[4][1] = 3; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 6 && scoreDatabase[4][0] <= 7) {scoreDatabase[4][1] = 4; scoreDatabase[4][2] = 2;} 
			if(scoreDatabase[4][0] >= 8 && scoreDatabase[4][0] <= 9) {scoreDatabase[4][1] = 5; scoreDatabase[4][2] = 5;} 
			if(scoreDatabase[4][0] >= 10 && scoreDatabase[4][0] <= 11) {scoreDatabase[4][1] = 6; scoreDatabase[4][2] = 9;} 
			if(scoreDatabase[4][0] >= 12 && scoreDatabase[4][0] <= 12) {scoreDatabase[4][1] = 7; scoreDatabase[4][2] = 16;} 
			if(scoreDatabase[4][0] >= 13 && scoreDatabase[4][0] <= 13) {scoreDatabase[4][1] = 8; scoreDatabase[4][2] = 25;} 
			if(scoreDatabase[4][0] >= 14 && scoreDatabase[4][0] <= 14) {scoreDatabase[4][1] = 9; scoreDatabase[4][2] = 37;} 
			if(scoreDatabase[4][0] >= 15 && scoreDatabase[4][0] <= 16) {scoreDatabase[4][1] = 10; scoreDatabase[4][2] = 50;} 
			if(scoreDatabase[4][0] >= 17 && scoreDatabase[4][0] <= 17) {scoreDatabase[4][1] = 11; scoreDatabase[4][2] = 63;} 
			if(scoreDatabase[4][0] >= 18 && scoreDatabase[4][0] <= 18) {scoreDatabase[4][1] = 12; scoreDatabase[4][2] = 75;} 
			if(scoreDatabase[4][0] >= 19 && scoreDatabase[4][0] <= 19) {scoreDatabase[4][1] = 13; scoreDatabase[4][2] = 84;} 
			if(scoreDatabase[4][0] >= 20 && scoreDatabase[4][0] <= 20) {scoreDatabase[4][1] = 14; scoreDatabase[4][2] = 91;} 
			if(scoreDatabase[4][0] >= 21 && scoreDatabase[4][0] <= 21) {scoreDatabase[4][1] = 15; scoreDatabase[4][2] = 95;} 
			if(scoreDatabase[5][0] >= 0 && scoreDatabase[5][0] <= 0) {scoreDatabase[5][1] = 1; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 1 && scoreDatabase[5][0] <= 1) {scoreDatabase[5][1] = 2; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 2 && scoreDatabase[5][0] <= 2) {scoreDatabase[5][1] = 3; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 3 && scoreDatabase[5][0] <= 3) {scoreDatabase[5][1] = 4; scoreDatabase[5][2] = 2;} 
			if(scoreDatabase[5][0] >= 4 && scoreDatabase[5][0] <= 4) {scoreDatabase[5][1] = 5; scoreDatabase[5][2] = 5;} 
			if(scoreDatabase[5][0] >= 5 && scoreDatabase[5][0] <= 5) {scoreDatabase[5][1] = 6; scoreDatabase[5][2] = 9;} 
			if(scoreDatabase[5][0] >= 6 && scoreDatabase[5][0] <= 6) {scoreDatabase[5][1] = 7; scoreDatabase[5][2] = 16;} 
			if(scoreDatabase[5][0] >= 7 && scoreDatabase[5][0] <= 7) {scoreDatabase[5][1] = 8; scoreDatabase[5][2] = 25;} 
			if(scoreDatabase[5][0] >= 8 && scoreDatabase[5][0] <= 9) {scoreDatabase[5][1] = 9; scoreDatabase[5][2] = 37;} 
			if(scoreDatabase[5][0] >= 10 && scoreDatabase[5][0] <= 10) {scoreDatabase[5][1] = 10; scoreDatabase[5][2] = 50;} 
			if(scoreDatabase[5][0] >= 11 && scoreDatabase[5][0] <= 11) {scoreDatabase[5][1] = 11; scoreDatabase[5][2] = 63;} 
			if(scoreDatabase[5][0] >= 12 && scoreDatabase[5][0] <= 12) {scoreDatabase[5][1] = 12; scoreDatabase[5][2] = 75;} 
			if(scoreDatabase[5][0] >= 13 && scoreDatabase[5][0] <= 13) {scoreDatabase[5][1] = 13; scoreDatabase[5][2] = 84;} 
			if(scoreDatabase[5][0] >= 14 && scoreDatabase[5][0] <= 14) {scoreDatabase[5][1] = 14; scoreDatabase[5][2] = 91;} 
			if(scoreDatabase[5][0] >= 15 && scoreDatabase[5][0] <= 15) {scoreDatabase[5][1] = 15; scoreDatabase[5][2] = 95;} 

		}
		if(this.responseType == 2){ //teacher
			if(scoreDatabase[0][0] >= 0 && scoreDatabase[0][0] <= 1) {scoreDatabase[0][1] = 1; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 2 && scoreDatabase[0][0] <= 2) {scoreDatabase[0][1] = 2; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 3 && scoreDatabase[0][0] <= 3) {scoreDatabase[0][1] = 3; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 4 && scoreDatabase[0][0] <= 6) {scoreDatabase[0][1] = 4; scoreDatabase[0][2] = 2;} 
			if(scoreDatabase[0][0] >= 7 && scoreDatabase[0][0] <= 11) {scoreDatabase[0][1] = 5; scoreDatabase[0][2] = 5;} 
			if(scoreDatabase[0][0] >= 12 && scoreDatabase[0][0] <= 15) {scoreDatabase[0][1] = 6; scoreDatabase[0][2] = 9;} 
			if(scoreDatabase[0][0] >= 16 && scoreDatabase[0][0] <= 19) {scoreDatabase[0][1] = 7; scoreDatabase[0][2] = 16;} 
			if(scoreDatabase[0][0] >= 20 && scoreDatabase[0][0] <= 23) {scoreDatabase[0][1] = 8; scoreDatabase[0][2] = 25;} 
			if(scoreDatabase[0][0] >= 24 && scoreDatabase[0][0] <= 26) {scoreDatabase[0][1] = 9; scoreDatabase[0][2] = 37;} 
			if(scoreDatabase[0][0] >= 27 && scoreDatabase[0][0] <= 29) {scoreDatabase[0][1] = 10; scoreDatabase[0][2] = 50;} 
			if(scoreDatabase[0][0] >= 30 && scoreDatabase[0][0] <= 30) {scoreDatabase[0][1] = 11; scoreDatabase[0][2] = 63;} 
			if(scoreDatabase[0][0] >= 31 && scoreDatabase[0][0] <= 33) {scoreDatabase[0][1] = 12; scoreDatabase[0][2] = 75;} 
			if(scoreDatabase[0][0] >= 34 && scoreDatabase[0][0] <= 38) {scoreDatabase[0][1] = 13; scoreDatabase[0][2] = 84;} 
			if(scoreDatabase[0][0] >= 39 && scoreDatabase[0][0] <= 43) {scoreDatabase[0][1] = 14; scoreDatabase[0][2] = 91;} 
			if(scoreDatabase[0][0] >= 44 && scoreDatabase[0][0] <= 44) {scoreDatabase[0][1] = 15; scoreDatabase[0][2] = 95;} 
			if(scoreDatabase[0][0] >= 45 && scoreDatabase[0][0] <= 45) {scoreDatabase[0][1] = 16; scoreDatabase[0][2] = 98;}//end IS 
			if(scoreDatabase[1][0] >= 0 && scoreDatabase[1][0] <= 0) {scoreDatabase[1][1] = 1; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 1 && scoreDatabase[1][0] <= 2) {scoreDatabase[1][1] = 2; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 3 && scoreDatabase[1][0] <= 4) {scoreDatabase[1][1] = 3; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 5 && scoreDatabase[1][0] <= 6) {scoreDatabase[1][1] = 4; scoreDatabase[1][2] = 2;} 
			if(scoreDatabase[1][0] >= 7 && scoreDatabase[1][0] <= 8) {scoreDatabase[1][1] = 5; scoreDatabase[1][2] = 5;} 
			if(scoreDatabase[1][0] >= 9 && scoreDatabase[1][0] <= 11) {scoreDatabase[1][1] = 6; scoreDatabase[1][2] = 9;} 
			if(scoreDatabase[1][0] >= 12 && scoreDatabase[1][0] <= 14) {scoreDatabase[1][1] = 7; scoreDatabase[1][2] = 16;} 
			if(scoreDatabase[1][0] >= 15 && scoreDatabase[1][0] <= 17) {scoreDatabase[1][1] = 8; scoreDatabase[1][2] = 25;} 
			if(scoreDatabase[1][0] >= 18 && scoreDatabase[1][0] <= 18) {scoreDatabase[1][1] = 9; scoreDatabase[1][2] = 37;} 
			if(scoreDatabase[1][0] >= 19 && scoreDatabase[1][0] <= 20) {scoreDatabase[1][1] = 10; scoreDatabase[1][2] = 50;} 
			if(scoreDatabase[1][0] >= 21 && scoreDatabase[1][0] <= 21) {scoreDatabase[1][1] = 11; scoreDatabase[1][2] = 63;} 
			if(scoreDatabase[1][0] >= 22 && scoreDatabase[1][0] <= 24) {scoreDatabase[1][1] = 12; scoreDatabase[1][2] = 75;} 
			if(scoreDatabase[1][0] >= 25 && scoreDatabase[1][0] <= 26) {scoreDatabase[1][1] = 13; scoreDatabase[1][2] = 84;} 
			if(scoreDatabase[1][0] >= 27 && scoreDatabase[1][0] <= 28) {scoreDatabase[1][1] = 14; scoreDatabase[1][2] = 91;} 
			if(scoreDatabase[1][0] >= 29 && scoreDatabase[1][0] <= 29) {scoreDatabase[1][1] = 15; scoreDatabase[1][2] = 95;} 
			if(scoreDatabase[1][0] >= 30 && scoreDatabase[1][0] <= 30) {scoreDatabase[1][1] = 16; scoreDatabase[1][2] = 98;} 
			if(scoreDatabase[2][0] >= 0 && scoreDatabase[2][0] <= 3) {scoreDatabase[2][1] = 1; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 4 && scoreDatabase[2][0] <= 4) {scoreDatabase[2][1] = 2; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 5 && scoreDatabase[2][0] <= 7) {scoreDatabase[2][1] = 3; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 8 && scoreDatabase[2][0] <= 9) {scoreDatabase[2][1] = 4; scoreDatabase[2][2] = 2;} 
			if(scoreDatabase[2][0] >= 10 && scoreDatabase[2][0] <= 11) {scoreDatabase[2][1] = 5; scoreDatabase[2][2] = 5;} 
			if(scoreDatabase[2][0] >= 12 && scoreDatabase[2][0] <= 14) {scoreDatabase[2][1] = 6; scoreDatabase[2][2] = 9;} 
			if(scoreDatabase[2][0] >= 15 && scoreDatabase[2][0] <= 16) {scoreDatabase[2][1] = 7; scoreDatabase[2][2] = 16;} 
			if(scoreDatabase[2][0] >= 17 && scoreDatabase[2][0] <= 18) {scoreDatabase[2][1] = 8; scoreDatabase[2][2] = 25;} 
			if(scoreDatabase[2][0] >= 19 && scoreDatabase[2][0] <= 20) {scoreDatabase[2][1] = 9; scoreDatabase[2][2] = 37;} 
			if(scoreDatabase[2][0] >= 21 && scoreDatabase[2][0] <= 22) {scoreDatabase[2][1] = 10; scoreDatabase[2][2] = 50;} 
			if(scoreDatabase[2][0] >= 23 && scoreDatabase[2][0] <= 24) {scoreDatabase[2][1] = 11; scoreDatabase[2][2] = 63;} 
			if(scoreDatabase[2][0] >= 25 && scoreDatabase[2][0] <= 26) {scoreDatabase[2][1] = 12; scoreDatabase[2][2] = 75;} 
			if(scoreDatabase[2][0] >= 27 && scoreDatabase[2][0] <= 28) {scoreDatabase[2][1] = 13; scoreDatabase[2][2] = 84;} 
			if(scoreDatabase[2][0] >= 29 && scoreDatabase[2][0] <= 30) {scoreDatabase[2][1] = 14; scoreDatabase[2][2] = 91;} 
			if(scoreDatabase[2][0] >= 31 && scoreDatabase[2][0] <= 31) {scoreDatabase[2][1] = 15; scoreDatabase[2][2] = 95;} 
			if(scoreDatabase[2][0] >= 32 && scoreDatabase[2][0] <= 32) {scoreDatabase[2][1] = 16; scoreDatabase[2][2] = 98;} 
			if(scoreDatabase[2][0] >= 33 && scoreDatabase[2][0] <= 33) {scoreDatabase[2][1] = 17; scoreDatabase[2][2] = 99;} 
			if(scoreDatabase[3][0] >= 0 && scoreDatabase[3][0] <= 0) {scoreDatabase[3][1] = 1; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 1 && scoreDatabase[3][0] <= 1) {scoreDatabase[3][1] = 2; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 2 && scoreDatabase[3][0] <= 2) {scoreDatabase[3][1] = 3; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 3 && scoreDatabase[3][0] <= 4) {scoreDatabase[3][1] = 4; scoreDatabase[3][2] = 2;} 
			if(scoreDatabase[3][0] >= 5 && scoreDatabase[3][0] <= 6) {scoreDatabase[3][1] = 5; scoreDatabase[3][2] = 5;} 
			if(scoreDatabase[3][0] >= 7 && scoreDatabase[3][0] <= 8) {scoreDatabase[3][1] = 6; scoreDatabase[3][2] = 9;} 
			if(scoreDatabase[3][0] >= 9 && scoreDatabase[3][0] <= 11) {scoreDatabase[3][1] = 7; scoreDatabase[3][2] = 16;} 
			if(scoreDatabase[3][0] >= 12 && scoreDatabase[3][0] <= 13) {scoreDatabase[3][1] = 8; scoreDatabase[3][2] = 25;} 
			if(scoreDatabase[3][0] >= 14 && scoreDatabase[3][0] <= 15) {scoreDatabase[3][1] = 9; scoreDatabase[3][2] = 37;} 
			if(scoreDatabase[3][0] >= 16 && scoreDatabase[3][0] <= 18) {scoreDatabase[3][1] = 10; scoreDatabase[3][2] = 50;} 
			if(scoreDatabase[3][0] >= 19 && scoreDatabase[3][0] <= 19) {scoreDatabase[3][1] = 11; scoreDatabase[3][2] = 63;} //start error
			if(scoreDatabase[3][0] >= 20 && scoreDatabase[3][0] <= 22) {scoreDatabase[3][1] = 12; scoreDatabase[3][2] = 75;} 
			if(scoreDatabase[3][0] >= 23 && scoreDatabase[3][0] <= 25) {scoreDatabase[3][1] = 13; scoreDatabase[3][2] = 84;} 
			if(scoreDatabase[3][0] >= 26 && scoreDatabase[3][0] <= 26) {scoreDatabase[3][1] = 14; scoreDatabase[3][2] = 91;}
			if(scoreDatabase[3][0] >= 27 && scoreDatabase[3][0] <= 27) {scoreDatabase[3][1] = 14; scoreDatabase[3][2] = 91;}//end error
			if(scoreDatabase[4][0] >= 0 && scoreDatabase[4][0] <= 0) {scoreDatabase[4][1] = 1; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 1 && scoreDatabase[4][0] <= 1) {scoreDatabase[4][1] = 2; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 2 && scoreDatabase[4][0] <= 2) {scoreDatabase[4][1] = 3; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 3 && scoreDatabase[4][0] <= 4) {scoreDatabase[4][1] = 4; scoreDatabase[4][2] = 2;} 
			if(scoreDatabase[4][0] >= 5 && scoreDatabase[4][0] <= 5) {scoreDatabase[4][1] = 5; scoreDatabase[4][2] = 5;} 
			if(scoreDatabase[4][0] >= 6 && scoreDatabase[4][0] <= 7) {scoreDatabase[4][1] = 6; scoreDatabase[4][2] = 9;} 
			if(scoreDatabase[4][0] >= 8 && scoreDatabase[4][0] <= 8) {scoreDatabase[4][1] = 7; scoreDatabase[4][2] = 16;} 
			if(scoreDatabase[4][0] >= 9 && scoreDatabase[4][0] <= 10) {scoreDatabase[4][1] = 8; scoreDatabase[4][2] = 25;} 
			if(scoreDatabase[4][0] >= 11 && scoreDatabase[4][0] <= 12) {scoreDatabase[4][1] = 9; scoreDatabase[4][2] = 37;} 
			if(scoreDatabase[4][0] >= 13 && scoreDatabase[4][0] <= 13) {scoreDatabase[4][1] = 10; scoreDatabase[4][2] = 50;} 
			if(scoreDatabase[4][0] >= 14 && scoreDatabase[4][0] <= 14) {scoreDatabase[4][1] = 11; scoreDatabase[4][2] = 63;} 
			if(scoreDatabase[4][0] >= 15 && scoreDatabase[4][0] <= 15) {scoreDatabase[4][1] = 12; scoreDatabase[4][2] = 75;} 
			if(scoreDatabase[4][0] >= 16 && scoreDatabase[4][0] <= 16) {scoreDatabase[4][1] = 13; scoreDatabase[4][2] = 84;} 
			if(scoreDatabase[4][0] >= 17 && scoreDatabase[4][0] <= 18) {scoreDatabase[4][1] = 14; scoreDatabase[4][2] = 91;} 
			if(scoreDatabase[4][0] >= 19 && scoreDatabase[4][0] <= 19) {scoreDatabase[4][1] = 15; scoreDatabase[4][2] = 95;} 
			if(scoreDatabase[4][0] >= 20 && scoreDatabase[4][0] <= 20) {scoreDatabase[4][1] = 16; scoreDatabase[4][2] = 98;} 
			if(scoreDatabase[4][0] >= 21 && scoreDatabase[4][0] <= 21) {scoreDatabase[4][1] = 17; scoreDatabase[4][2] = 99;} 


		}
	}
	if(this.gender == true){ //female
		if(this.responseType == 0){ //student
			if(scoreDatabase[0][0] >= 0 && scoreDatabase[0][0] <= 9) {scoreDatabase[0][1] = 1; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 10 && scoreDatabase[0][0] <= 12) {scoreDatabase[0][1] = 2; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 13 && scoreDatabase[0][0] <= 16) {scoreDatabase[0][1] = 3; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 17 && scoreDatabase[0][0] <= 20) {scoreDatabase[0][1] = 4; scoreDatabase[0][2] = 2;} 
			if(scoreDatabase[0][0] >= 21 && scoreDatabase[0][0] <= 23) {scoreDatabase[0][1] = 5; scoreDatabase[0][2] = 5;} 
			if(scoreDatabase[0][0] >= 24 && scoreDatabase[0][0] <= 26) {scoreDatabase[0][1] = 6; scoreDatabase[0][2] = 9;} 
			if(scoreDatabase[0][0] >= 27 && scoreDatabase[0][0] <= 29) {scoreDatabase[0][1] = 7; scoreDatabase[0][2] = 16;} 
			if(scoreDatabase[0][0] >= 30 && scoreDatabase[0][0] <= 31) {scoreDatabase[0][1] = 8; scoreDatabase[0][2] = 25;} 
			if(scoreDatabase[0][0] >= 32 && scoreDatabase[0][0] <= 34) {scoreDatabase[0][1] = 9; scoreDatabase[0][2] = 37;} 
			if(scoreDatabase[0][0] >= 35 && scoreDatabase[0][0] <= 36) {scoreDatabase[0][1] = 10; scoreDatabase[0][2] = 50;} 
			if(scoreDatabase[0][0] >= 37 && scoreDatabase[0][0] <= 38) {scoreDatabase[0][1] = 11; scoreDatabase[0][2] = 63;} 
			if(scoreDatabase[0][0] >= 39 && scoreDatabase[0][0] <= 40) {scoreDatabase[0][1] = 12; scoreDatabase[0][2] = 75;} 
			if(scoreDatabase[0][0] >= 41 && scoreDatabase[0][0] <= 42) {scoreDatabase[0][1] = 13; scoreDatabase[0][2] = 84;} 
			if(scoreDatabase[0][0] >= 43 && scoreDatabase[0][0] <= 43) {scoreDatabase[0][1] = 14; scoreDatabase[0][2] = 91;} 
			if(scoreDatabase[0][0] >= 44 && scoreDatabase[0][0] <= 45) {scoreDatabase[0][1] = 15; scoreDatabase[0][2] = 95;} 
			if(scoreDatabase[1][0] >= 0 && scoreDatabase[1][0] <= 2) {scoreDatabase[1][1] = 1; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 3 && scoreDatabase[1][0] <= 4) {scoreDatabase[1][1] = 2; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 5 && scoreDatabase[1][0] <= 7) {scoreDatabase[1][1] = 3; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 8 && scoreDatabase[1][0] <= 10) {scoreDatabase[1][1] = 4; scoreDatabase[1][2] = 2;} 
			if(scoreDatabase[1][0] >= 11 && scoreDatabase[1][0] <= 13) {scoreDatabase[1][1] = 5; scoreDatabase[1][2] = 5;} 
			if(scoreDatabase[1][0] >= 14 && scoreDatabase[1][0] <= 15) {scoreDatabase[1][1] = 6; scoreDatabase[1][2] = 9;} 
			if(scoreDatabase[1][0] >= 16 && scoreDatabase[1][0] <= 17) {scoreDatabase[1][1] = 7; scoreDatabase[1][2] = 16;} 
			if(scoreDatabase[1][0] >= 18 && scoreDatabase[1][0] <= 19) {scoreDatabase[1][1] = 8; scoreDatabase[1][2] = 25;} 
			if(scoreDatabase[1][0] >= 20 && scoreDatabase[1][0] <= 21) {scoreDatabase[1][1] = 9; scoreDatabase[1][2] = 37;} 
			if(scoreDatabase[1][0] >= 22 && scoreDatabase[1][0] <= 23) {scoreDatabase[1][1] = 10; scoreDatabase[1][2] = 50;} 
			if(scoreDatabase[1][0] >= 24 && scoreDatabase[1][0] <= 25) {scoreDatabase[1][1] = 11; scoreDatabase[1][2] = 63;} 
			if(scoreDatabase[1][0] >= 26 && scoreDatabase[1][0] <= 26) {scoreDatabase[1][1] = 12; scoreDatabase[1][2] = 75;} 
			if(scoreDatabase[1][0] >= 27 && scoreDatabase[1][0] <= 27) {scoreDatabase[1][1] = 13; scoreDatabase[1][2] = 84;} 
			if(scoreDatabase[1][0] >= 28 && scoreDatabase[1][0] <= 28) {scoreDatabase[1][1] = 14; scoreDatabase[1][2] = 91;} 
			if(scoreDatabase[1][0] >= 29 && scoreDatabase[1][0] <= 29) {scoreDatabase[1][1] = 15; scoreDatabase[1][2] = 95;} 
			if(scoreDatabase[1][0] >= 30 && scoreDatabase[1][0] <= 30) {scoreDatabase[1][1] = 16; scoreDatabase[1][2] = 98;} 
			if(scoreDatabase[2][0] >= 0 && scoreDatabase[2][0] <= 10) {scoreDatabase[2][1] = 1; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 11 && scoreDatabase[2][0] <= 12) {scoreDatabase[2][1] = 2; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 13 && scoreDatabase[2][0] <= 15) {scoreDatabase[2][1] = 3; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 16 && scoreDatabase[2][0] <= 18) {scoreDatabase[2][1] = 4; scoreDatabase[2][2] = 2;} 
			if(scoreDatabase[2][0] >= 19 && scoreDatabase[2][0] <= 21) {scoreDatabase[2][1] = 5; scoreDatabase[2][2] = 5;} 
			if(scoreDatabase[2][0] >= 22 && scoreDatabase[2][0] <= 23) {scoreDatabase[2][1] = 6; scoreDatabase[2][2] = 9;} 
			if(scoreDatabase[2][0] >= 24 && scoreDatabase[2][0] <= 25) {scoreDatabase[2][1] = 7; scoreDatabase[2][2] = 16;} 
			if(scoreDatabase[2][0] >= 26 && scoreDatabase[2][0] <= 26) {scoreDatabase[2][1] = 8; scoreDatabase[2][2] = 25;} 
			if(scoreDatabase[2][0] >= 27 && scoreDatabase[2][0] <= 28) {scoreDatabase[2][1] = 9; scoreDatabase[2][2] = 37;} 
			if(scoreDatabase[2][0] >= 29 && scoreDatabase[2][0] <= 29) {scoreDatabase[2][1] = 10; scoreDatabase[2][2] = 50;} 
			if(scoreDatabase[2][0] >= 30 && scoreDatabase[2][0] <= 30) {scoreDatabase[2][1] = 11; scoreDatabase[2][2] = 63;} 
			if(scoreDatabase[2][0] >= 31 && scoreDatabase[2][0] <= 31) {scoreDatabase[2][1] = 12; scoreDatabase[2][2] = 75;} 
			if(scoreDatabase[2][0] >= 32 && scoreDatabase[2][0] <= 32) {scoreDatabase[2][1] = 13; scoreDatabase[2][2] = 84;} 
			if(scoreDatabase[2][0] >= 33 && scoreDatabase[2][0] <= 33) {scoreDatabase[2][1] = 14; scoreDatabase[2][2] = 91;} 
			if(scoreDatabase[3][0] >= 0 && scoreDatabase[3][0] <= 3) {scoreDatabase[3][1] = 1; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 4 && scoreDatabase[3][0] <= 5) {scoreDatabase[3][1] = 2; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 6 && scoreDatabase[3][0] <= 8) {scoreDatabase[3][1] = 3; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 9 && scoreDatabase[3][0] <= 11) {scoreDatabase[3][1] = 4; scoreDatabase[3][2] = 2;} 
			if(scoreDatabase[3][0] >= 12 && scoreDatabase[3][0] <= 13) {scoreDatabase[3][1] = 5; scoreDatabase[3][2] = 5;} 
			if(scoreDatabase[3][0] >= 14 && scoreDatabase[3][0] <= 15) {scoreDatabase[3][1] = 6; scoreDatabase[3][2] = 9;} 
			if(scoreDatabase[3][0] >= 16 && scoreDatabase[3][0] <= 17) {scoreDatabase[3][1] = 7; scoreDatabase[3][2] = 16;} 
			if(scoreDatabase[3][0] >= 18 && scoreDatabase[3][0] <= 19) {scoreDatabase[3][1] = 8; scoreDatabase[3][2] = 25;} 
			if(scoreDatabase[3][0] >= 20 && scoreDatabase[3][0] <= 21) {scoreDatabase[3][1] = 9; scoreDatabase[3][2] = 37;} 
			if(scoreDatabase[3][0] >= 22 && scoreDatabase[3][0] <= 22) {scoreDatabase[3][1] = 10; scoreDatabase[3][2] = 50;} 
			if(scoreDatabase[3][0] >= 23 && scoreDatabase[3][0] <= 23) {scoreDatabase[3][1] = 11; scoreDatabase[3][2] = 63;} 
			if(scoreDatabase[3][0] >= 24 && scoreDatabase[3][0] <= 24) {scoreDatabase[3][1] = 12; scoreDatabase[3][2] = 75;} 
			if(scoreDatabase[3][0] >= 25 && scoreDatabase[3][0] <= 25) {scoreDatabase[3][1] = 13; scoreDatabase[3][2] = 84;} 
			if(scoreDatabase[3][0] >= 26 && scoreDatabase[3][0] <= 26) {scoreDatabase[3][1] = 14; scoreDatabase[3][2] = 91;} 
			if(scoreDatabase[3][0] >= 27 && scoreDatabase[3][0] <= 27) {scoreDatabase[3][1] = 15; scoreDatabase[3][2] = 95;} 
			if(scoreDatabase[4][0] >= 0 && scoreDatabase[4][0] <= 2) {scoreDatabase[4][1] = 1; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 3 && scoreDatabase[4][0] <= 3) {scoreDatabase[4][1] = 2; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 4 && scoreDatabase[4][0] <= 5) {scoreDatabase[4][1] = 3; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 6 && scoreDatabase[4][0] <= 7) {scoreDatabase[4][1] = 4; scoreDatabase[4][2] = 2;} 
			if(scoreDatabase[4][0] >= 8 && scoreDatabase[4][0] <= 9) {scoreDatabase[4][1] = 5; scoreDatabase[4][2] = 5;} 
			if(scoreDatabase[4][0] >= 10 && scoreDatabase[4][0] <= 11) {scoreDatabase[4][1] = 6; scoreDatabase[4][2] = 9;} 
			if(scoreDatabase[4][0] >= 12 && scoreDatabase[4][0] <= 12) {scoreDatabase[4][1] = 7; scoreDatabase[4][2] = 16;} 
			if(scoreDatabase[4][0] >= 13 && scoreDatabase[4][0] <= 14) {scoreDatabase[4][1] = 8; scoreDatabase[4][2] = 25;} 
			if(scoreDatabase[4][0] >= 15 && scoreDatabase[4][0] <= 15) {scoreDatabase[4][1] = 9; scoreDatabase[4][2] = 37;} 
			if(scoreDatabase[4][0] >= 16 && scoreDatabase[4][0] <= 16) {scoreDatabase[4][1] = 10; scoreDatabase[4][2] = 50;} 
			if(scoreDatabase[4][0] >= 17 && scoreDatabase[4][0] <= 17) {scoreDatabase[4][1] = 11; scoreDatabase[4][2] = 63;} 
			if(scoreDatabase[4][0] >= 18 && scoreDatabase[4][0] <= 18) {scoreDatabase[4][1] = 12; scoreDatabase[4][2] = 75;} 
			if(scoreDatabase[4][0] >= 19 && scoreDatabase[4][0] <= 19) {scoreDatabase[4][1] = 13; scoreDatabase[4][2] = 84;} 
			if(scoreDatabase[4][0] >= 20 && scoreDatabase[4][0] <= 20) {scoreDatabase[4][1] = 14; scoreDatabase[4][2] = 91;} 
			if(scoreDatabase[4][0] >= 21 && scoreDatabase[4][0] <= 21) {scoreDatabase[4][1] = 15; scoreDatabase[4][2] = 95;} 
			if(scoreDatabase[5][0] >= 0 && scoreDatabase[5][0] <= 1) {scoreDatabase[5][1] = 1; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 2 && scoreDatabase[5][0] <= 2) {scoreDatabase[5][1] = 2; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 3 && scoreDatabase[5][0] <= 4) {scoreDatabase[5][1] = 3; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 5 && scoreDatabase[5][0] <= 6) {scoreDatabase[5][1] = 4; scoreDatabase[5][2] = 2;} 
			if(scoreDatabase[5][0] >= 7 && scoreDatabase[5][0] <= 8) {scoreDatabase[5][1] = 5; scoreDatabase[5][2] = 5;} 
			if(scoreDatabase[5][0] >= 9 && scoreDatabase[5][0] <= 9) {scoreDatabase[5][1] = 6; scoreDatabase[5][2] = 9;} 
			if(scoreDatabase[5][0] >= 10 && scoreDatabase[5][0] <= 10) {scoreDatabase[5][1] = 7; scoreDatabase[5][2] = 16;} 
			if(scoreDatabase[5][0] >= 11 && scoreDatabase[5][0] <= 11) {scoreDatabase[5][1] = 8; scoreDatabase[5][2] = 25;} 
			if(scoreDatabase[5][0] >= 12 && scoreDatabase[5][0] <= 12) {scoreDatabase[5][1] = 9; scoreDatabase[5][2] = 37;} 
			if(scoreDatabase[5][0] >= 13 && scoreDatabase[5][0] <= 13) {scoreDatabase[5][1] = 10; scoreDatabase[5][2] = 50;} 
			if(scoreDatabase[5][0] >= 14 && scoreDatabase[5][0] <= 14) {scoreDatabase[5][1] = 11; scoreDatabase[5][2] = 63;} 
			if(scoreDatabase[5][0] >= 15 && scoreDatabase[5][0] <= 15) {scoreDatabase[5][1] = 12; scoreDatabase[5][2] = 75;} 
		}
		if(this.responseType == 1){ //parent
			if(scoreDatabase[0][0] >= 0 && scoreDatabase[0][0] <= 3) {scoreDatabase[0][1] = 1; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 4 && scoreDatabase[0][0] <= 7) {scoreDatabase[0][1] = 2; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 8 && scoreDatabase[0][0] <= 11) {scoreDatabase[0][1] = 3; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 12 && scoreDatabase[0][0] <= 15) {scoreDatabase[0][1] = 4; scoreDatabase[0][2] = 2;} 
			if(scoreDatabase[0][0] >= 16 && scoreDatabase[0][0] <= 18) {scoreDatabase[0][1] = 5; scoreDatabase[0][2] = 5;} 
			if(scoreDatabase[0][0] >= 19 && scoreDatabase[0][0] <= 22) {scoreDatabase[0][1] = 6; scoreDatabase[0][2] = 9;} 
			if(scoreDatabase[0][0] >= 23 && scoreDatabase[0][0] <= 25) {scoreDatabase[0][1] = 7; scoreDatabase[0][2] = 16;} 
			if(scoreDatabase[0][0] >= 26 && scoreDatabase[0][0] <= 27) {scoreDatabase[0][1] = 8; scoreDatabase[0][2] = 25;} 
			if(scoreDatabase[0][0] >= 28 && scoreDatabase[0][0] <= 30) {scoreDatabase[0][1] = 9; scoreDatabase[0][2] = 37;} 
			if(scoreDatabase[0][0] >= 31 && scoreDatabase[0][0] <= 33) {scoreDatabase[0][1] = 10; scoreDatabase[0][2] = 50;} 
			if(scoreDatabase[0][0] >= 34 && scoreDatabase[0][0] <= 35) {scoreDatabase[0][1] = 11; scoreDatabase[0][2] = 63;} 
			if(scoreDatabase[0][0] >= 36 && scoreDatabase[0][0] <= 37) {scoreDatabase[0][1] = 12; scoreDatabase[0][2] = 75;} 
			if(scoreDatabase[0][0] >= 38 && scoreDatabase[0][0] <= 39) {scoreDatabase[0][1] = 13; scoreDatabase[0][2] = 84;} 
			if(scoreDatabase[0][0] >= 40 && scoreDatabase[0][0] <= 41) {scoreDatabase[0][1] = 14; scoreDatabase[0][2] = 91;} 
			if(scoreDatabase[0][0] >= 42 && scoreDatabase[0][0] <= 43) {scoreDatabase[0][1] = 15; scoreDatabase[0][2] = 95;} 
			if(scoreDatabase[0][0] >= 44 && scoreDatabase[0][0] <= 45) {scoreDatabase[0][1] = 16; scoreDatabase[0][2] = 98;} 
			if(scoreDatabase[1][0] >= 0 && scoreDatabase[1][0] <= 5) {scoreDatabase[1][1] = 1; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 6 && scoreDatabase[1][0] <= 7) {scoreDatabase[1][1] = 2; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 8 && scoreDatabase[1][0] <= 9) {scoreDatabase[1][1] = 3; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 10 && scoreDatabase[1][0] <= 12) {scoreDatabase[1][1] = 4; scoreDatabase[1][2] = 2;} 
			if(scoreDatabase[1][0] >= 13 && scoreDatabase[1][0] <= 15) {scoreDatabase[1][1] = 5; scoreDatabase[1][2] = 5;} 
			if(scoreDatabase[1][0] >= 16 && scoreDatabase[1][0] <= 17) {scoreDatabase[1][1] = 6; scoreDatabase[1][2] = 9;} 
			if(scoreDatabase[1][0] >= 18 && scoreDatabase[1][0] <= 19) {scoreDatabase[1][1] = 7; scoreDatabase[1][2] = 16;} 
			if(scoreDatabase[1][0] >= 20 && scoreDatabase[1][0] <= 21) {scoreDatabase[1][1] = 8; scoreDatabase[1][2] = 25;} 
			if(scoreDatabase[1][0] >= 22 && scoreDatabase[1][0] <= 23) {scoreDatabase[1][1] = 9; scoreDatabase[1][2] = 37;} 
			if(scoreDatabase[1][0] >= 24 && scoreDatabase[1][0] <= 24) {scoreDatabase[1][1] = 10; scoreDatabase[1][2] = 50;} 
			if(scoreDatabase[1][0] >= 25 && scoreDatabase[1][0] <= 26) {scoreDatabase[1][1] = 11; scoreDatabase[1][2] = 63;} 
			if(scoreDatabase[1][0] >= 27 && scoreDatabase[1][0] <= 27) {scoreDatabase[1][1] = 12; scoreDatabase[1][2] = 75;} 
			if(scoreDatabase[1][0] >= 28 && scoreDatabase[1][0] <= 28) {scoreDatabase[1][1] = 13; scoreDatabase[1][2] = 84;} 
			if(scoreDatabase[1][0] >= 29 && scoreDatabase[1][0] <= 29) {scoreDatabase[1][1] = 14; scoreDatabase[1][2] = 91;} 
			if(scoreDatabase[1][0] >= 30 && scoreDatabase[1][0] <= 30) {scoreDatabase[1][1] = 15; scoreDatabase[1][2] = 95;} 
			if(scoreDatabase[2][0] >= 0 && scoreDatabase[2][0] <= 6) {scoreDatabase[2][1] = 1; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 7 && scoreDatabase[2][0] <= 8) {scoreDatabase[2][1] = 2; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 9 && scoreDatabase[2][0] <= 11) {scoreDatabase[2][1] = 3; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 12 && scoreDatabase[2][0] <= 14) {scoreDatabase[2][1] = 4; scoreDatabase[2][2] = 2;} 
			if(scoreDatabase[2][0] >= 15 && scoreDatabase[2][0] <= 17) {scoreDatabase[2][1] = 5; scoreDatabase[2][2] = 5;} 
			if(scoreDatabase[2][0] >= 18 && scoreDatabase[2][0] <= 19) {scoreDatabase[2][1] = 6; scoreDatabase[2][2] = 9;} 
			if(scoreDatabase[2][0] >= 20 && scoreDatabase[2][0] <= 21) {scoreDatabase[2][1] = 7; scoreDatabase[2][2] = 16;} 
			if(scoreDatabase[2][0] >= 22 && scoreDatabase[2][0] <= 23) {scoreDatabase[2][1] = 8; scoreDatabase[2][2] = 25;} 
			if(scoreDatabase[2][0] >= 24 && scoreDatabase[2][0] <= 25) {scoreDatabase[2][1] = 9; scoreDatabase[2][2] = 37;} 
			if(scoreDatabase[2][0] >= 26 && scoreDatabase[2][0] <= 27) {scoreDatabase[2][1] = 10; scoreDatabase[2][2] = 50;} 
			if(scoreDatabase[2][0] >= 28 && scoreDatabase[2][0] <= 28) {scoreDatabase[2][1] = 11; scoreDatabase[2][2] = 63;} 
			if(scoreDatabase[2][0] >= 29 && scoreDatabase[2][0] <= 29) {scoreDatabase[2][1] = 12; scoreDatabase[2][2] = 75;} 
			if(scoreDatabase[2][0] >= 30 && scoreDatabase[2][0] <= 31) {scoreDatabase[2][1] = 13; scoreDatabase[2][2] = 84;} 
			if(scoreDatabase[2][0] >= 32 && scoreDatabase[2][0] <= 32) {scoreDatabase[2][1] = 14; scoreDatabase[2][2] = 91;} 
			if(scoreDatabase[2][0] >= 33 && scoreDatabase[2][0] <= -1) {scoreDatabase[2][1] = 15; scoreDatabase[2][2] = 95;} 
			if(scoreDatabase[3][0] >= 0 && scoreDatabase[3][0] <= 1) {scoreDatabase[3][1] = 1; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 2 && scoreDatabase[3][0] <= 3) {scoreDatabase[3][1] = 2; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 4 && scoreDatabase[3][0] <= 5) {scoreDatabase[3][1] = 3; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 6 && scoreDatabase[3][0] <= 8) {scoreDatabase[3][1] = 4; scoreDatabase[3][2] = 2;} 
			if(scoreDatabase[3][0] >= 9 && scoreDatabase[3][0] <= 12) {scoreDatabase[3][1] = 5; scoreDatabase[3][2] = 5;} 
			if(scoreDatabase[3][0] >= 13 && scoreDatabase[3][0] <= 15) {scoreDatabase[3][1] = 6; scoreDatabase[3][2] = 9;} 
			if(scoreDatabase[3][0] >= 16 && scoreDatabase[3][0] <= 17) {scoreDatabase[3][1] = 7; scoreDatabase[3][2] = 16;} 
			if(scoreDatabase[3][0] >= 18 && scoreDatabase[3][0] <= 19) {scoreDatabase[3][1] = 8; scoreDatabase[3][2] = 25;} 
			if(scoreDatabase[3][0] >= 20 && scoreDatabase[3][0] <= 21) {scoreDatabase[3][1] = 9; scoreDatabase[3][2] = 37;} 
			if(scoreDatabase[3][0] >= 22 && scoreDatabase[3][0] <= 22) {scoreDatabase[3][1] = 10; scoreDatabase[3][2] = 50;} 
			if(scoreDatabase[3][0] >= 23 && scoreDatabase[3][0] <= 23) {scoreDatabase[3][1] = 11; scoreDatabase[3][2] = 63;} 
			if(scoreDatabase[3][0] >= 24 && scoreDatabase[3][0] <= 24) {scoreDatabase[3][1] = 12; scoreDatabase[3][2] = 75;} 
			if(scoreDatabase[3][0] >= 25 && scoreDatabase[3][0] <= 25) {scoreDatabase[3][1] = 13; scoreDatabase[3][2] = 84;} 
			if(scoreDatabase[3][0] >= 26 && scoreDatabase[3][0] <= 26) {scoreDatabase[3][1] = 14; scoreDatabase[3][2] = 91;} 
			if(scoreDatabase[3][0] >= 27 && scoreDatabase[3][0] <= 27) {scoreDatabase[3][1] = 15; scoreDatabase[3][2] = 95;} 
			if(scoreDatabase[4][0] >= 0 && scoreDatabase[4][0] <= 1) {scoreDatabase[4][1] = 1; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 2 && scoreDatabase[4][0] <= 3) {scoreDatabase[4][1] = 2; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 4 && scoreDatabase[4][0] <= 5) {scoreDatabase[4][1] = 3; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 6 && scoreDatabase[4][0] <= 8) {scoreDatabase[4][1] = 4; scoreDatabase[4][2] = 2;} 
			if(scoreDatabase[4][0] >= 9 && scoreDatabase[4][0] <= 10) {scoreDatabase[4][1] = 5; scoreDatabase[4][2] = 5;} 
			if(scoreDatabase[4][0] >= 11 && scoreDatabase[4][0] <= 12) {scoreDatabase[4][1] = 6; scoreDatabase[4][2] = 9;} 
			if(scoreDatabase[4][0] >= 13 && scoreDatabase[4][0] <= 14) {scoreDatabase[4][1] = 7; scoreDatabase[4][2] = 16;} 
			if(scoreDatabase[4][0] >= 15 && scoreDatabase[4][0] <= 15) {scoreDatabase[4][1] = 8; scoreDatabase[4][2] = 25;} 
			if(scoreDatabase[4][0] >= 16 && scoreDatabase[4][0] <= 16) {scoreDatabase[4][1] = 9; scoreDatabase[4][2] = 37;} 
			if(scoreDatabase[4][0] >= 17 && scoreDatabase[4][0] <= 17) {scoreDatabase[4][1] = 10; scoreDatabase[4][2] = 50;} 
			if(scoreDatabase[4][0] >= 18 && scoreDatabase[4][0] <= 18) {scoreDatabase[4][1] = 11; scoreDatabase[4][2] = 63;} 
			if(scoreDatabase[4][0] >= 19 && scoreDatabase[4][0] <= 19) {scoreDatabase[4][1] = 12; scoreDatabase[4][2] = 75;} 
			if(scoreDatabase[4][0] >= 20 && scoreDatabase[4][0] <= 20) {scoreDatabase[4][1] = 13; scoreDatabase[4][2] = 84;} 
			if(scoreDatabase[4][0] >= 21 && scoreDatabase[4][0] <= 21) {scoreDatabase[4][1] = 14; scoreDatabase[4][2] = 91;} 
			if(scoreDatabase[5][0] >= 0 && scoreDatabase[5][0] <= 0) {scoreDatabase[5][1] = 1; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 1 && scoreDatabase[5][0] <= 1) {scoreDatabase[5][1] = 2; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 2 && scoreDatabase[5][0] <= 2) {scoreDatabase[5][1] = 3; scoreDatabase[5][2] = 1;} 
			if(scoreDatabase[5][0] >= 3 && scoreDatabase[5][0] <= 3) {scoreDatabase[5][1] = 4; scoreDatabase[5][2] = 2;} 
			if(scoreDatabase[5][0] >= 4 && scoreDatabase[5][0] <= 4) {scoreDatabase[5][1] = 5; scoreDatabase[5][2] = 5;} 
			if(scoreDatabase[5][0] >= 5 && scoreDatabase[5][0] <= 5) {scoreDatabase[5][1] = 6; scoreDatabase[5][2] = 9;} 
			if(scoreDatabase[5][0] >= 6 && scoreDatabase[5][0] <= 6) {scoreDatabase[5][1] = 7; scoreDatabase[5][2] = 16;} 
			if(scoreDatabase[5][0] >= 7 && scoreDatabase[5][0] <= 8) {scoreDatabase[5][1] = 8; scoreDatabase[5][2] = 25;} 
			if(scoreDatabase[5][0] >= 9 && scoreDatabase[5][0] <= 9) {scoreDatabase[5][1] = 9; scoreDatabase[5][2] = 37;} 
			if(scoreDatabase[5][0] >= 10 && scoreDatabase[5][0] <= 10) {scoreDatabase[5][1] = 10; scoreDatabase[5][2] = 50;} 
			if(scoreDatabase[5][0] >= 11 && scoreDatabase[5][0] <= 11) {scoreDatabase[5][1] = 11; scoreDatabase[5][2] = 63;} 
			if(scoreDatabase[5][0] >= 12 && scoreDatabase[5][0] <= 12) {scoreDatabase[5][1] = 12; scoreDatabase[5][2] = 75;} 
			if(scoreDatabase[5][0] >= 13 && scoreDatabase[5][0] <= 14) {scoreDatabase[5][1] = 13; scoreDatabase[5][2] = 84;} 
			if(scoreDatabase[5][0] >= 15 && scoreDatabase[5][0] <= 15) {scoreDatabase[5][1] = 14; scoreDatabase[5][2] = 91;} 

		}
		if(this.responseType == 2){ //teacher
			if(scoreDatabase[0][0] >= 0 && scoreDatabase[0][0] <= 3) {scoreDatabase[0][1] = 1; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 4 && scoreDatabase[0][0] <= 5) {scoreDatabase[0][1] = 2; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 6 && scoreDatabase[0][0] <= 11) {scoreDatabase[0][1] = 3; scoreDatabase[0][2] = 1;} 
			if(scoreDatabase[0][0] >= 12 && scoreDatabase[0][0] <= 15) {scoreDatabase[0][1] = 4; scoreDatabase[0][2] = 2;} 
			if(scoreDatabase[0][0] >= 16 && scoreDatabase[0][0] <= 17) {scoreDatabase[0][1] = 5; scoreDatabase[0][2] = 5;} 
			if(scoreDatabase[0][0] >= 18 && scoreDatabase[0][0] <= 21) {scoreDatabase[0][1] = 6; scoreDatabase[0][2] = 9;} 
			if(scoreDatabase[0][0] >= 22 && scoreDatabase[0][0] <= 25) {scoreDatabase[0][1] = 7; scoreDatabase[0][2] = 16;} 
			if(scoreDatabase[0][0] >= 26 && scoreDatabase[0][0] <= 28) {scoreDatabase[0][1] = 8; scoreDatabase[0][2] = 25;} 
			if(scoreDatabase[0][0] >= 29 && scoreDatabase[0][0] <= 29) {scoreDatabase[0][1] = 9; scoreDatabase[0][2] = 37;} 
			if(scoreDatabase[0][0] >= 30 && scoreDatabase[0][0] <= 31) {scoreDatabase[0][1] = 10; scoreDatabase[0][2] = 50;} 
			if(scoreDatabase[0][0] >= 32 && scoreDatabase[0][0] <= 34) {scoreDatabase[0][1] = 11; scoreDatabase[0][2] = 63;} 
			if(scoreDatabase[0][0] >= 35 && scoreDatabase[0][0] <= 39) {scoreDatabase[0][1] = 12; scoreDatabase[0][2] = 75;} 
			if(scoreDatabase[0][0] >= 40 && scoreDatabase[0][0] <= 42) {scoreDatabase[0][1] = 13; scoreDatabase[0][2] = 84;} 
			if(scoreDatabase[0][0] >= 43 && scoreDatabase[0][0] <= 43) {scoreDatabase[0][1] = 14; scoreDatabase[0][2] = 91;} 
			if(scoreDatabase[0][0] >= 44 && scoreDatabase[0][0] <= 44) {scoreDatabase[0][1] = 15; scoreDatabase[0][2] = 95;} 
			if(scoreDatabase[0][0] >= 45 && scoreDatabase[0][0] <= 45) {scoreDatabase[0][1] = 16; scoreDatabase[0][2] = 98;} 
			if(scoreDatabase[1][0] >= 0 && scoreDatabase[1][0] <= 3) {scoreDatabase[1][1] = 1; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 4 && scoreDatabase[1][0] <= 5) {scoreDatabase[1][1] = 2; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 6 && scoreDatabase[1][0] <= 7) {scoreDatabase[1][1] = 3; scoreDatabase[1][2] = 1;} 
			if(scoreDatabase[1][0] >= 8 && scoreDatabase[1][0] <= 9) {scoreDatabase[1][1] = 4; scoreDatabase[1][2] = 2;} 
			if(scoreDatabase[1][0] >= 10 && scoreDatabase[1][0] <= 10) {scoreDatabase[1][1] = 5; scoreDatabase[1][2] = 5;} 
			if(scoreDatabase[1][0] >= 11 && scoreDatabase[1][0] <= 14) {scoreDatabase[1][1] = 6; scoreDatabase[1][2] = 9;} 
			if(scoreDatabase[1][0] >= 15 && scoreDatabase[1][0] <= 16) {scoreDatabase[1][1] = 7; scoreDatabase[1][2] = 16;} 
			if(scoreDatabase[1][0] >= 17 && scoreDatabase[1][0] <= 18) {scoreDatabase[1][1] = 8; scoreDatabase[1][2] = 25;} 
			if(scoreDatabase[1][0] >= 19 && scoreDatabase[1][0] <= 19) {scoreDatabase[1][1] = 9; scoreDatabase[1][2] = 37;} 
			if(scoreDatabase[1][0] >= 20 && scoreDatabase[1][0] <= 21) {scoreDatabase[1][1] = 10; scoreDatabase[1][2] = 50;} 
			if(scoreDatabase[1][0] >= 22 && scoreDatabase[1][0] <= 23) {scoreDatabase[1][1] = 11; scoreDatabase[1][2] = 63;} 
			if(scoreDatabase[1][0] >= 24 && scoreDatabase[1][0] <= 25) {scoreDatabase[1][1] = 12; scoreDatabase[1][2] = 75;} 
			if(scoreDatabase[1][0] >= 26 && scoreDatabase[1][0] <= 27) {scoreDatabase[1][1] = 13; scoreDatabase[1][2] = 84;} 
			if(scoreDatabase[1][0] >= 28 && scoreDatabase[1][0] <= 28) {scoreDatabase[1][1] = 14; scoreDatabase[1][2] = 91;} 
			if(scoreDatabase[1][0] >= 29 && scoreDatabase[1][0] <= 29) {scoreDatabase[1][1] = 15; scoreDatabase[1][2] = 95;} 
			if(scoreDatabase[1][0] >= 30 && scoreDatabase[1][0] <= 30) {scoreDatabase[1][1] = 16; scoreDatabase[1][2] = 98;} 
			if(scoreDatabase[2][0] >= 0 && scoreDatabase[2][0] <= 5) {scoreDatabase[2][1] = 1; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 6 && scoreDatabase[2][0] <= 7) {scoreDatabase[2][1] = 2; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 8 && scoreDatabase[2][0] <= 9) {scoreDatabase[2][1] = 3; scoreDatabase[2][2] = 1;} 
			if(scoreDatabase[2][0] >= 10 && scoreDatabase[2][0] <= 11) {scoreDatabase[2][1] = 4; scoreDatabase[2][2] = 2;} 
			if(scoreDatabase[2][0] >= 12 && scoreDatabase[2][0] <= 13) {scoreDatabase[2][1] = 5; scoreDatabase[2][2] = 5;} 
			if(scoreDatabase[2][0] >= 14 && scoreDatabase[2][0] <= 16) {scoreDatabase[2][1] = 6; scoreDatabase[2][2] = 9;} 
			if(scoreDatabase[2][0] >= 17 && scoreDatabase[2][0] <= 19) {scoreDatabase[2][1] = 7; scoreDatabase[2][2] = 16;} 
			if(scoreDatabase[2][0] >= 20 && scoreDatabase[2][0] <= 21) {scoreDatabase[2][1] = 8; scoreDatabase[2][2] = 25;} 
			if(scoreDatabase[2][0] >= 22 && scoreDatabase[2][0] <= 22) {scoreDatabase[2][1] = 9; scoreDatabase[2][2] = 37;} 
			if(scoreDatabase[2][0] >= 23 && scoreDatabase[2][0] <= 24) {scoreDatabase[2][1] = 10; scoreDatabase[2][2] = 50;} 
			if(scoreDatabase[2][0] >= 25 && scoreDatabase[2][0] <= 26) {scoreDatabase[2][1] = 11; scoreDatabase[2][2] = 63;} 
			if(scoreDatabase[2][0] >= 27 && scoreDatabase[2][0] <= 28) {scoreDatabase[2][1] = 12; scoreDatabase[2][2] = 75;} 
			if(scoreDatabase[2][0] >= 29 && scoreDatabase[2][0] <= 30) {scoreDatabase[2][1] = 13; scoreDatabase[2][2] = 84;} 
			if(scoreDatabase[2][0] >= 31 && scoreDatabase[2][0] <= 31) {scoreDatabase[2][1] = 14; scoreDatabase[2][2] = 91;} 
			if(scoreDatabase[2][0] >= 32 && scoreDatabase[2][0] <= 32) {scoreDatabase[2][1] = 15; scoreDatabase[2][2] = 95;} 
			if(scoreDatabase[2][0] >= 33 && scoreDatabase[2][0] <= 33) {scoreDatabase[2][1] = 16; scoreDatabase[2][2] = 98;} 
			if(scoreDatabase[3][0] >= 0 && scoreDatabase[3][0] <= 1) {scoreDatabase[3][1] = 1; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 2 && scoreDatabase[3][0] <= 4) {scoreDatabase[3][1] = 2; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 5 && scoreDatabase[3][0] <= 6) {scoreDatabase[3][1] = 3; scoreDatabase[3][2] = 1;} 
			if(scoreDatabase[3][0] >= 7 && scoreDatabase[3][0] <= 8) {scoreDatabase[3][1] = 4; scoreDatabase[3][2] = 2;} 
			if(scoreDatabase[3][0] >= 9 && scoreDatabase[3][0] <= 9) {scoreDatabase[3][1] = 5; scoreDatabase[3][2] = 5;} 
			if(scoreDatabase[3][0] >= 10 && scoreDatabase[3][0] <= 11) {scoreDatabase[3][1] = 6; scoreDatabase[3][2] = 9;} 
			if(scoreDatabase[3][0] >= 12 && scoreDatabase[3][0] <= 14) {scoreDatabase[3][1] = 7; scoreDatabase[3][2] = 16;} 
			if(scoreDatabase[3][0] >= 15 && scoreDatabase[3][0] <= 16) {scoreDatabase[3][1] = 8; scoreDatabase[3][2] = 25;} 
			if(scoreDatabase[3][0] >= 17 && scoreDatabase[3][0] <= 18) {scoreDatabase[3][1] = 9; scoreDatabase[3][2] = 37;} 
			if(scoreDatabase[3][0] >= 19 && scoreDatabase[3][0] <= 21) {scoreDatabase[3][1] = 10; scoreDatabase[3][2] = 50;} 
			if(scoreDatabase[3][0] >= 22 && scoreDatabase[3][0] <= 23) {scoreDatabase[3][1] = 11; scoreDatabase[3][2] = 63;} 
			if(scoreDatabase[3][0] >= 24 && scoreDatabase[3][0] <= 24) {scoreDatabase[3][1] = 12; scoreDatabase[3][2] = 75;} 
			if(scoreDatabase[3][0] >= 25 && scoreDatabase[3][0] <= 25) {scoreDatabase[3][1] = 13; scoreDatabase[3][2] = 84;} 
			if(scoreDatabase[3][0] >= 26 && scoreDatabase[3][0] <= 26) {scoreDatabase[3][1] = 14; scoreDatabase[3][2] = 91;} 
			if(scoreDatabase[3][0] >= 27 && scoreDatabase[3][0] <= 27) {scoreDatabase[3][1] = 15; scoreDatabase[3][2] = 95;} 
			if(scoreDatabase[4][0] >= 0 && scoreDatabase[4][0] <= 2) {scoreDatabase[4][1] = 1; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 3 && scoreDatabase[4][0] <= 5) {scoreDatabase[4][1] = 2; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 6 && scoreDatabase[4][0] <= 7) {scoreDatabase[4][1] = 3; scoreDatabase[4][2] = 1;} 
			if(scoreDatabase[4][0] >= 8 && scoreDatabase[4][0] <= 8) {scoreDatabase[4][1] = 4; scoreDatabase[4][2] = 2;} 
			if(scoreDatabase[4][0] >= 9 && scoreDatabase[4][0] <= 9) {scoreDatabase[4][1] = 5; scoreDatabase[4][2] = 5;} 
			if(scoreDatabase[4][0] >= 10 && scoreDatabase[4][0] <= 11) {scoreDatabase[4][1] = 6; scoreDatabase[4][2] = 9;} 
			if(scoreDatabase[4][0] >= 12 && scoreDatabase[4][0] <= 12) {scoreDatabase[4][1] = 7; scoreDatabase[4][2] = 16;} 
			if(scoreDatabase[4][0] >= 13 && scoreDatabase[4][0] <= 13) {scoreDatabase[4][1] = 8; scoreDatabase[4][2] = 25;} 
			if(scoreDatabase[4][0] >= 14 && scoreDatabase[4][0] <= 14) {scoreDatabase[4][1] = 9; scoreDatabase[4][2] = 37;} 
			if(scoreDatabase[4][0] >= 15 && scoreDatabase[4][0] <= 15) {scoreDatabase[4][1] = 10; scoreDatabase[4][2] = 50;} 
			if(scoreDatabase[4][0] >= 16 && scoreDatabase[4][0] <= 16) {scoreDatabase[4][1] = 11; scoreDatabase[4][2] = 63;} 
			if(scoreDatabase[4][0] >= 17 && scoreDatabase[4][0] <= 17) {scoreDatabase[4][1] = 12; scoreDatabase[4][2] = 75;} 
			if(scoreDatabase[4][0] >= 18 && scoreDatabase[4][0] <= 18) {scoreDatabase[4][1] = 13; scoreDatabase[4][2] = 84;} 
			if(scoreDatabase[4][0] >= 19 && scoreDatabase[4][0] <= 19) {scoreDatabase[4][1] = 14; scoreDatabase[4][2] = 91;} 
			if(scoreDatabase[4][0] >= 20 && scoreDatabase[4][0] <= 20) {scoreDatabase[4][1] = 15; scoreDatabase[4][2] = 95;} 
			if(scoreDatabase[4][0] >= 21 && scoreDatabase[4][0] <= 21) {scoreDatabase[4][1] = 16; scoreDatabase[4][2] = 98;} 

		}
}}
//Calculate Strength Index
	void calculateStrength(){
		scoreDatabase[6][0] = scoreDatabase[0][1] + scoreDatabase[1][1] + scoreDatabase[2][1] + scoreDatabase[3][1] + scoreDatabase[4][1];
	if(scoreDatabase[6][0] == 5) {scoreDatabase[6][1] = 38; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 6) {scoreDatabase[6][1] = 40; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 7) {scoreDatabase[6][1] = 41; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 8) {scoreDatabase[6][1] = 43; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 9) {scoreDatabase[6][1] = 44; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 10) {scoreDatabase[6][1] = 45; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 11) {scoreDatabase[6][1] = 47; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 12) {scoreDatabase[6][1] = 18; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 13) {scoreDatabase[6][1] = 49; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 14) {scoreDatabase[6][1] = 51; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 15) {scoreDatabase[6][1] = 52; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 16) {scoreDatabase[6][1] = 53; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 17) {scoreDatabase[6][1] = 55; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 18) {scoreDatabase[6][1] = 56; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 19) {scoreDatabase[6][1] = 58; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 20) {scoreDatabase[6][1] = 59; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 21) {scoreDatabase[6][1] = 60; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 22) {scoreDatabase[6][1] = 62; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 23) {scoreDatabase[6][1] = 63; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 24) {scoreDatabase[6][1] = 64; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 25) {scoreDatabase[6][1] = 66; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 26) {scoreDatabase[6][1] = 67; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 27) {scoreDatabase[6][1] = 68; scoreDatabase[6][2] = 1;} 
	if(scoreDatabase[6][0] == 28) {scoreDatabase[6][1] = 70; scoreDatabase[6][2] = 2;} 
	if(scoreDatabase[6][0] == 29) {scoreDatabase[6][1] = 71; scoreDatabase[6][2] = 3;} 
	if(scoreDatabase[6][0] == 30) {scoreDatabase[6][1] = 73; scoreDatabase[6][2] = 3;} 
	if(scoreDatabase[6][0] == 31) {scoreDatabase[6][1] = 74; scoreDatabase[6][2] = 4;} 
	if(scoreDatabase[6][0] == 32) {scoreDatabase[6][1] = 75; scoreDatabase[6][2] = 5;} 
	if(scoreDatabase[6][0] == 33) {scoreDatabase[6][1] = 77; scoreDatabase[6][2] = 6;} 
	if(scoreDatabase[6][0] == 34) {scoreDatabase[6][1] = 78; scoreDatabase[6][2] = 7;} 
	if(scoreDatabase[6][0] == 35) {scoreDatabase[6][1] = 79; scoreDatabase[6][2] = 8;} 
	if(scoreDatabase[6][0] == 36) {scoreDatabase[6][1] = 81; scoreDatabase[6][2] = 10;} 
	if(scoreDatabase[6][0] == 37) {scoreDatabase[6][1] = 82; scoreDatabase[6][2] = 12;} 
	if(scoreDatabase[6][0] == 38) {scoreDatabase[6][1] = 83; scoreDatabase[6][2] = 13;} 
	if(scoreDatabase[6][0] == 39) {scoreDatabase[6][1] = 85; scoreDatabase[6][2] = 16;} 
	if(scoreDatabase[6][0] == 40) {scoreDatabase[6][1] = 86; scoreDatabase[6][2] = 18;} 
	if(scoreDatabase[6][0] == 41) {scoreDatabase[6][1] = 88; scoreDatabase[6][2] = 21;} 
	if(scoreDatabase[6][0] == 42) {scoreDatabase[6][1] = 89; scoreDatabase[6][2] = 23;} 
	if(scoreDatabase[6][0] == 43) {scoreDatabase[6][1] = 90; scoreDatabase[6][2] = 25;} 
	if(scoreDatabase[6][0] == 44) {scoreDatabase[6][1] = 92; scoreDatabase[6][2] = 30;} 
	if(scoreDatabase[6][0] == 45) {scoreDatabase[6][1] = 93; scoreDatabase[6][2] = 32;} 
	if(scoreDatabase[6][0] == 46) {scoreDatabase[6][1] = 94; scoreDatabase[6][2] = 35;} 
	if(scoreDatabase[6][0] == 48) {scoreDatabase[6][1] = 97; scoreDatabase[6][2] = 42;} 
	if(scoreDatabase[6][0] == 49) {scoreDatabase[6][1] = 98; scoreDatabase[6][2] = 45;} 
	if(scoreDatabase[6][0] == 50) {scoreDatabase[6][1] = 100; scoreDatabase[6][2] = 50;} 
	if(scoreDatabase[6][0] == 53) {scoreDatabase[6][1] = 101; scoreDatabase[6][2] = 51;} 
	if(scoreDatabase[6][0] == 52) {scoreDatabase[6][1] = 103; scoreDatabase[6][2] = 58;} 
	if(scoreDatabase[6][0] == 53) {scoreDatabase[6][1] = 104; scoreDatabase[6][2] = 61;} 
	if(scoreDatabase[6][0] == 54) {scoreDatabase[6][1] = 105; scoreDatabase[6][2] = 63;} 
	if(scoreDatabase[6][0] == 55) {scoreDatabase[6][1] = 107; scoreDatabase[6][2] = 68;} 
	if(scoreDatabase[6][0] == 56) {scoreDatabase[6][1] = 108; scoreDatabase[6][2] = 70;} 
	if(scoreDatabase[6][0] == 57) {scoreDatabase[6][1] = 109; scoreDatabase[6][2] = 73;} 
	if(scoreDatabase[6][0] == 58) {scoreDatabase[6][1] = 111; scoreDatabase[6][2] = 77;} 
	if(scoreDatabase[6][0] == 59) {scoreDatabase[6][1] = 112; scoreDatabase[6][2] = 79;} 
	if(scoreDatabase[6][0] == 60) {scoreDatabase[6][1] = 113; scoreDatabase[6][2] = 81;} 
	if(scoreDatabase[6][0] == 61) {scoreDatabase[6][1] = 115; scoreDatabase[6][2] = 84;} 
	if(scoreDatabase[6][0] == 62) {scoreDatabase[6][1] = 116; scoreDatabase[6][2] = 86;} 
	if(scoreDatabase[6][0] == 63) {scoreDatabase[6][1] = 117; scoreDatabase[6][2] = 87;} 
	if(scoreDatabase[6][0] == 64) {scoreDatabase[6][1] = 119; scoreDatabase[6][2] = 90;} 
	if(scoreDatabase[6][0] == 65) {scoreDatabase[6][1] = 120; scoreDatabase[6][2] = 91;} 
	if(scoreDatabase[6][0] == 66) {scoreDatabase[6][1] = 122; scoreDatabase[6][2] = 93;} 
	if(scoreDatabase[6][0] == 67) {scoreDatabase[6][1] = 123; scoreDatabase[6][2] = 94;} 
	if(scoreDatabase[6][0] == 68) {scoreDatabase[6][1] = 124; scoreDatabase[6][2] = 95;} 
	if(scoreDatabase[6][0] == 69) {scoreDatabase[6][1] = 126; scoreDatabase[6][2] = 96;} 
	if(scoreDatabase[6][0] == 70) {scoreDatabase[6][1] = 127; scoreDatabase[6][2] = 97;} 
	if(scoreDatabase[6][0] == 71) {scoreDatabase[6][1] = 128; scoreDatabase[6][2] = 97;} 
	if(scoreDatabase[6][0] == 72) {scoreDatabase[6][1] = 130; scoreDatabase[6][2] = 98;} 
	if(scoreDatabase[6][0] == 73) {scoreDatabase[6][1] = 131; scoreDatabase[6][2] = 98;} 
	if(scoreDatabase[6][0] == 74) {scoreDatabase[6][1] = 133; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 75) {scoreDatabase[6][1] = 134; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 76) {scoreDatabase[6][1] = 135; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 77) {scoreDatabase[6][1] = 137; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 78) {scoreDatabase[6][1] = 138; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 79) {scoreDatabase[6][1] = 139; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 80) {scoreDatabase[6][1] = 141; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 81) {scoreDatabase[6][1] = 142; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 82) {scoreDatabase[6][1] = 143; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 83) {scoreDatabase[6][1] = 145; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 84) {scoreDatabase[6][1] = 146; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 85) {scoreDatabase[6][1] = 148; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 86) {scoreDatabase[6][1] = 149; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 87) {scoreDatabase[6][1] = 150; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 88) {scoreDatabase[6][1] = 152; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 89) {scoreDatabase[6][1] = 153; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 90) {scoreDatabase[6][1] = 154; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 91) {scoreDatabase[6][1] = 156; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 92) {scoreDatabase[6][1] = 157; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 93) {scoreDatabase[6][1] = 158; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 94) {scoreDatabase[6][1] = 160; scoreDatabase[6][2] = 99;} 
	if(scoreDatabase[6][0] == 95) {scoreDatabase[6][1] = 161; scoreDatabase[6][2] = 99;} 
}
}

