class BinDecHex{
	static String binToHex(String x){
		return decToHex(binToDec(x));
	}
	static String decToHex(String x){
		return BinDecHexTable.DecToHex(x);
	}
	static String binToDec(String x){
		long power = x.length() - 1;
		String returnString = new String("0");
		for(int a = 0; a < x.length(); a++){
			returnString = Long.toString(Long.parseLong(returnString) + ((long)(Long.parseLong(x.substring(a,a+1)) * StrictMath.pow(2,power))));
			power--;
		}
		return returnString;
	}
	static String hexToDec(String x){
		long power = x.length() - 1;
		String returnString = new String("0");
		for(int a = 0; a < x.length(); a++){
			returnString = Long.toString(Long.parseLong(returnString) + ((long)(Long.parseLong(BinDecHexTable.HexToDec(x.substring(a,a+1).toUpperCase())) * StrictMath.pow(16,power))));
			power--;
		}
		return returnString;
	}
	static String decToBin(String x){
		return BinDecHexTable.DecToBin(x);
	}
	static String hexToBin(String x){
		String returnString = new String();
		for(int a = 0; a < x.length(); a++){
			//if(a != 0){returnString += " ";}
			returnString += BinDecHexTable.HexToBin(x.substring(a,a+1).toUpperCase());}
		return returnString;
	}
}