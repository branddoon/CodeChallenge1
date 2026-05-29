
public final class PangramChecker {

  private PangramChecker() { /* no instances */ }

  private static final int ALL_LETTERS_MASK = (1 << 26) - 1;

  private static final String FULL_ALPHABET = "abcdefghijklmnopqrstuvwxyz";

  public static String getMissingLetters(String sentence) {
    if (sentence == null || sentence.isEmpty()) {
      return FULL_ALPHABET;
    }
    int seen = 0;
    final int length = sentence.length();
    for (int i = 0; i < length; i++) {
      int character = sentence.charAt(i) | (1 << 5);
      if (character >= 'a' && character <= 'z') {
        seen |= 1 << (character - 'a');
        if (seen == ALL_LETTERS_MASK) {
          return "";
        }
      }
    }

    final int missing = ~seen & ALL_LETTERS_MASK;
    final StringBuilder out = new StringBuilder(Integer.bitCount(missing));
    for (int i = 0; i < 26; i++) {
      if ((missing & (1 << i)) != 0) {
        out.append((char) ('a' + i));
      }
    }
    return out.toString();
  }

  public static void main(String[] args) {
    String[][] cases = {
    {"A quick brown fox jumps over the lazy dog", ""},
    {"A slow yellow fox crawls under the proactive dog", "bjkmqz"},
    {"Lions, and tigers, and bears, oh my!", "cfjkpquvwxz"},
    {"", "abcdefghijklmnopqrstuvwxyz"},
    };
    for (String[] c : cases) {
      String got = getMissingLetters(c[0]);
      System.out.printf("%-50s -> \"%s\"  %s%n",
      "\"" + c[0] + "\"", got, got.equals(c[1]) ? "OK" : "FAIL (expected " + c[1] + ")");
    }
  }
}
