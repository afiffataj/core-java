class Extreme {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;
        int c = 2;
        int d = 4;

        System.out.println(a++ + (++b * c)); //10+(6*2)=22
        System.out.println(--a + (b++ * ++c)); //10+(6*3)=28
        System.out.println((a-- + b) * (c++ - --d)); //(10+7)*(3-3)=0
        System.out.println(++a + (b-- * c) - d++); //(10+(7*4)-3)=35
        System.out.println(a); //10
        System.out.println(b); //6
        System.out.println(c); //4
        System.out.println(d); //4
    }
}