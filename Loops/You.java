class You{
	public static void main(String[] gyfhvbn){
		
		int a=10;
		int b=17;
		int c=27;
		
		
		int d=--c - ++a; //26-11=15
		int e=--d + b++; //14+17=31
		int f=--b + ++c - --d + ++a; //17+27-13+12=43
		System.out.println(a); //12
		System.out.println(b); //17
		System.out.println(c); //27
		System.out.println(d); //13
		System.out.println(e); //31
		System.out.println(f);  //43
	}
}
	
		