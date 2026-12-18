class CricketRunner{
	public static void main(String[] args){
		
		String result=Cricket.cricketTeam("Engand");
		System.out.println(result);
		
		Cricket.cricketTeam("INDIA");
		Cricket.cricketTeam("Rohit",45);
		
		OdiCricket.cricketTeam("AUSTRAIA");
		OdiCricket.cricketTeam("Hary",90);
	}
}