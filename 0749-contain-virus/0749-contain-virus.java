class Solution {
    int m, n;
    boolean[][] visit;
    int[][] Dir = {{-1, 0}, {0, 1}, {0, -1}, {1, 0}};
    int[][] isInfected;

    class Region {
        List<int[]> cells = new ArrayList<>();    
        Set<Integer> uninfected = new HashSet<>();   
        int walls = 0;                              
    }

    public int containVirus(int[][] isInfected) {
        this.m = isInfected.length;
        this.n = isInfected[0].length;
        this.isInfected = isInfected;
        int ans = 0;

        while (true) {
            visit = new boolean[m][n];
            PriorityQueue<Region> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.uninfected.size(), a.uninfected.size())
            );

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (isInfected[i][j] == 1 && !visit[i][j]) {
                        Region reg = new Region();
                        visit[i][j] = true;
                        dfs(i, j, reg);
                        pq.offer(reg);
                    }
                }
            }

            if (pq.isEmpty() || pq.peek().uninfected.isEmpty()) {
                break;
            }

            Region mostDangerous = pq.poll();
            ans += mostDangerous.walls;

            for (int[] cell : mostDangerous.cells) {
                isInfected[cell[0]][cell[1]] = 2;
            }

            while (!pq.isEmpty()) {
                Region other = pq.poll();
                for (int code : other.uninfected) {
                    int r = code / n;
                    int c = code % n;
                    isInfected[r][c] = 1;
                }
            }
        }

        return ans;
    }

    private void dfs(int i, int j, Region reg) {
        reg.cells.add(new int[]{i, j});

        for (int[] dir : Dir) {
            int r = i + dir[0], c = j + dir[1];
            if (r >= 0 && c >= 0 && r < m && c < n) {
                if (isInfected[r][c] == 0) {
                    reg.walls++;     
                    reg.uninfected.add(r * n + c); 
                } else if (isInfected[r][c] == 1 && !visit[r][c]) {
                    visit[r][c] = true;
                    dfs(r, c, reg);
                }
            }
        }
    }
}