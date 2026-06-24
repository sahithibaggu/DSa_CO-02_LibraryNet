public class LibraryNetSegmentTree {

    static int[] tree;

    static void build(int[] arr, int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
        } else {

            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    static int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
                + query(2 * node + 1, mid + 1, end, l, r);
    }

    public static void main(String[] args) {

        int[] borrowCounts = {20, 35, 15, 40, 25, 30};

        int n = borrowCounts.length;

        tree = new int[4 * n];

        build(borrowCounts, 1, 0, n - 1);

        int result = query(1, 0, n - 1, 1, 4);

        System.out.println("LibraryNet Borrowing Analytics");
        System.out.println("Borrowing Count from Index 1 to 4 = " + result);
    }
}