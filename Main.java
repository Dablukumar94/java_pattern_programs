public class Main{

    public void sqare_hollo(int n){
        int row = n;
        int col = n;

        for (int i=1; i<=row; i++){
            for (int j=1; j<=col; j++){
                if (i==1 || j==1 || i==row || j==col){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println("");
        }
    }

    public void number_trangular(int num){
        for (int i=1; i<=num; i++){
            for (int s=num-1; s>=i; s--){
                System.out.print(" ");
            }

            for (int j=1; j<=i; j++){
                System.out.print(i+" ");
            }
            System.out.println("");
        }
    }

    public void number_paramid(int num){
        for (int i=1; i<=num; i++){
            for (int j=1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println("");
        }
    }

    public void reverse_paramid(int num){
        for (int i=num; i>=1; i--){
            for (int j=1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println("");
        }
    }

    public void zero_one_trangle(int n){
        for (int i=1; i<=n; i++){
            for (int j=1; j<=i; j++){
                if ((i+j)% 2== 0){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println("");
        }
    }

    public void changing_paramid(int num){
        int n = 1;
        for (int i=1; i<=num; i++){
            for(int j=1; j<=i; j++){
                System.out.print(n+" ");
                n += 1;
            }
            System.out.println("");
        }
    }

    public void palindrome_trangle(int num){
        for (int i=1; i<=num; i++){
            for (int s=i; s<num; s++){
                System.out.print("  ");
            }

            for (int j=i; j>=1; j--){
                System.out.print(j+" ");
            }
            for (int k=2; k<=i; k++){
                System.out.print(k+" ");
            }
            System.out.println("");
        }
    }

    public void rhombus(int num){
        for (int i=1; i<=num; i++){
            for (int j=1; j<=i; j++){
                System.out.print(" ");
            }
            for (int j=1; j<=num; j++){
                System.out.print("* ");
            }
            System.out.println("");
        }
    }

    public void diamond(int num){
        for (int i=1; i<=num; i++){
            for (int s=i; s<num; s++){
                System.out.print("  ");
            }
            for (int j=1; j<=(2*i)-1; j++){
                System.out.print("* ");
            }
            System.out.println("");
        }
    }

    public void butterfly_star(int num){
        for (int i=1; i<=num; i++){
            for (int j=1; j<= 2 * num; j++){
                if (j > i && j <= 2 * num - i) {
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
            }
            System.out.println("");
        }

        for (int i=num-1; i>=1; i--){
            for (int j=1; j<= 2 * num; j++){
                if (j > i && j <= 2 * num - i) {
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
            }
            System.out.println("");
        }
    }

    public void k_pattern(int num){
        for (int i=1; i<=num; i++){
            for (int j=num; j>=i; j--){
                System.out.print("*");
            }
            System.out.println("");

        }

        for (int i=2; i<=num; i++){
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    public void mirror_image_triangle(int num){
        for (int i=1; i<=num; i++){
            for (int s=1; s<i; s++){
                System.out.print(" ");
            }
            for (int j=i; j<=num; j++){
                System.out.print(j+" ");
            }
            System.out.println("");
        }

        for (int i=num-1; i>=1; i--){
            for (int s=1; s<i; s++){
                System.out.print(" ");
            }

            for (int j=i; j<=num; j++){
                System.out.print(j+" ");
            }
            System.out.println("");
        }
    }

    public void hollow_triangle(int num){
        for (int i=1; i<=num; i++){
            for (int s=num; s>i; s--){
                System.out.print(" ");
            }
            int l = (2*i)-1;
            for (int j=1; j<=l; j++){
                if (j==1 || i==num || j==l) {
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public void reverse_hollow_triangle(int num){
        for (int i=num; i>=1; i--){
            for (int s=i; s<num; s++){
                System.out.print(" ");
            }
            int l = (2*i)-1;
            for (int j=1; j<=l; j++){
                if (i==num || j==1 || j==l){
                    System.out.print(j);
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public void hollow_diamond_dyramid(int num){
        for (int i=1; i<=num; i++){
            for (int s=num; s>i; s--){
                System.out.print(" ");
            }

            int l = (2*i)-1;
            for (int j=1; j<=l; j++){
                if (j==1 || j==l){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        for (int i=num-1; i>=1; i--){
            for (int s=num; s>i; s--){
                System.out.print(" ");
            }

            int l = (2*i)-1;
            for (int j=1; j<=l; j++){
                if (j==1 || j==l){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public void hollow_hourglass_pattern(int num){
        for (int i=num; i>=1; i--){
            for (int s=num; s>i; s--){
                System.out.print(" ");
            }
            int l = 2*i-1;
            for (int j=1; j<=l; j++){
                if (i==num || j==1 || j==l){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        for (int i=2; i<=num; i++){
            for (int s=num; s>i; s--){
                System.out.print(" ");
            }
            int l = 2*i-1;
            for (int j=1; j<=l; j++){
                if (i==num || j==1 || j==l){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public void pascal_triangle(int num){
        for (int i=1; i<=num; i++){
            for (int s=num; s>i; s--){
                System.out.print(" ");
            }
            int k = 1;
            for (int j=1; j<=i; j++){
                System.out.print(k+" ");
                k = k*(i-j)/j;
            }

            System.out.println();
        }
    }

    public static void main(String[] args){
        Main obj = new Main();
        // obj.sqare_hollo(5);
        // obj.number_trangular(5);
        // obj.number_paramid(5);
        // obj.reverse_paramid(5);
        // obj.changing_paramid(5);
        // obj.zero_one_trangle(5);
        // obj.palindrome_trangle(5);
        // obj.rhombus(5);
        // obj.diamond(5);
        // obj.butterfly_star(5);
        // obj.k_pattern(5);
        // obj.mirror_image_triangle(5);
        // obj.hollow_triangle(5);
        // obj.reverse_hollow_triangle(5);
        // obj.hollow_diamond_dyramid(5);
        // obj.hollow_hourglass_pattern(5);
        obj.pascal_triangle(5);
    }
}