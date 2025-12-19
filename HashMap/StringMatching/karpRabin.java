package HashMap.StringMatching;

class Main {
    public static void main(String[] args) {
        String a = "aaaab";
        String b = "aab";
        int m = b.length();
        int hash_p = b.hashCode();

        for (int i = 0; i < a.length() - m + 1; i++) {
            int curr_hash = a.substring(i, i + m).hashCode();

            if (hash_p == curr_hash) {
                boolean isMatched = check(a.substring(i, i + m), b);
                if (isMatched) {
                    System.out.println("matched at " + i);
                    break;
                } else
                    continue;
            }
        }
    }

    private static boolean check(String t, String p) {
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) != p.charAt(i))
                return false;
        }

        return true;
    }
}