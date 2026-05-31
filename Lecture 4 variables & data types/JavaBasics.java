import java.util.*;

// boilerplate code

public class JavaBasics {
  public static void main(String args[]){
    System.out.print("hello Ganesh");
    System.out.print("hello Ganesh");
    System.out.print("hello Ganesh");

    // or,
    System.out.println("hello world");
    System.out.println("hello world");
    System.out.println("hello world");

    // or, 
    System.out.print("hello Ganesh\n");
    System.out.print("hello Ganesh\n");
    System.out.print("hello Ganesh\n");

    // Print Pattern
    System.out.println("****");
    System.out.println("***");
    System.out.println("**");
    System.out.println("*");

    // variables in java
    int a = 10;
    int b = 5;
    System.out.println(a);
    System.out.println(b);

    // changing value of variable
    a = 40;
    System.out.println(a);

    // Data Types In Java
    byte c = 8;
    System.out.println(c);
    char ch = 'a';
    System.out.println(ch);
    boolean var = false;
    float price = 10.4f;
    int number = 34;
    // long  > uset to store large int number
    // double  > used to srtore large number of floating value
    short n = 240;


  // sum of e and f
  int e = 10;
  int f = 20;
  int sum = e+f;
  System.out.println(sum);

  // Input in java
  Scanner sc = new Scanner(System.in);
  // String input = sc.next();
  // System.out.println(input);

  // String name = sc.nextLine();
  // System.out.println(name);

  // int number = sc.nextInt();
  // System.out.println(number);

  // float price = sc.nextFloat();
  // System.out.println(price);

  // float price = sc.nextBoolean();
  // System.out.println(price);

  // int number = sc.nextLong();
  // System.out.println(number);

  //Sum of x & y.
  int x = sc.nextInt();
  int y = sc.nextInt();
  int add = x + y;
  System.out.println(add);

  //product of  of m & p.
  int m = sc.nextInt();
  int p = sc.nextInt();
  int product = m * p;
  System.out.println(product);

  // Area of circcle
  float rad = sc.nextFloat();
  float area = 3.14f * rad * rad;
  System.out.println(area);

  //type Conversion
  int q = 25;
  long g = q;
  System.out.println(g);

  // Type Casting
  float s = 25.12f;
  int t = (int) s;
  System.out.println(t);
  }
}