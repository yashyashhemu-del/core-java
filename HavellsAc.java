class HavellsAc
{
	//static variables
	static boolean isSwitch;
	static int maxTemperature=30;
	static int minTemperature=10;
	static int currentTemperature=17;
	
	//static methods
	//method with return and without parameter
	public static boolean onOrOff()
	{
		
		//method body;
		System.out.println("OnOrOff method started");
		
		//conditional statements
		if (isSwitch == false)
		{
			isSwitch =  true;
			System.out.println("Ac is ON : " + isSwitch);
		}
		else
		{
			isSwitch = false;
			System.out.println("AC is OFF: " + isSwitch);
		}
		
		System.out.println("OnOrOff method ended");
		
		return isSwitch;
	}


}