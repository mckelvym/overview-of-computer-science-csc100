import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MCSv2 extends JFrame{
	
	static JTextArea jTextArea;
	static String title = "MCSv2";
	
	// for frame position
	static int xpos, ypos, sizex = 550, sizey = 400;
	static Dimension screen;
	static Toolkit toolkit;
	
	public static void main(String[] args){(new MCSv2(args)).setVisible(true);}	
	MCSv2(String[] args){
		// the title of this frame
		super(title);
		this.setSize(sizex, sizey);
		// get the toolkit (used for screen size)
		toolkit = this.getToolkit();
		screen = toolkit.getScreenSize();
		// convert pixel width and height into an integer
		xpos = (int)(screen.getWidth());
		ypos = (int)(screen.getHeight());
		// centers this frame on the screen
		this.setLocation((xpos - sizex)/2, (ypos - sizey)/2);
		this.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        
		this.addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
				System.exit(0);
		}});
		
		jTextArea = new JTextArea();
		jTextArea.setBackground(Color.black);
		jTextArea.setForeground(Color.lightGray);
		jTextArea.setFont(new Font("Lucida Sans", Font.BOLD, 12));
		JScrollPane scrollPane = new JScrollPane(jTextArea, 
			JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		//jTextArea.setEditable(false);
		
		
		this.getContentPane().setLayout(new GridLayout(1,1));
		this.getContentPane().add(scrollPane);
		
		jTextArea.addMouseListener(new MouseListener(){
			public void mousePressed(MouseEvent me){}
			public void mouseClicked(MouseEvent me){}
			public void mouseReleased(MouseEvent me){
				//out(" - Mouse Released:");
				if(me.isPopupTrigger()){
				}}
			public void mouseEntered(MouseEvent me){//}
				out(" - Mouse Entered");}
			public void mouseExited(MouseEvent me){}
				//out(" - Mouse Exited");}
		});		
		
		JMenuBar jmenubar = new JMenuBar();
		JMenu jmenu_file = new JMenu("File");
		JMenuItem jmenuitem_file_exit = new JMenuItem("Exit");
		JMenuItem jmenuitem_file_dialog = new JMenuItem("Dialog");
		final JCheckBoxMenuItem jcbmi = new JCheckBoxMenuItem("Change State");
		
		jmenu_file.add(jcbmi);
		jmenu_file.addSeparator();
		jmenu_file.add(jmenuitem_file_dialog);
		jmenu_file.add(jmenuitem_file_exit);
		jmenubar.add(jmenu_file);
		this.setJMenuBar(jmenubar);
		
		jmenuitem_file_exit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				System.exit(0);
		}});
		jmenuitem_file_dialog.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				dialog("Hey, LISG");
		}});
		jcbmi.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				System.out.println("State Changed: " + Boolean.toString(jcbmi.getState()));
		}});
	}
	final void dialog(String str){
		(new JOptionPane()).showMessageDialog(this, str);}
	final void out(String str){
		System.out.println(str);}
	final void out(int Int){
		System.out.println(Int);}
}