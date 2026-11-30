class Time{
	public static void main(String[] hguyjhvg){
		
		int a=10;
		++a;   
		System.out.println(a); //11
		
		int c=++a; //pre->1st initiaize then use
		System.out.println(c); //12
		
		a++; 
		c++;
		System.out.println(a);  //13
		System.out.println(c);  //13

        int d=a++; //post->1st use then initiaize  
		System.out.println(d);  //13
		System.out.println(a);   //14
	}
}
		
		
		
		