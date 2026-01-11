class SwitchCaseStatement{
	public static void main(String[] args) {

		System.out.println("Select as per your choice..");
		
		int choice = 0;

		switch(choice){
			case 1 : {                     //case data type should be match with statement data type 
				System.out.println("Statement - 1");
				break;
			}
			case 2 : {
				System.out.println("Statement - 2");
				break;
			} 
			case 3 : {
				System.out.println("Statement - 3");
				break;
			}
			default : {
				System.out.println("Did not select anything");
			}
		}

		System.out.println("Thanks You!");

	}
}