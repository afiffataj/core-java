class BankBalance{
	public static void main(String[] args){
		
		int choice=1;
		
		do{
			
			System.out.println("Enter 1 To Check Your BankBalance");
			System.out.println("Enter 2 To Withdrawal of money");
			System.out.println("Enter 3 To add your money");
			System.out.println("Enter 4 To exit from account");
			System.out.println("Enter ur choice:"+choice);
			
			if(choice==1){
			System.out.println("i am checking ur bank balance");
			}else if(choice==2){
			System.out.println("i am with drawing ur money");
			}else if(choice==3){
			System.out.println("i am adding ur money");
	        }else if(choice==4){
			System.out.println("i am exiting");
			}else{
            System.out.println("Invalid choice");
			}	
			choice++;
			
		}while(choice<=4);
	}
}
		
		
			