class IfElseIfStatement{
	public static void main(String[] args) {
		
		// System.out.println("Statement - 1");

		// if(true){
		// 	System.out.println("Statement - 2");
		// }
		// else if (false){
		// 	System.out.println("Statement - 3");
		// }
		// else{
		// 	System.out.println("Statement - 4");
		// }

		// System.out.println("Statement - 5");

		char signal = 'R';
		if((signal == 'R') || (signal == 'r')){
			System.out.println("Please Stop!");
		}
		else if((signal == 'Y') || (signal == 'y')){
			System.out.println("Please Get Set Ready!");
		}
		else if((signal == 'G') || (signal == 'g')){
			System.out.println("Please Get Lost!");
		}else{
			System.out.println("Do Whatever you Want!");
		}

	}
}