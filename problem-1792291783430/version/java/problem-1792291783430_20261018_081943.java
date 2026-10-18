// Last updated: 18/10/2026, 08:19:43
1class Solution {
2    public int[] lastVisitedCell(char[][] grid) {
3        int m=grid.length;
4        int n=grid[0].length;
5        boolean[][] v=new boolean[m][n];
6        int r=0;
7        int c=0;
8        v[r][c]=true;
9        while(true){
10            int nr=r;
11            int nc=c;
12            if(grid[r][c]=='L'){
13                nc--;
14            } else if(grid[r][c]=='R')
15            nc++;
16            else if(grid[r][c]=='U')
17            nr--;
18            else if(grid[r][c]=='D')
19            nr++;
20            if(nr<0 || nr>=m || nc<0 || nc>=n){
21                break;
22            }
23            if(v[nr][nc]){
24                break;
25            }
26            r=nr;
27            c=nc;
28            v[r][c]=true;
29        }
30        return new int[]{r,c};
31    }
32}