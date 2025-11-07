package com.pjsd.batch1a.jdbc;

import java.util.*;

public class PathFinderSolution {

    static class Node implements Comparable<Node> {
        int x, y, cost;
        Node(int x, int y, int cost) {
            this.x = x; this.y = y; this.cost = cost;
        }
        public int compareTo(Node o) {
            return this.cost - o.cost;
        }
    }

    static int[] dx = {-1,-1,-1,0,0,1,1,1};
    static int[] dy = {-1,0,1,-1,1,-1,0,1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(), M = sc.nextInt();
        int[][] grid = new int[N][M];

        for(int i=0;i<N;i++)
            for(int j=0;j<M;j++)
                grid[i][j] = sc.nextInt();

        int sx = sc.nextInt()-1, sy = sc.nextInt()-1;
        int tx = sc.nextInt()-1, ty = sc.nextInt()-1;

        int K = sc.nextInt();
        boolean[][] blocked = new boolean[N][M];
        for(int i=0;i<K;i++){
            blocked[sc.nextInt()-1][sc.nextInt()-1] = true;
        }

        int[][] dist = new int[N][M];
        for(int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        dist[sx][sy] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(sx, sy, 0));

        while(!pq.isEmpty()){
            Node cur = pq.poll();
            int x = cur.x, y = cur.y;

            if(cur.cost > dist[x][y]) continue;
            if(x == tx && y == ty){
                System.out.println(cur.cost);
                return;
            }

            // Compute max among neighbors of current cell
            int maxN = 0;
            for(int i=0;i<8;i++){
                int xx = x + dx[i], yy = y + dy[i];
                if(xx>=0 && xx<N && yy>=0 && yy<M && !blocked[xx][yy]) {
                    maxN = Math.max(maxN, grid[xx][yy]);
                }
            }

            for(int i=0;i<8;i++){
                int nx = x + dx[i], ny = y + dy[i];
                if(nx<0||nx>=N||ny<0||ny>=M||blocked[nx][ny]) continue;

                int need;
                if(grid[x][y] == maxN)
                    need = Math.max(0, grid[x][y] + 1 - grid[nx][ny]);
                else
                    need = Math.max(0, maxN - grid[nx][ny]);

                int newCost = cur.cost + need;

                if(newCost < dist[nx][ny]){
                    dist[nx][ny] = newCost;
                    pq.add(new Node(nx, ny, newCost));
                }
            }
        }
    }
}
