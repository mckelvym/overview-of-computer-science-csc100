import java.util.*;

final class BinDecHexTable{
	static String HexToBin(String x){
		Hashtable ht = new Hashtable();
		ht.put("0","0000");
		ht.put("1","0001");
		ht.put("2","0010");
		ht.put("3","0011");
		ht.put("4","0100");
		ht.put("5","0101");
		ht.put("6","0110");
		ht.put("7","0111");
		ht.put("8","1000");
		ht.put("9","1001");
		ht.put("A","1010");
		ht.put("B","1011");
		ht.put("C","1100");
		ht.put("D","1101");
		ht.put("E","1110");
		ht.put("F","1111");
		return ((String)ht.get(x));}
	static String HexToDec(String x){
		Hashtable ht = new Hashtable();
		ht.put("0","0");
		ht.put("1","1");
		ht.put("2","2");
		ht.put("3","3");
		ht.put("4","4");
		ht.put("5","5");
		ht.put("6","6");
		ht.put("7","7");
		ht.put("8","8");
		ht.put("9","9");
		ht.put("A","10");
		ht.put("B","11");
		ht.put("C","12");
		ht.put("D","13");
		ht.put("E","14");
		ht.put("F","15");
		return ((String)ht.get(x));}
	static String DecToBin(String x){
		return Long.toBinaryString(Long.parseLong(x));}
	static String DecToHex(String x){
		return Long.toHexString(Long.parseLong(x));}
	static String BinToDec(String x){
		Hashtable ht = new Hashtable();
		ht.put("0","0");
		ht.put("1","1");
		return ((String)ht.get(x));}
	static String BinToHex(String x){
		Hashtable ht = new Hashtable();
		ht.put("0000","0");
		ht.put("0001","1");
		ht.put("0010","2");
		ht.put("0011","3");
		ht.put("0100","4");
		ht.put("0101","5");
		ht.put("0110","6");
		ht.put("0111","7");
		ht.put("1000","8");
		ht.put("1001","9");
		ht.put("1010","A");
		ht.put("1011","B");
		ht.put("1100","C");
		ht.put("1101","D");
		ht.put("1110","E");
		ht.put("1111","F");
		return ((String)ht.get(x));}
}
	