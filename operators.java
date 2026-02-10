// it do some operation based on the operands


//arithmetic-used for mathematical calculations
class  operators{
    public static void main(String[] args) {
        
    
    int a=25;
    int b=4;
    System.out.println("addition of a and b:"+(a+b));
    System.out.println("subtraction of a and b:"+(a-b));
    System.out.println("multiplication of  a and b:"+(a*b));
    System.out.println("division of a and b:"+(a/b));
    System.out.println("modulus of a and b:"+(a%b));
    


//assignment operators 
    
     int c=10;  
     c+=5;
    System.out.println("add:"+c);
     c-=3;
     System.out.println("sub:"+c);
     c*=2;
     System.out.println("mul:"+c);
     c/=2;
     System.out.println("div:"+c);



     //relational operators-used to compare two values ,the result is true or false
       int x=20;
       int y=10;
       System.out.println("x==y:"+(x==y));
       System.out.println("x<y:"+(x<y));
       System.out.println("x>y:"+(x>y));
       System.out.println("x<=y:"+(x<=y));
       System.out.println("x>=y:"+(x>=y));
       System.out.println("x!=y:"+(x!=y));


       //logical operator-used to combine two or more conditions,the result is bool
       int d=20;
       int e=22;
       boolean f=false;
       System.out.println(d>10&&d<50);
       System.out.println(e%5==0||e%3==0);
       System.out.println(!f);

     //bitwise operator-it works on binary values(0,1)
      int w=5;
      int z=3;
      System.out.println(w&z);
      System.out.println(w|z);
      System.out.println(w<<2);
      System.out.println(z>>1);
      System.out.println(w^z);

      //post increment-it substitute first and then incremented

      int u=5;
      System.out.println(u++);
      System.out.println(u);

      //post decrement
      int v=6;
      v--;
       System.out.println(v--);
       System.out.println(v);


       //preincrement-it incremented first

       int g=3;
       System.out.println(++g);

       //predecrement

       int h=9;
       System.out.println(--h);





       
    

    }  
}    
