//. **Temperature Conversion:** Store temperature in Celsius and convert it into Fahrenheit.

 //  Formula: \\(F = (C \times 9/5) + 32\\)
class Temperature_Conversion{
    public static void main(String[] args){
        double celcius = 25;
        double farenheit = (celcius  * 9 /5) +32;
        System.out.println("Temperature in Celsius: " + celcius);
        System.out.println("Temperature in Fahrenheit: " + farenheit);
        
    }
}