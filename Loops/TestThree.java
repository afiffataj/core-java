class TestThree {
    public static void main(String[] args) {

        int a = 8;
        int b = 3;
        int c = 5;

        System.out.println((a++ + b) * ++c); //(8+3)*6=66
        System.out.println(--a + (b++ * c)); //8+(3*6)=26
        System.out.println((a-- * ++b) - c++); //(8*5)-6=34
        System.out.println(a); //7
        System.out.println(b); //5
        System.out.println(c); //7
    }
}