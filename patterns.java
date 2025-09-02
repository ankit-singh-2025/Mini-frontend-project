public class patterns {
    public static void hollow_rect(int totrows,int totcol){
for(int i=1;i<=totrows;i++){
    for(int j=1;j<=totcol;j++){
        if(i==1 || i==totrows || j==1 || j==totcol){
            System.out.print("*");
        }else{
            System.out.print(" ");
        }
        }
        System.out.println();
    }
}
    public static void invert_pyramid(int n){
        for( int i=1; i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j<=n-i){
                    System.out.print(" ");
                }else{
                    System.out.print("*");
                }
            }System.out.println();
        }
    }
    
public static void new_pyramid( int n){
    for(int i=1;i<=n;i++){
        for( int j=1;j<=n;j++){
            if(j<=n-i+1){
                System.out.print(j);
               
            }else{
                System.out.print(" ");
            }
        }System.out.println();
    }
}
public static void floyds(int n){
    int count=1;
    for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            System.out.print(count+" ");
            count++;
        }
        System.out.println();
    }
}
public static void triangle(int n){
    for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            if((i+j)%2==0){
                System.out.print("1");
            }else{
                System.out.print("0");
            }
        }System.out.println();
    }
}
public static void butterfly(int n){
    for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            System.out.print("*");
        }
        for(int j=1;j<=2*(n-i);j++){
            System.out.print(" ");
        }
        for (int j = 1; j <= i; j++) {
            System.out.print("*");
        }
        System.out.println();
    }
    for (int i = n; i >= 1; i--) {
        for (int j = 1; j <= i; j++) {
            System.out.print("*");
        }
        for (int j = 1; j <= 2 * (n - i); j++) {
            System.out.print(" ");
        }
        for (int j = 1; j <= i; j++) {
            System.out.print("*");
        }
        System.out.println();
    }
    
}
public static void solid_rhombus(int n){
    for(int i=1;i<=n;i++){
        for(int j=1;j<=n-i;j++){
            System.out.print(" ");
        }for(int j=1;j<=n;j++){
            System.out.print("*");
        }System.out.println();
    }

}

public static void diamond(int n){
    for(int i=1;i<=n;i++){
        for(int j=1;j<=n-i;j++){
            System.out.print(" ");
        }
        for(int j=1;j<=2*i-1;j++){
            System.out.print("*");
        }System.out.println();
    }
    for (int i = n; i >= 1; i--) {
        for(int j=1;j<=n-i;j++){
            System.out.print(" ");
        }
        for(int j=1;j<=2*i-1;j++){
            System.out.print("*");
        }System.out.println();
    }
}


public static void main(String args[]){
hollow_rect(4,5);
invert_pyramid(7);
new_pyramid(5);
floyds(5);
triangle(5);
butterfly(4);
solid_rhombus(5);
diamond(5);
}
}
