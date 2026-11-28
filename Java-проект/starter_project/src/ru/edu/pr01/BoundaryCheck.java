package ru.edu.pr01;
public class BoundaryCheck {
    private static int count = 0;
    private static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS: " + name); count++;
    }
    public static void main(String[] args) {
        check(Math.abs(OrderCalculator.calculateTotal(10,1000,10,20)-10800)<0.001,"typical");
        check(OrderCalculator.isValid(1,0.01,0),"lower bound");
        check(OrderCalculator.isValid(10000,5000000,30),"upper bound");
        check(!OrderCalculator.isValid(0,1000,10),"zero quantity");
        check(!OrderCalculator.isValid(10001,1000,10),"quantity overflow");
        check(!OrderCalculator.isValid(5,-20,5),"negative price");
        check(!OrderCalculator.isValid(3,999.99,35),"discount overflow");
        check(!OrderCalculator.isValid(1,Double.NaN,0),"NaN");
        check(!OrderCalculator.isValid(1,100,-1),"negative discount");
        check(OrderCalculator.processingFee(34.99)==5,"below free threshold");
        check(OrderCalculator.processingFee(35)==0,"at free threshold");
        check(OrderCalculator.processingFee(35.01)==0,"above free threshold");
        check(Math.abs(OrderCalculator.calculateTotal(1,30,0,20)-41)<0.001,"paid processing");
        check(Math.abs(OrderCalculator.calculateTotal(1,35,0,20)-42)<0.001,"free processing");
        check(Math.abs(OrderCalculator.calculateTotal(1,40,20,20)-43.4)<0.001,"threshold after discount");
        System.out.println("Passed: " + count);
    }
}
