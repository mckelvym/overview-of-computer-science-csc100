	public static int GUI()
	{
		int x;
		Object[] options = {"OSPF","RIP"};
		
		x = JOptionPane.showOptionDialog(null, "What Algorithm you want to use "
    	,"Deciding the Algorithm",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE,
    	null,options,options[0]);
	
		
		if (x == 0)
		{
			System.out.println("The Algorithm chosen is OSPF");
		}
		else if (x == 1)
		{
			System.out.println("The Algorithm chosen is RIP");
		}
		return x;
	
	}
	
	
	
	
	public static String GUIforAI()
	{
	String AIIP;
			
		AIIP = JOptionPane.showInputDialog("Enter the IP address of AI");
		if (AIIP == null)
		{
		System.exit(0);
		}
		else 
		{
		System.out.println("The IP address of AI is " + AIIP);
		}
		return AIIP;
		
		
	}