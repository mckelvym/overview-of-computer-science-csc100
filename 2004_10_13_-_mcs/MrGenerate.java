// this class returns characters...
class MrGenerate{
	
	// integers storing the values of where upper/lowercase and numbers are
	static int lowerC[] = {97,122};
	static int upperC[] = {65,90};
	static int numbers[] = {48,57};
			
	// returns only uppercase characters
	static char genUpperCase(){
		int temp;
		do{
			temp = rand();
		}while((temp < upperC[0]) || (temp > upperC[1]));
		return ((char)temp);
	}
	// returns only lowercase characters
	static char genLowerCase(){
		int temp;
		do{
			temp = rand();
		}while((temp < lowerC[0]) || (temp > lowerC[1]));
		return ((char)temp);
	}
	// returns only characters that are numbers
	static char genNumber(){
		int temp;
		do{
			temp = rand();
		}while((temp < numbers[0]) || (temp > numbers[1]));
		return ((char)temp);
	}
	// returns only uppercase, lowercase, and number characters
	static char genAny(){
		int temp = 0;
		boolean exit = false;
		while(!exit){
			temp = rand();
			if((temp >= numbers[0]) && (temp <= numbers[1])){
				exit = true;
			}
			else if((temp >= lowerC[0]) && (temp <= lowerC[1])){
				exit = true;
			}
			else if((temp >= upperC[0]) && (temp <= upperC[1])){
				exit = true;
			}			
		}
		return ((char)temp);
	}
	// generates a random integer from 0 to 125
	static int rand(){
		return (int)(Math.random()*125);
	}
}