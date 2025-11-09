public class PatternPrinting {
    public static void main(String[] args) {

//        printSquarePattern(3);
//        printRectPattern(3,5);
//        printNumPattern(6);
//        printLettersPattern(5);
//        printTrianglesPattern(5);
//        printNumLettersPattern(5);
//        printUltaTriPattern(3);
//        printSpecialTriPattern(4);
//        specialPlusTri(5);
//        triangleCross(3);
//        binaryPatter(5);
//        numberPyramiPallimdrome(4);
        starBridge(9);

    }

    private static void starBridge(int n) {
        for (int i = 1; i <=2*n -1  ; i++) {
            System.out.print("*"+ " ");
        }
        System.out.println();
        for (int i = 1; i <n ; i++) {

            for (int j = 1; j <=n-i ; j++) {
                System.out.print("*"+" ");
            }
            for (int j = 1; j <=2*i -1 ; j++) {
                System.out.print(" "+" ");
            }
            for (int j = 1; j <=n-i ; j++) {
                System.out.print("*"+" ");
            }
            System.out.println();

        }


    }

    private static void numberPyramiPallimdrome(int n) {
        for (int i = 1; i <=n ; i++) {
                for (int k = 1; k <=n-i ; k++) {
                    System.out.print(" "+ " ");
                }
                for (int k = 1; k <=i ; k++) {
                    System.out.print(k + " ");
                }
                for (int k = (i-1); k >=1 ; k--) {
                    System.out.print(k+" ");

                }
//            for (int j = 1; j <=2*i -1  ; j++) {
//            }
            System.out.println();
        }
    }

    static void binaryPatter(int n) {
        int a = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                    System.out.print(a + " ");

                if (a == 1) {
                    --a;
                } else {
                    ++a;
                }
            }
            System.out.println();
        }
    }


    static void triangleCross(int n) {
         int a = 1;
         for (int i = 1; i <= n; i++) {
             for (int j = 1; j <= n; j++) {

                 if (i == j || i+j == n+1) {
                     System.out.print("*" + " ");
                 } else {
                     System.out.print(" " + " ");
                 }
             }
             System.out.println();
         }
     }


    static void specialPlusTri(int n){
        int a = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if(i == (n/2) + 1 || j == (n/2) + 1 ){
                    System.out.print("*" + " ");
                }else {
                    System.out.print(" " + " ");
                }
            }
            System.out.println();
        }
    }
    static void printSpecialTriPattern(int n){
        int a = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
//                    System.out.print(2*j - 1 +" ");
                    System.out.print(a +" ");
                    a++;
            }
            System.out.println();
        }
    }


    static void printUltaTriPattern(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= ((n +1) - i); j++) {
//                System.out.print("* ");
                System.out.print((char) (64 + i)+" ");
//                System.out.print(j+" ");
            }
            System.out.println();
        }
    }



    static void printNumLettersPattern(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print((i % 2 != 0) ? (j + " ") : ((char)(j + 64) + " "));

//                if(i % 2 != 0)
//                    System.out.print(j +" ");
//                else
//                    System.out.print((char) (j + 64) + " ");
            }
            System.out.println();
        }
    }

    static void printTrianglesPattern(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
//                Star
//                System.out.print("* ");

//                number
//                System.out.print(j + " ");

//                Alpha
//                System.out.print((char) (j+96) + " ");

//                System.out.print(i + " ");



            }

            System.out.println();
        }
    }
    static void printLettersPattern(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print((char)(i+ 64 )+" ");
//                System.out.print(i+ " ");
            }
            System.out.println();
        }
    }

    static void printNumPattern(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
//                System.out.print(j+ " ");
                System.out.print(i+ " ");
            }
            System.out.println();
        }


    }

     static void printRectPattern(int n, int m){
        String s = "* ".repeat(m);
         for (int i = 0; i < n; i++) {
             System.out.println();
         }

//        for (int i = 0;; i < n; i++) {
//            for (int j = 0; j < 5; j++) {
//                System.out.print("* ");
//            }
//                System.out.println();
//        }

//         for (int i = 0; i < n * m; i++) {
//             System.out.print("* ");
//             if((i+1)%m == 0){
//                 System.out.println();
//             }

//         }
    }
    static void printSquarePattern(int n){
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < n; j++) {
//                System.out.print("* ");
//            }
//                System.out.println();
//        }

        for (int i = 0; i < n * n; i++) {
            System.out.print("* ");
            if((i + 1) % n == 0)
                System.out.println();
        }
    }
}
