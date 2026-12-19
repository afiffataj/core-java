class TagRunner{
	public static void main(String[] args){
		
		Tag.theTagBrandPresent();
		
		new Tag();
		
		new Tag(100);
		new Tag(20,true);
		new Tag(12,35.5d,'A');
		new Tag(8756847l,55,11,"TSV");
	
		
	}
}