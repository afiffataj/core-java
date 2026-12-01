class Head{
	public static void main(String[] gjbj){
		
		int a=1;
		int b=2;
		int c=1;
		
	   System.out.println(a++); //1
       System.out.println(b++); //2
       System.out.println(c++); //1
       System.out.println(a); //2
       System.out.println(b); //3
       System.out.println(c); //2
       c=a+b; //2+3=5
       
       int d=c-- + --a ; //5+1=6
	   System.out.println(d); //6	
       System.out.println(c);  //4		
       System.out.println(b); //3		
       System.out.println(a); 	//1
	}
}	



