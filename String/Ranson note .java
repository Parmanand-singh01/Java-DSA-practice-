class Solution {
    public boolean canConstruct(String r, String m) {
        char[] magazineChars = m.toCharArray();
        for (int i = 0; i < r.length(); i++) {
            char target = r.charAt(i);
            boolean found = false;
            for (int j = 0; j < magazineChars.length; j++) {
                if (magazineChars[j] == target) {
                    magazineChars[j] = '#';
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }
}
