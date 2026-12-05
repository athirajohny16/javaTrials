
import java.util.Arrays;

public class DecodeWays {

    public static  void main(String args[]){
        String input = "226";
        System.out.println("total number of decodings : "+ numDecodings(input));
    }

    public static int numDecodings(String s){
        int n = s.length();
         System.out.println("length of the string: "+n);

        if(n==0 || s.charAt(0)=='0'){
            return 0;
        }

        int dp[] = new int[n+1];
        dp[0] =1;
        dp[1] = 1;

        for(int i=2; i<=n ;i++){
            System.out.println("i:"+i);
     
            //single digit
            if(s.charAt(i-1) != '0'){
                dp[i] = dp[i] + dp[i-1];
                 System.out.println("dp -> "+Arrays.toString(dp));
            }
            System.out.println("dp -> "+Arrays.toString(dp));

            int twoDigit = Integer.parseInt(
                s.substring(i - 2, i)
            );
            System.out.println("twoDigit:"+twoDigit);
             if (twoDigit >= 10 && twoDigit <= 26) {
                dp[i] = dp[i] +dp[i - 2];
                System.out.println("dp -> "+Arrays.toString(dp));
            }
        }
        System.out.println("dp -> "+Arrays.toString(dp));

        return dp[n];

        }
    }
