public class SocketStuff{
	
	public static void main(String[] args){new SocketStuff();}
	
	SocketStuff(){
		Runtime runtime = Runtime.getRuntime();
		IO.outL("Available Processors: " + Integer.toString(runtime.availableProcessors()));
		IO.outL("Free Memory: " + Long.toString(runtime.freeMemory()));
		IO.outL("Max Memory: " + Long.toString(runtime.maxMemory()));
		IO.outL("Total Memory: " + Long.toString(runtime.totalMemory()));
		// runtime.halt(0);
	}
}