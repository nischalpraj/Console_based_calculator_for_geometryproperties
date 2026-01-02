import java.awt.*;
import java.util.Scanner;
class shape{
    protected String shapename;
    public shape(String shapename){
        this.shapename=shapename;
    }
    double area(double a,double b,double c){
        return 0;
    }
    double perimeter(double a,double b){
        return 0;
    }
    double diagonal(double a, double b){
        return 0;
    }
    boolean isregular(double a, double b,double c){
        return false;
    }
    void display(){
        System.out.println("ShapeName:"+shapename);
    }
}
class rectangle extends shape{
    public rectangle(){
        super("Rectangle");
    }

    @Override
    double area(double l,double w,double c){
        return l*w;
    }
    double perimeter(double l,double w){
        return 2* (l+w);
    }
    double diagonal(double l,double w ){
        return Math.sqrt((l*l)+(w*w));
    }
    boolean isregular(double l,double w,double c){
        return l==w;
    }


}
class square extends rectangle{
    public square(){
        super();
        shapename="Square";
    }

    @Override
    double area(double l,double b,double c){
        return l*l;
    }
    double perimeter(double l,double b){
        return 4*l;
    }
    double diagonal(double l,double b,double c){
        return l* Math.sqrt(2);
    }
    boolean isregular(double a,double b,double c){
        return true;
    }
}
class circle extends shape{
    static final double pi=3.141;
    public circle(){
        super("Circle");
    }

    @Override
    double area(double r,double b,double c){
        return pi*r*r;
    }
    double perimeter(double r,double b){
        return 2*pi*r;
    }
    double diagonal(double r,double b){
        return 2*r;
    }
    boolean isregular(double a,double b,double c){
        return true;
    }
}
class regularpolygon extends shape{
    private int side;
    private int lenofsides;

    public regularpolygon(int side,int lenofside){
        super("regularpolygon");
        this.side=side;
        this.lenofsides=lenofside;
    }

    @Override
    double area(double side,double lenofside,double c){
        return (side*lenofside*lenofside);
    }
    double perimeter(double side,double lenofside){
        return side*lenofside;
    }
    boolean isregular(double a,double b,double c){
        return true;
    }
    void display(){
        System.out.println("Shapaename:"+shapename);
        System.out.println("Sides"+side);
        System.out.println("lengthofisde"+lenofsides);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("\n--- Shape Calculator ---");
            System.out.println("1. Rectangle");
            System.out.println("2. Square");
            System.out.println("3. Circle");
            System.out.println("4. Regular Polygon");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");
            choice=sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter length");
                    double l=sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter width");
                    double w=sc.nextDouble();
                    sc.nextLine();

                    rectangle r1 = new rectangle();
                    System.out.println(r1.shapename);
                    System.out.println("Area: "+r1.area(l,w,0));
                    System.out.println("Perimeter: "+r1.perimeter(l,w));
                    System.out.println("Diagonal: "+r1.diagonal(l,w));
                    System.out.println("Isregular?"+r1.isregular(l,w,0));
                    break;

                case 2:
                    System.out.println("Enter lenght");
                    double len=sc.nextInt();
                    sc.nextLine();

                    square s1=new square();
                    System.out.println(s1.shapename);
                    System.out.println("Area: "+s1.area(len,0,0));
                    System.out.println("Perimeter: "+s1.perimeter(len,0));
                    System.out.println("Diagonal: "+s1.diagonal(len,0,0));
                    System.out.println("Ise=regular?"+s1.isregular(len,0,0));
                    break;

                case 3:
                    System.out.println("Enter radius");
                    double r=sc.nextDouble();
                    sc.nextLine();

                    circle c1=new circle();
                    System.out.println(c1.shapename);
                    System.out.println("Area: "+c1.area(r,0,0));
                    System.out.println("Circumference: "+c1.perimeter(r,0));
                    System.out.println("Diameter: "+c1.diagonal(r,0));
                    System.out.println("isregular?"+c1.isregular(r,0,0));
                    break;

                case 4:
                    System.out.println("Enter no of side");
                    int side=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter length of side");
                    int lenofside=sc.nextInt();
                    sc.nextLine();

                    regularpolygon rp1=new regularpolygon(side,lenofside);
                    System.out.println(rp1.shapename);
                    System.out.println("Area: "+rp1.area(side,lenofside,0));
                    System.out.println("Perimeter: "+rp1.perimeter(side,lenofside));
                    System.out.println("isregular?"+rp1.isregular(side,lenofside,0));
                    break;

                case 5:
                    System.out.println("Exitinggg.....");
                    break;

                default:
                    System.out.println("Wrong choice");
            }
        }while(choice!=5);
    }
}

