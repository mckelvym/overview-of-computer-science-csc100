import javax.swing.*;

public class Spinny{
	public static void main(String[] args){
		Integer value = new Integer(50); 
		 Integer min = new Integer(0);
		 Integer max = new Integer(100); 
		 Integer step = new Integer(1); 
		 SpinnerNumberModel model = new SpinnerNumberModel(value, min, max, step); 
		 int fifty = model.getNumber().intValue(); 
		IO.outL(model.getNumber().intValue());
	}
}