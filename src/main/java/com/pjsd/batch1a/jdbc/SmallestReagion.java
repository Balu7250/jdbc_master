package com.pjsd.batch1a.jdbc;

import java.util.*;

public class SmallestReagion {
    static class Rect {
        int x1, y1, x2, y2;
        Rect(int a, int b, int c, int d) {
            x1 = Math.min(a, c);
            y1 = Math.min(b, d);
            x2 = Math.max(a, c);
            y2 = Math.max(b, d);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Rect> rects = new ArrayList<>();
        List<Integer> xs = new ArrayList<>();
        List<Integer> ys = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt(), d = sc.nextInt();
            Rect r = new Rect(a,b,c,d);
            rects.add(r);
            xs.add(r.x1);
            xs.add(r.x2);
            ys.add(r.y1);
            ys.add(r.y2);
        }

        // outer paper boundary
        int A = sc.nextInt(), B = sc.nextInt(), C = sc.nextInt(), D = sc.nextInt();
        Rect sheet = new Rect(A,B,C,D);
        xs.add(sheet.x1);
        xs.add(sheet.x2);
        ys.add(sheet.y1);
        ys.add(sheet.y2);

        // remove duplicates
        Set<Integer> setX = new HashSet<>(xs);
        Set<Integer> setY = new HashSet<>(ys);
        List<Integer> X = new ArrayList<>(setX);
        List<Integer> Y = new ArrayList<>(setY);
        Collections.sort(X);
        Collections.sort(Y);

        // Filter valid vertical fold lines
        List<Integer> validX = new ArrayList<>();
        for(int x : X){
            boolean ok = true;
            for(Rect r : rects){
                if(r.x1 < x && x < r.x2){
                    ok = false; break;
                }
            }
            if(ok) validX.add(x);
        }

        // Filter valid horizontal fold lines
        List<Integer> validY = new ArrayList<>();
        for(int y : Y){
            boolean ok = true;
            for(Rect r : rects){
                if(r.y1 < y && y < r.y2){
                    ok = false; break;
                }
            }
            if(ok) validY.add(y);
        }

        int minArea = Integer.MAX_VALUE;

        for(int i = 0; i < validX.size()-1; i++){
            for(int j = 0; j < validY.size()-1; j++){
                int w = validX.get(i+1) - validX.get(i);
                int h = validY.get(j+1) - validY.get(j);
                if(w > 0 && h > 0)
                    minArea = Math.min(minArea, w*h);
            }
        }

        System.out.println(minArea);
    }
}
