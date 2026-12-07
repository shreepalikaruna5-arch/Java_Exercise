/**
 * 32\. **Integer vs Double Division:** Write a program to demonstrate the difference between integer division and floating-point division.

```
int a = 17;
int b = 5;
```
`.
Display the results of `a / b` and `a / (double)b


 */
public class Integer_vs_Double_Division {
    public static void main(String[] args) {
        int a = 17;
        int b = 5;

        System.out.println("Integer division: " + (a / b));
        System.out.println("Floating-point division: " + (a / (double)b));
    }
}


