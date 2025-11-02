package gfg;

public class StringGFG {

    public static String multiply(String num1, String num2) {
        int n1 = num1.length();
        int n2 = num2.length();
        StringBuilder sb = new StringBuilder();
        int[] productDigit = new int[n1 + n2];
        for (int i = n1 - 1; i >= 0; i--) {
            for (int j = n2 - 1; j >= 0; j--) {
                int multiplication = (num1.charAt(i)-'0') * (num2.charAt(j)-'0');
                int sum = multiplication + productDigit[i+j+1];
                productDigit[i+j] += sum/10;
                productDigit[i+j+1] = sum%10;
            }
        }
        for (final int p : productDigit)
            if (p > 0 || sb.length() > 0)
                sb.append(p);

        return sb.length() == 0 ? "0" : sb.toString();
    }
    //count String with consecutive's 1's
    public static int countOf1(int no){

        return 0;
    }

    public static void main(String[] args) {
        System.out.println(multiply("123","456"));
    }
}
