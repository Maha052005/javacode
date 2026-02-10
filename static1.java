/* in static there is no need to create object  ||static returntype methodname||, we can call by methodname or  clsname.methodname
   } */


class static1{ //static1 is the cls name
   public static void staticexample(){  //staticexample is the methodname
    System.out.println("this is static method");
  }
  //print numbers from 1 to 20
   public static void numbers(){
    for(int i=0;i<=20;i++){
        System.out.println(i);
    }
    System.out.println();
   }
  


   //print square numbers
   public static void square(int i){
     System.out.println(i*i);
   System.out.println();
   }


//passing parameter
   public static void display( int a){
    System.out.println(a);

   }
   
   public static void main(String[] args) {
      static1. staticexample(); 
      numbers(); 
       square(5);
       display(10);


    





   }
}
