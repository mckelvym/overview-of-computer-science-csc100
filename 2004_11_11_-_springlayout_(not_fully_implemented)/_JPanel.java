import java.awt.*;
import javax.swing.*;

public class _JPanel extends JFrame{
	
	private String N = SpringLayout.NORTH;
	private String S = SpringLayout.SOUTH;
	private String E = SpringLayout.EAST;
	private String W = SpringLayout.WEST;
	
	static JLabel one = new JLabel("1");
	static JLabel two = new JLabel("22");
	static JLabel three = new JLabel("333");
	static JLabel four = new JLabel("4444");
	static JLabel five = new JLabel("55555");	
	
	public static void main(String[] args){
		(new _JPanel()).setVisible(true);}
	
	_JPanel(){
		super("");
		SpringLayout layout = new SpringLayout();
        this.setLayout(layout);
        add(layout, one, W, 5, this, W);
        add(layout, one, E, 5, two, W);
        add(layout, two, W, 5, one, E);
        add(layout, two, E, 5, three, W);
        add(layout, three, W, 5, two, E);
        add(layout, three, E, 5, four, W);
        add(layout, four, W, 5, three, E);
        add(layout, four, E, 5, five, W);
        add(layout, five, W, 5, four, E);
        add(layout, five, E, 5, this, E);
        this.add(one);
        this.add(two);
        this.add(three);
        this.add(four);
        this.add(five);
        
	}
	public static void add(SpringLayout layout, Component component1, String side, int distance, Component component2, String fromside){
		layout.putConstraint(side, component1, distance, fromside, component2);
	}
}