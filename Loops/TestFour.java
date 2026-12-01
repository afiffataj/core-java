class TestFour {
    public static void main(String[] args) {

        int p = 10;
        int q = 6;
        int r = 4;

        System.out.println(p++ + q-- * ++r); //10+6*5=40
        System.out.println(--p * ++q - r++); //10*6-5=55
        System.out.println((p++ - --q) * ++r); //(10-5)*7=35
        System.out.println(p); //11
        System.out.println(q); //5
        System.out.println(r); //7
    }
}