class TestOne {
    public static void main(String[] args) {

        int a = 12;
        int b = 7;

        System.out.println(a++ + ++b); //12+8=20
        System.out.println(--a - b++); //12-8=4
        System.out.println(a); //12
        System.out.println(b); //9
    }
}