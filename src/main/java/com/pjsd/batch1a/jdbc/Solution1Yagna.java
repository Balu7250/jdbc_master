package com.pjsd.batch1a.jdbc;

import java.util.*;

public class Solution1Yagna {

    private static String readNonEmpty(Scanner sc) {
        String s;
        do {
            if (!sc.hasNextLine()) return "";
            s = sc.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = Integer.parseInt(readNonEmpty(sc)); // read N

        readNonEmpty(sc); // skip "shuffled"
        String[] shuffled = new String[N];
        for (int i = 0; i < N; i++) {
            shuffled[i] = readNonEmpty(sc);
        }

        readNonEmpty(sc); // skip "original"
        String[] original = new String[N];
        for (int i = 0; i < N; i++) {
            original[i] = readNonEmpty(sc);
        }

        // Map: instruction → index in shuffled
        Map<String, Integer> posInShuffled = new HashMap<>();
        for (int i = 0; i < N; i++) {
            posInShuffled.put(shuffled[i], i);
        }

        int operations = 0;

        // Count how many times order "breaks"
        for (int i = 0; i < N - 1; i++) {
            int current = posInShuffled.get(original[i]);
            int next = posInShuffled.get(original[i + 1]);

            if (next < current) { // order breaks → one extra block
                operations++;
            }
        }

        System.out.println(operations);
    }
}
