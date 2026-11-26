//6. **Swap Two Variables:** Declare two integer variables and swap their values using a third variable
class Swap{
    public static void main(String[] args){
        int a = 5;
        int b = 10;
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("Swapping: a = " + a + ", b = " + b);
    }
}