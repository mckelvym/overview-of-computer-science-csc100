import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class SysTime implements Runnable{
	
	File file, backup;
	FileOut fout = new FileOut();
	FileDialog fileDialog;
	
	public static void main(String[] args){new SysTime(args);}
	
	SysTime(String[] args){
		if(args.length > 0){
			file = new File(args[0]);
			setBackup(file);
		}
		else{
			getFile();	
		}
		(new Thread(this)).start();
	}	
	
	public void getFile(){
		(fileDialog = new FileDialog(new JFrame(), "Save", FileDialog.SAVE)).show();
    	file = new File(fileDialog.getDirectory() + fileDialog.getFile());
    	setBackup(fileDialog.getDirectory(), fileDialog.getFile());    	
	}
	
	public void setBackup(File f){
		StringBuilder temp;
		temp = new StringBuilder(f.toString());
		temp = temp.insert(temp.indexOf("."), "_2");
		backup = new File(temp.toString());
	}
		
	public void setBackup(String str1, String str2){
		StringBuilder temp;
		temp = new StringBuilder(str2);
    	temp = temp.insert(temp.indexOf("."), "_2");
    	backup = new File(str1 + temp.toString());	
	}
	
	public void write(File f){try{
		fout.open(f);
		fout.write(Calendar.getInstance().getTime().toString());
		fout.close();
		}catch(Exception e){System.out.println("ERROR WRITING");}
	}
	
	public void run(){
		boolean write_backup = false;
		while(true){
			if(!write_backup)
				write(file);
			else write(backup);
			write_backup = !write_backup;
			IO.outL(Calendar.getInstance().getTime().toString());
			try{Thread.sleep(1000);}
			catch(Exception e){}
		}
	}
}