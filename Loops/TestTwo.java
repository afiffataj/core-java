class TestTwo {
    public static void main(String[] args) {

        int x = 6;
        int y = 4;
        int z = 3;

        System.out.println(x++ * ++y); //6*5=30
        System.out.println(--x + z++); //6+3=9
        System.out.println(x-- + ++y - --z); //6+6-3=9
        System.out.println(x); //5
        System.out.println(y); //6
        System.out.println(z); //3
    }
}