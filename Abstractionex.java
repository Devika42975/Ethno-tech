abstract class Vehicle{
public void start(){
System.out.println("starting car");
}
abstract public void wheels();
}
 class Car extends Vehicle{
@Override
public void wheels(){
System.out.println("a car has four wheels");
}
}
public class Abstractionex
{
public static void main(String args[])
{
Car c=new Car();
c.wheels();
}
}