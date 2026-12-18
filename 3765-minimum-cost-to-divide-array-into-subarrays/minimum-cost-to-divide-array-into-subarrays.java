class Solution {
    long[] pc, pn, x;
    class Line {
        long m, b;
        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }
        long eval(long v) {
            return m * v + b;
        }
    }
    class LiChao {
        Line[] tree;
        LiChao(int n) {
            tree = new Line[4 * (n + 1)];
        }
        void add(Line line, int node, int l, int r) {
            if (tree[node] == null) {
                tree[node] = line;
                return;
            }
            int mid = (l + r) / 2;
            Line cur = tree[node];
            if (line.eval(x[mid]) < cur.eval(x[mid])) {
                tree[node] = line;
                line = cur;
            }
            if (l == r) return;
            if (line.eval(x[l]) < tree[node].eval(x[l]))
                add(line, node * 2, l, mid);
            else if (line.eval(x[r]) < tree[node].eval(x[r]))
                add(line, node * 2 + 1, mid + 1, r);
        }
        void add(Line line) {
            add(line, 1, 0, x.length - 1);
        }
        long query(int idx, int node, int l, int r) {
            long ans = tree[node] == null ? Long.MAX_VALUE / 4 : tree[node].eval(x[idx]);
            if (l == r) return ans;
            int mid = (l + r) / 2;
            if (idx <= mid)
                return Math.min(ans, query(idx, node * 2, l, mid));
            return Math.min(ans, query(idx, node * 2 + 1, mid + 1, r));
        }
        long query(int idx) {
            return query(idx, 1, 0, x.length - 1);
        }
    }
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        pn = new long[n + 1];
        pc = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pn[i + 1] = pn[i] + nums[i];
            pc[i + 1] = pc[i] + cost[i];
        }
        long inf = Long.MAX_VALUE / 4;
        long[] prev = new long[n + 1];
        java.util.Arrays.fill(prev, inf);
        prev[0] = 0;
        long ans = inf;
        for (int t = 1; t <= n; t++) {
            x = new long[n + 1];
            for (int i = 0; i <= n; i++)
                x[i] = pn[i] + (long)k * t;
            LiChao cht = new LiChao(n);
            long[] curr = new long[n + 1];
            java.util.Arrays.fill(curr, inf);
            for (int i = t; i <= n; i++) {
                int j = i - 1;
                if (prev[j] < inf)
                    cht.add(new Line(-pc[j], prev[j]));
                long best = cht.query(i);
                curr[i] = x[i] * pc[i] + best;
            }
            ans = Math.min(ans, curr[n]);
            prev = curr;
        }
        return ans;
    }
}
