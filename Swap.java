//6. **Swap Two Variables:** Declare two integer variables and swap their values using a third variable
class Swap{
    public static void main(String[] args){
        int a = 5;
        int b = 10;
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}