import java.awt.*;
import java.awt.event.*;
import java.applet.Applet;
import java.util.*;

// The applet tests the DirectSearchFactorization class

public class FactorizationApplet extends Applet {

  private Button factorButton = null;
  private Label numberLabel = null;
  private TextField numberTextField = null;
  private Label numDivisionsLabel = null;
  private TextField numDivisionsTextField = null;
  private Label factorsLabel = null;
  private TextField factorsTextField = null;
  private DirectSearchFactorization dsf = null;

  private static final long MAX = 1000000;

  // Run as application
  public static void main (String[] args) {
    // Create frame to house the applet
	Frame frame = new Frame ("Factorization into Primes");
	// Create an instance of the applet
    FactorizationApplet app = new FactorizationApplet ();
    // Add it to the center of the frame
    frame.add (app, BorderLayout.CENTER);
    frame.setSize (450, 150);
    // Listen for window closing event
    frame.addWindowListener (new WindowAdapter () {
      public void windowClosing (WindowEvent e) {
        System.exit (0);}});
    // Call the applet methods
    app.init ();
    app.start ();
    // Set the frame visible
    frame.setVisible (true);
 }
  // Override Applet methods
  public void init () {

    Panel panel = new Panel ();

    panel.setLayout (new GridLayout (3, 2));
    numberLabel = new Label ("Number to Factor <= " + Long.toString (MAX));
    panel.add (numberLabel);
    numberTextField = new TextField ("387921", 25);
    panel.add (numberTextField);

    factorsLabel = new Label ("Prime Factors");
    panel.add (factorsLabel);
    factorsTextField = new TextField ("", 25);
    factorsTextField.setEditable (false);
    panel.add (factorsTextField);

    numDivisionsLabel = new Label ("Number of Divisions");
    panel.add (numDivisionsLabel);
    numDivisionsTextField = new TextField ("", 25);
    numDivisionsTextField.setEditable (false);
    panel.add (numDivisionsTextField);

    add (panel);

    factorButton = new Button ("Factor");
    add (factorButton);

    dsf = new DirectSearchFactorization (MAX);
  }

  public void paint (Graphics g) {}

  public boolean action (Event e, Object arg) {
    if (e.target == factorButton) {
      factor ();
      repaint ();
      return true;}
    else {
      return false;}}

  private void factor () {
    long n = 0;
    factorsTextField.setText ("");
    try {
      n = Long.parseLong (numberTextField.getText ());
      if (n <= MAX) {
        Vector factors = dsf.getPrimeFactors (n);
        factorsTextField.setText (factors.toString ());
        System.out.println(factors.toString());
        numDivisionsTextField.setText (Long.toString (dsf.getNumDivisions ()));
      }
    } catch (Exception e) {System.out.println (e.toString ());}
  } 
}

