/*while loop is used when we dont know in advance how many times the loop will run  
     while(condition){
         block of code to be executed
     }         */


//print numbers from 1to 5
public class while1 {
    public static void main(String[] args) {
     int a=1;
     while(a<6){
        System.out.println(a);
        a++;
     }
     System.out.println();


 

//print even nums from 1 to 10
  int b=2;
while(b<=10){
    System.out.println("The even numbers are:"+b);
    b=b+2;
}
   System.out.println();


//reverse a number 123

int c=123;
int rev=0;
while(c!=0){
    int digit=c%10;
    rev=rev*10+digit;
    c=c/10;
}
   System.out.println("Reverse:"+rev); 
   System.out.println(" ");


//sum of digitits for 567
    int d=567;
    int sum=0;
    while(d!=0){
        int digit=d%10;
        d=d/10;
        sum=sum+digit;
    }
      System.out.println(sum);
      System.out.println("");


// print add numbers from 1 to 20

    int e=1;
    while(e<=20){
    System.out.println("odd numbers are:"+e);
    e+=2; //e=e+2
    }
    System.out.println("");


//print multiplication table

int f=1;
while(f<=10){
    System.out.println(f+"*9="+f*9);
    f++;
}
System.out.println("");



//check number is palindrome or not

int g=10101;
int original=g;
int rev1=0;
while(g!=0){
    int digit=g%10;
    rev1=rev1*10+digit;
    g=g/10;
}
if(rev==original){
    System.out.println("10101 is palindrome");
} 
else{
    System.out.println("10101 is not palindrome");
}
System.out.println("");


//count number of digits in a number

  int h=1234;
   int count=0;
   while(h!=0){
    h=h/10;
    count++;
   }
  System.out.println(count);
    


       
    }
}

