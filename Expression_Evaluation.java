/**
 * 31\. **Expression Evaluation:** Predict the output before executing the following code.

```
int a = 10, b = 5, c = 2;

int result = a + b * c;
System.out.println(result);

result = (a + b) * c;
System.out.println(result);

result = a / b + c * 3;
System.out.println(result);
```
 */
class Expression_Evaluation{
    public static void main(String [] args){
        int a = 10, b = 5, c = 2;

        int result = a + b * c;
        System.out.println(result);

        result = (a + b) * c;
        System.out.println(result);

        result = a / b + c * 3;
        System.out.println(result);

    }
}