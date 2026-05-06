import java.util.*;

public class CyclicSubstringMaxSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();

        String t = s + s;

        Set<Character> set = new HashSet<>();
        int left = 0, sum = 0, maxSum = 0;

        for (int right = 0; right < t.length(); right++) {
            char c = t.charAt(right);


            while (set.contains(c)) {
                char leftChar = t.charAt(left);
                set.remove(leftChar);
                sum -= (leftChar - 'a' + 1);
                left++;
            }
            set.add(c);
            sum += (c - 'a' + 1);

            while (right - left + 1 > n) {
                char leftChar = t.charAt(left);
                set.remove(leftChar);
                sum -= (leftChar - 'a' + 1);
                left++;
            }

            maxSum = Math.max(maxSum, sum);
        }

        System.out.println(maxSum);
    }
}