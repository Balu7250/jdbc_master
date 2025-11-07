package com.pjsd.batch1a.jdbc;

import java.util.*;

public class UnoGameSolution {

    static class DSU {
        int[] parent;
        DSU(int n){
            parent = new int[n];
            for(int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x){
            if(parent[x] == x) return x;
            return parent[x] = find(parent[x]);
        }
        void union(int a, int b){
            a = find(a);
            b = find(b);
            if(a != b) parent[b] = a;
        }
    }

    static int bestCount = 0;
    static int limit;
    static List<Integer> groupWeight = new ArrayList<>();
    static List<Integer> groupSize = new ArrayList<>();
    static boolean[][] conflict;

    static void solve(int index, int currentSkill, int currentCount, boolean[] used, int totalGroups){
        if(currentSkill > limit) return;
        bestCount = Math.max(bestCount, currentCount);
        if(index == totalGroups) return;

        // Option 1: Skip this group
        solve(index + 1, currentSkill, currentCount, used, totalGroups);

        // Option 2: Try to include this group
        for(int j = 0; j < totalGroups; j++){
            if(used[j] && conflict[index][j]) return; // conflict → can't choose
        }

        used[index] = true;
        solve(index + 1,
                currentSkill + groupWeight.get(index),
                currentCount + groupSize.get(index),
                used,
                totalGroups);
        used[index] = false;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String[] names = new String[n];
        Map<String, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            names[i] = sc.next();
            map.put(names[i], i);
        }

        int[] skill = new int[n];
        for(int i = 0; i < n; i++){
            skill[i] = sc.nextInt();
        }

        DSU dsu = new DSU(n);

        int f = sc.nextInt();
        for(int i = 0; i < f; i++){
            String a = sc.next();
            String b = sc.next();
            dsu.union(map.get(a), map.get(b));
        }

        // Build groups from DSU
        Map<Integer, List<Integer>> compMap = new HashMap<>();
        for(int i = 0; i < n; i++){
            int p = dsu.find(i);
            compMap.putIfAbsent(p, new ArrayList<>());
            compMap.get(p).add(i);
        }

        // Compute group skill sum and size
        for(List<Integer> group : compMap.values()) {
            int sum = 0;
            for(int x : group) sum += skill[x];
            groupWeight.add(sum);
            groupSize.add(group.size());
        }

        int totalGroups = groupWeight.size();
        conflict = new boolean[totalGroups][totalGroups];

        int r = sc.nextInt();
        List<int[]> rivalPairs = new ArrayList<>();

        for(int i = 0; i < r; i++){
            String a = sc.next();
            String b = sc.next();
            rivalPairs.add(new int[]{dsu.find(map.get(a)), dsu.find(map.get(b))});
        }

        // Convert rival constraints to group conflict matrix
        List<Integer> groupKeys = new ArrayList<>(compMap.keySet());
        Map<Integer, Integer> compIndex = new HashMap<>();
        for(int i = 0; i < groupKeys.size(); i++) compIndex.put(groupKeys.get(i), i);

        for(int[] rv : rivalPairs){
            int g1 = compIndex.get(rv[0]);
            int g2 = compIndex.get(rv[1]);
            conflict[g1][g2] = conflict[g2][g1] = true;
        }

        limit = sc.nextInt();
        boolean[] used = new boolean[totalGroups];

        solve(0, 0, 0, used, totalGroups);

        System.out.println(bestCount);
    }
}

