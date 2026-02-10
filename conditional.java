//control statement-control the flow of execution of a program
//types-conditional,looping,jump
//conditional or decision making-used to make decision based on conditions,if,else if,else if lader,switch



//syntax of if-used when we want to execute a block of code only if a condition is true
  //      if(Condition){
  //           block of code
 //          }
     
public class conditional {
    public static void main(String[] args) {
        int age=24;
        if(age>=18){
        System.out.println("you are eligible for vote");
      }




// if else-used when we have two results
//      if(condition){
//            block of code
//        }
//      else{
//      }


int x=20;
if(x%2==0){
    System.out.println("x is even number");
}
else{
    System.out.println("x is odd number");
}



//else-if ladder-used to check multiple conditions

//  if(condition1){
//      block of code
//  }
//  else if (condition2){
//      block of code
//  }
//  else if(condition3){
//     block of code
//  }
//  else{
//  block of code
//  }



int mark=70;
if(mark>=80){
    System.out.println("Grade A");
}
else if(mark>=55){
    System.out.println("Grade B");
}
else if(mark>=35){
    System.out.println("Grade c");
}
else{
    System.out.println("Fail");
}


//Nested if=one if statement is written in  inside  another if statement
//   if(condition){
//      if(condition2){
//         block of code
//       }
//      else(condition2){
//         block of code 
//        }
//     }
//   else{
//      block of code
//    }




int salary=30000;
int creditscore=720; 
if(salary>=30000){
      if(creditscore>750){
          System.out.println("you are eligible to loan");
      }
      else{
          System.out.println("Requirement is not met");
      }
    }
    
else{
    System.out.println("your salary is not enough");
    }
   



//example questions
// 1.write a program for a given number n,
// i)if the number is inclusive of 2 and 10 and if it is even then print the n value 
// ii)if the n value is inclusive of 10 to 21 and if it is odd,then print odd
// iii) if the n is between inclusive of 21 ,then print helloworld
// iv) potherwise print invalid

int n=19;
if(n<=2&&n<=10&&n%2==0){
    System.out.println(n);
}
else if(n>=10&&n<=21&&n%2!=0){
    System.out.println("odd");
}
else if(n>=21){
    System.out.println("Hello world");
}
else{
    System.out.println("Invalid");
}


// 2.write a program for 3 inputs a,b,c
// i)if all the inputs are equal to 2 ,print 10
// ii)if a=b and b=c and c!=a,print 2
// iii)if a=2 and b=2 and c!=2 ,print 5
// iv)otherwise print 0


int a=10;
int b=3;
int c=2;
if(a==2&&b==2&&c==2){
    System.out.println("10");
}
else if(a==b&&b==c&&c!=a){
    System.out.println("2");
}
else if(a==2&&b==2&&c!=2){
    System.out.println("5");
}
else{
    System.out.println("0");
}

  }
}
