public class Test{
	
	public static void main(String args[]) throws Exception{
		FileOut fio = new FileOut("dog.txt");
		fio.open();
		fio.write("GOOBER");
		fio.close();
		FileIn fin = new FileIn("dog.txt");
		fin.open();
		IO.outL(fin.readln());
		fin.close();
	}
}