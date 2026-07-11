import java.util.HashMap;
import java.util.Map;

public class Solution {
  public static int lengthOfLongestSubstring(String s) {
    Map<Character, Integer> letters = new HashMap<>();
    int maxCounter = 0;
    int left = 0;

    for (int right = 0; right < s.length(); right++) {
      char character = s.charAt(right);
      if (letters.containsKey(character) && letters.get(character) >= left) {
        left = letters.get(character) + 1;
      }

      maxCounter = Math.max(maxCounter, right - left + 1);

      letters.put(character, right);
    }

    return maxCounter;
  }

  public static void main(String[] args) {
    String s = "avvdfc";

    System.out.println("Solution: " + lengthOfLongestSubstring(s));
  }
}
