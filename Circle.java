public class Circle {
    private double radius = 1.0;
    private String color = "red";
    public static final double pi = Math.PI;

    public Circle(){}
    public Circle(double radius){
        this.radius = radius;
    }
    private double getRadius(){
        return radius;
    }
    protected double getArea(){
        return Math.pow(radius,2)*pi;
    }
}
