import java.awt.Point;
import java.io.*;

class Points{
	static BufferedReader d = new BufferedReader(new InputStreamReader(System.in));
	public static void main(String[] args){
		Point p = new Point(1,2);
		System.out.println("The Point: (" + p.x + "," + p.y + ")");
		System.out.println("X = " + p.getX() + "   Y = " + p.getY());
		System.out.println("Point.toString() = " + p.toString());
		System.out.println("Point.getLocation() = " + p.getLocation());
		out("");
		out("translate(dx,dy) = moves by (x + dx, y + dy)");
		out("setLocation(x,y) or setLocation(Point p)");
		out("move(x,y) = moves to a point (x,y)");
		out("getLocation() = returns location in (x,y) plane");
		out("");
		out("Press Enter");
        try{String temp = d.readLine();}catch(Exception e){}
	}
	public static void out(String str){
		System.out.println(str);
	}
}