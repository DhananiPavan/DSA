

class Solution {
    public String mostCommonWord(String p, String[] banned) {
        StringBuilder str = new StringBuilder();
        StringBuilder max = new StringBuilder();
        int m = 0;

        HashMap<String, Integer> map = new HashMap<>();

        for (String s : banned) {
            map.put(s.toLowerCase(), -1);
        }

        for (char c : p.toCharArray()) {
            if (Character.isLetter(c)) {
                str.append(Character.toLowerCase(c));
            } else {
                if (str.length() != 0) {
                    String ne = str.toString();

                    if (map.containsKey(ne) && map.get(ne) != -1) {
                        map.put(ne, map.get(ne) + 1);

                        int get = map.get(ne);

                        if (m < get) {
                            m = get;
                            max = new StringBuilder(ne);
                        }
                    } else {
                        if (!map.containsKey(ne)) {
                            map.put(ne, 1);

                            int get = map.get(ne);

                            if (m < get) {
                                m = get;
                                max = new StringBuilder(ne);
                            }
                        }
                    }

                    str.setLength(0);
                }
            }
        }

        // Process the last word if the paragraph doesn't end with punctuation.
        if (str.length() != 0) {
            String ne = str.toString();

            if (map.containsKey(ne) && map.get(ne) != -1) {
                map.put(ne, map.get(ne) + 1);
                int get = map.get(ne);

                if (m < get) {
                    m = get;
                    max = new StringBuilder(ne);
                }
            } else if (!map.containsKey(ne)) {
                map.put(ne, 1);
                int get = map.get(ne);

                if (m < get) {
                    m = get;
                    max = new StringBuilder(ne);
                }
            }
        }

        return max.toString();
    }
}