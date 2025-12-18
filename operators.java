public class Main {
    public static void main(String[] args) {
      //unary operator
      int a=10;
      int b=20;
      //logical operator
      int c=10;
      int d= -5;
      boolean e=true;
      boolean f=false;
      System.out.println(a);
      System.out.println(-b);
      System.out.println(a++);
      System.out.println(++b);
      System.out.println(a--);
      System.out.println(--b);
      System.out.println(~c);
      System.out.println(~d);
      System.out.println(!e);
      System.out.println(!f);
      //arithmetic operator
      System.out.println(a+b);
      System.out.println(a-b);
      System.out.println(a*b);
      System.out.println(a/b);
      System.out.println(a%b);
      //relational operator
      System.out.println("a<b"+(a<b));
      System.out.println("a>b"+(a>b));
      System.out.println("a>=b"+(a>=b));
      System.out.println("a<=b"+(a<=b));
      System.out.println("a=b"+(a=b));
      System.out.println("a!=b"+(a!=b));
      //assignment operator
      int g=10;
      g+=3;
      System.out.println(g);
      g-=2;
      System.out.println(g);
      g*=5;
      System.out.println(g);
      g/=9;
      System.out.println(g);
      g%=6;
      System.out.println(g);
      //shift operator
      System.out.println(20<<4);
      System.out.println(10<<2);
      System.out.println(10>>2);
      System.out.println(20>>4);
      //bitwise operator
      System.out.println("The value of a | b is: " + (a | b));
      System.out.println("The value of a & b is: " + (a & b));
      System.out.println("The value of a ^ b is: " + (a ^ b));
      System.out.println("The value of ~a is: " + (~a));
      //ternary operator
      int min=(a<b)?a:b;    
      System.out.println(min); 
      int max = (a > b) ?  (a > c ? a : c) : (b > c ? b : c);  
      System.out.println("The maximum between the three numbers " + a + ", " + b + ", " + c + " " + "is: " + max ); 
      }
  }