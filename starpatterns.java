/*outer loops-control rows
inner loop-control column*/
public class starpatterns {
    //square pattern
    public static void main(String[] args) {
        for(int i=1;i<4;i++){
            for(int j=0;j<4;j++) {
                System.out.print("*"+" ");
            }
            System.out.println();
    }
    System.out.println();

//right triangle pattern
for(int i=1;i<6;i++){
    for( int j=1;j<=i;j++){
        System.out.print("*"+" ");
    }
    System.out.println();
}
System.out.println();

//inverted right triangle
for(int i=5;i>=1;i--){
     for(int j=1;j<=i;j++){
        System.out.print("*"+" ");
    }
    System.out.println();
}
System.out.println();

//pyramid pattern
for(int i=1;i<=5;i++){
    for(int k=5-i;k>0;k--){
        System.out.print(" ");
    }
for(int j=1;j<=i;j++){
    System.out.print("*"+" ");
}
 System.out.println();
}



    }
}

