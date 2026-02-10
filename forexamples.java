/*looping-block of code will executed  continuously until the condition gets false
          types-for,while,dowhile*/

/*       forloop=we know where to stop/number of iteration/ we know how many times we want to repeat something

  for(initialization;condition;inc/dec){
       block of code
    }
*/   


//print 10 to 1 in reverse order
public class forexamples {
    public static void main(String[] args) {
    for( int i=10;i>=1;i--){
        System.out.println(i);
    }
    System.out.println();


//print odd num for 1 to 20
   for( int i=1;i<=20;i+=2){
    System.out.println(i);
   }
   System.out.println();


// print multiplication table of 7
  for(int i=1;i<11;i++){
    System.out.println(i+"*7="+i*7);
}
System.out.println();


//print name
for(  int i=1;i<6;i++){
  System.out.println("name:"+"Mahalakshmi");
  }
  System.out.println();


  //print cube value for 1 to 10
  for(int i=1;i<=10;i++){
    System.out.println(i+ "cube="+(i*i*i));
  }
  System.out.println();


  //print sum of 10 nums
  int add=0;
  for(int i=1;i<11;i++){
    add=add+i;
  }
    System.out.println("sum of 10 numbers is:"+add);
    System.out.println();
  

  //count numbers which is divisibl by 4 from 1 to 50
   int count=0;
   for(int i=1;i<=50;i++){
    if(i%4==0){
      count++;
    }
  }
    System.out.println("Divisible by 4 between 1 to 50 are:"+count);


  // print square num for 1 to 10
  for (int i = 0; i < 10; i++){
    System.out.println("square of"+i+"*"+i+":"+i*i);
   }
    System.out.println();

    //factorial from 1 to 8
     int fact=1;
     for(int i=1;i<=8;i++){
      fact=fact*i; 
      System.out.println("Factorial of"+i+":"+""+fact);
     }
     System.out.println();


     //sum of digits for 231

    int num=231;
    int sum=0;
    for(;num!=0;num=num/10){
       int digit=num%10;
       sum=sum+digit;
    }
    System.out.println("Sum of 231 is:"+sum);
    System.out.println();




//reverse of 432

int num1=432;
 int rev=0;
 for(;num1!=0;num1=num1/10){
  int digit=num1%10;
   rev=rev*10+digit;
 }
 System.out.println("Reverse of num1 is"+" "+rev);
 System.out.println();


 //palindrome of num

 int num2=101;
 int original =num2;
 int rev1=0;
 for(;num2!=0;num2=num2/10){
   int digit=num2%10;
   rev1=rev1*10+digit;
}
if(original==rev1){
  System.out.println("it is palindrome");
  }
  else{
  System.out.println("it is not palindrome");
  }





    

      
  
   



  }
}
        
    
    

