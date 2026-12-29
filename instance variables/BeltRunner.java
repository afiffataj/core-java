class BeltRunner {
    public static void main(String[] args) {
		
        System.out.println("object 1");
        Belt belt1 = new Belt("Gucci", "Black", 1500, 32, 40.5d, 2.5f, true, 'M', 987654l);
		
		System.out.println("object 2");
       Belt belt2 = new Belt("Puma", "Brown", 1200, 34, 42.5d, 3.5f, false, 'L', 876543l);
	   
	   System.out.println("object 3");
        Belt belt3 = new Belt("Nike", "Blue", 1800, 36, 44.5d, 2.8f, true, 'S', 765432l);
		
		System.out.println("object 4");
        Belt belt4 = new Belt("Adidas", "White", 2000, 38, 46.5d, 3.2f, true, 'M', 654321l);
		
		System.out.println("object 5");
        Belt belt5 = new Belt("Levis", "Grey", 1100, 30, 38.5d, 2.0f, false, 'S', 543210l);
		
		System.out.println("object 6");
        Belt belt6 = new Belt("AlleSolly", "Tan", 1600, 35, 43.5d, 2.7f, true, 'L', 432109l);
		
		System.out.println("object 7");
        Belt belt7 = new Belt("PeterEngland", "Navy", 1400, 33, 41.5d, 2.4f, true, 'M', 321098l);
		
		System.out.println("object 8");
        Belt belt8 = new Belt("Woodland", "DarkBrown", 1900, 37, 45.5d, 3.0f, false, 'L', 210987l);
		
		System.out.println("object 9");
        Belt belt9 = new Belt("Raymond", "Maroon", 1700, 31, 39.5d, 2.6f, true, 'S', 109876l);
		
		System.out.println("object 10");
        Belt belt10 = new Belt("Zara", "Olive", 1300, 34, 42.0d, 2.3f, true, 'M', 998877l);

    }
}