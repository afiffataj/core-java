class Mobile {
    public static void main(String[] args) {

        int p = 5;
        int q = 10;

        System.out.println(p++ + ++q);  //5+11
        System.out.println(--p + q++); //5+11
        System.out.println(p-- + --q); //5+11
        System.out.println(p); //4
        System.out.println(q); //11
    }
}