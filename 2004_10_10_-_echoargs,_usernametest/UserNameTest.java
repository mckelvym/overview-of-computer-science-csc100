import java.io.*;

class UserNameTest{
	static BufferedReader d = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) {
        System.out.println("Username: " + System.getProperty("user.name"));
        System.out.println("User home directory: " + System.getProperty("user.home"));
        System.out.println("User current working directory: " + System.getProperty("user.dir"));
        System.out.println("Operating system version: " + System.getProperty("os.version"));
        System.out.println("Operating system name: " + System.getProperty("os.name"));
        System.out.println("Operating system architecture: " + System.getProperty("os.arch"));
        System.out.println("");
        System.out.println("Press Enter");
        try{String temp = d.readLine();}catch(Exception e){}
    }
}

