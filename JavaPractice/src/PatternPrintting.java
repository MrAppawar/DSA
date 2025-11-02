public class PatternPrintting {

    //Pyramid Pattern
    public static void pyramidPattern(int noOfRows){

        for(int row=1; row<=noOfRows; row++){
            for(int space=1; space<=noOfRows-row; space++){
                System.out.print(" ");
            }
            for(int star=1; star<=2*row-1; star++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pyramidPattern1(int noOfRows){
        int x= 5;
        for(int row=noOfRows; row>=1; row--){
            for(int space=1; space<=noOfRows-row; space++){
                System.out.print(" ");
            }
            for(int star=1; star<=2*row-1; star++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void xPattern(int noOfRows){
        for(int row=0; row<noOfRows; row++){
            for(int space=0; space<noOfRows; space++){
                if((row==space) || ((row+space) == (noOfRows-1))){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void rightAngleTri(int noOfRows){
        for(int row=1; row<=noOfRows; row++){
            for(int star=1; star<=2*row-1; star++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void patternO12(){
        for(int i=0; i<=4; i++){
            int num  = 0;
            for (int j=4; j>=0; j--){
                if(j<=i){
                    System.out.print(num++ +" ");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void patternABCPiramid(){
        for(int i=0; i<=4; i++){
            int alphabet  = 65;
            for (int j=4; j>=0; j--){
                if(j<=i){
                    System.out.print((char) (alphabet++)+" ");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void patternABC(){
        for(int i=0; i<=4; i++){
            int alphabet  = 65;
            for (int j=0; j<=i; j++){
//                if(j<=i){
                    System.out.print((char) (alphabet+j)+" ");
//                }else{
//                    System.out.print(" ");
//                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
//        pyramidPattern(5);
//        rightAngleTri(5);
//        System.out.println("234567890");
//        pyramidPattern1(5);
        xPattern(5);
        patternO12();
        patternABC();
        patternABCPiramid();
    }
}
