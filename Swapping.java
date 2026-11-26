//7. **Swap Without Third Variable:** Swap two integer variables without using a third variable.
class Swapping{
    public static void main(String[] args){
        int a = 5;
        int b = 10;
        a = a + b; 
        b = a - b; 
        a = a - b; 
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}