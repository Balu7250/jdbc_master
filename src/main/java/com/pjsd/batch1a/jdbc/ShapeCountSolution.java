package com.pjsd.batch1a.jdbc;

import java.util.*;

public class ShapeCountSolution {
    static class HLine {
        int y, x1, x2;
        HLine(int y, int x1, int x2) {
            this.y = y;
            this.x1 = Math.min(x1, x2);
            this.x2 = Math.max(x1, x2);
        }
    }

    static class VLine {
        int x, y1, y2;
        VLine(int x, int y1, int y2) {
            this.x = x;
            this.y1 = Math.min(y1, y2);
            this.y2 = Math.max(y1, y2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        List<HLine> horizontal = new ArrayList<>();
        List<VLine> vertical = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            int x1 = sc.nextInt(), y1 = sc.nextInt();
            int x2 = sc.nextInt(), y2 = sc.nextInt();

            if (y1 == y2) {
                horizontal.add(new HLine(y1, x1, x2));
            } else if (x1 == x2) {
                vertical.add(new VLine(x1, y1, y2));
            }
        }

        int rectangles = 0;

        for (int i = 0; i < horizontal.size(); i++) {
            for (int j = i + 1; j < horizontal.size(); j++) {
                HLine h1 = horizontal.get(i);
                HLine h2 = horizontal.get(j);

                int count = 0;

                for (VLine v : vertical) {
                    if (v.y1 <= h1.y && v.y2 >= h1.y &&
                            v.y1 <= h2.y && v.y2 >= h2.y) {

                        int lx = v.x;
                        if (lx >= Math.max(h1.x1, h2.x1) &&
                                lx <= Math.min(h1.x2, h2.x2)) {
                            count++;
                        }
                    }
                }

                if (count >= 2) {
                    rectangles += count * (count - 1) / 2;
                }
            }
        }

        System.out.println(rectangles);
    }
}
