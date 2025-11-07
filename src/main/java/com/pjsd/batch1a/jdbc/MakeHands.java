package com.pjsd.batch1a.jdbc;

import java.util.*;

public class MakeHands {

    static class Card {
        int value, suit;
        Card(int v, int s) { value = v; suit = s; }
    }

    static int getValue(String s) {
        switch (s) {
            case "A": return 1;
            case "J": return 11;
            case "Q": return 12;
            case "K": return 13;
            default:  return Integer.parseInt(s);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        List<Card> p1List = new ArrayList<>();
        List<Card> p2List = new ArrayList<>();

        for(int i = 0; i < N; i++) {
            String c1 = sc.next();
            int s1 = sc.nextInt();
            String c2 = sc.next();
            int s2 = sc.nextInt();
            p1List.add(new Card(getValue(c1), s1));
            p2List.add(new Card(getValue(c2), s2));
        }

        // Suit priority (highest → lowest)
        int[] pr = new int[5];
        for(int i = 0; i < 4; i++) {
            int s = sc.nextInt();
            pr[s] = 4 - i;
        }

        // ✅ Initial rearrangement (IMPORTANT!)
        Comparator<Card> cmp = (a,b) -> {
            if(a.value != b.value) return a.value - b.value;
            return pr[a.suit] - pr[b.suit]; // lower priority first
        };

        Collections.sort(p1List, cmp);
        Collections.sort(p2List, cmp);

        Queue<Card> p1 = new LinkedList<>(p1List);
        Queue<Card> p2 = new LinkedList<>(p2List);

        List<Card> hand = new ArrayList<>();
        boolean turnP1 = true; // Vaishnavi starts

        while(!(p1.isEmpty() && p2.isEmpty())) {

            if(turnP1 && p1.isEmpty()) break;
            if(!turnP1 && p2.isEmpty()) break;

            Card drawn = turnP1 ? p1.poll() : p2.poll();

            if(hand.isEmpty()) {
                hand.add(drawn);
                turnP1 = !turnP1;
                continue;
            }

            Card top = hand.get(hand.size()-1);

            if(drawn.value == top.value) {
                if(pr[drawn.suit] > pr[top.suit]) { // higher priority wins
                    hand.add(drawn);
                    List<Card> won = new ArrayList<>(hand);

                    Collections.sort(won, cmp);

                    if(turnP1) for(Card c : won) p1.add(c);
                    else       for(Card c : won) p2.add(c);

                    hand.clear(); // winner continues

                } else {
                    hand.add(drawn);
                    turnP1 = !turnP1;
                }

            } else {
                hand.add(drawn);
                turnP1 = !turnP1;
            }
        }

        if(p1.isEmpty() && p2.isEmpty()) {
            System.out.println("TIE");
        } else if(p2.isEmpty()) {
            System.out.println("WINNER");
        } else {
            System.out.println("LOSER");
        }
    }
}
