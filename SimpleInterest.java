/**
 * 5. **Simple Interest:** Declare variables for principal, rate, and time. Calculate simple interest.

   Formula: \\(SI = \frac{P \times T \times R}{100}\\)
 */
class SimpleInterest{
    public static void main(String[] args){
        double p = 100;
        double r = 5.5;
        double t = 1.5;
        System.out.println("Principle: " + p);
        System.out.println("Rate: " + r);
        System.out.println("Time: " + t);
        System.out.println("Simple Interest: " + (p*t*r)/100);
    }
}