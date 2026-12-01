import java.util.*;

/**
 * Offline test template. Copy to the offline machine.
 *
 * Usage:
 *   1. Paste your Solution class below (method signature + your code)
 *   2. In main(), call test() with the examples from the problem statement
 *   3. javac Offline.java && java Offline
 */
public class Offline {

    // ---- data structure builders ----

    static int[] arr(int... v) { return v; }

    static int[][] grid(int[]... rows) { return rows; }

    static String[] strs(String... v) { return v; }

    static List<Integer> list(int... v) {
        List<Integer> r = new ArrayList<>();
        for (int x : v) r.add(x);
        return r;
    }

    static List<List<Integer>> lists(int[]... rows) {
        List<List<Integer>> r = new ArrayList<>();
        for (int[] row : rows) r.add(list(row));
        return r;
    }

    static ListNode linked(int... v) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int x : v) { cur.next = new ListNode(x); cur = cur.next; }
        return dummy.next;
    }

    static TreeNode tree(Integer... v) {
        if (v.length == 0 || v[0] == null) return null;
        TreeNode root = new TreeNode(v[0]);
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int i = 1;
        while (i < v.length) {
            TreeNode n = q.poll();
            if (i < v.length && v[i] != null) { n.left = new TreeNode(v[i]); q.add(n.left); }
            i++;
            if (i < v.length && v[i] != null) { n.right = new TreeNode(v[i]); q.add(n.right); }
            i++;
        }
        return root;
    }

    // ---- comparison & printing ----

    static String fmt(Object o) {
        if (o == null) return "null";
        if (o instanceof int[]) return Arrays.toString((int[]) o);
        if (o instanceof int[][]) return Arrays.deepToString((int[][]) o);
        if (o instanceof char[]) return Arrays.toString((char[]) o);
        if (o instanceof char[][]) return Arrays.deepToString((char[][]) o);
        if (o instanceof boolean[]) return Arrays.toString((boolean[]) o);
        if (o instanceof String[]) return Arrays.toString((String[]) o);
        if (o instanceof ListNode) {
            StringBuilder sb = new StringBuilder("[");
            ListNode n = (ListNode) o;
            while (n != null) { if (sb.length() > 1) sb.append(", "); sb.append(n.val); n = n.next; }
            return sb.append("]").toString();
        }
        if (o instanceof TreeNode) return treeFmt((TreeNode) o);
        return o.toString();
    }

    static String treeFmt(TreeNode r) {
        if (r == null) return "[]";
        List<String> vals = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(r);
        while (!q.isEmpty()) {
            TreeNode n = q.poll();
            if (n == null) { vals.add("null"); continue; }
            vals.add(String.valueOf(n.val));
            q.add(n.left);
            q.add(n.right);
        }
        while (vals.get(vals.size() - 1).equals("null")) vals.remove(vals.size() - 1);
        return vals.toString();
    }

    static boolean eq(Object a, Object b) {
        if (a instanceof int[] && b instanceof int[]) return Arrays.equals((int[]) a, (int[]) b);
        if (a instanceof int[][] && b instanceof int[][]) return Arrays.deepEquals((int[][]) a, (int[][]) b);
        if (a instanceof char[] && b instanceof char[]) return Arrays.equals((char[]) a, (char[]) b);
        if (a instanceof String[] && b instanceof String[]) return Arrays.equals((String[]) a, (String[]) b);
        if (a instanceof boolean[] && b instanceof boolean[]) return Arrays.equals((boolean[]) a, (boolean[]) b);
        if (a instanceof ListNode && b instanceof ListNode) return fmt(a).equals(fmt(b));
        if (a instanceof TreeNode && b instanceof TreeNode) return fmt(a).equals(fmt(b));
        return Objects.deepEquals(a, b);
    }

    static int pass = 0, fail = 0;

    static void test(String name, Object actual, Object expected) {
        if (eq(actual, expected)) {
            pass++;
            System.out.printf("  PASS  %s%n", name);
        } else {
            fail++;
            System.out.printf("  FAIL  %s%n    got:      %s%n    expected: %s%n", name, fmt(actual), fmt(expected));
        }
    }

    // ---- inline LeetCode types ----

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
    }

    // ==== PASTE YOUR SOLUTION HERE ====

    // Example: two-sum
    // static class Solution {
    //     public int[] twoSum(int[] nums, int target) {
    //         // your code
    //     }
    // }

    // ==== TEST CASES ====

    public static void main(String[] args) {
        // Solution sol = new Solution();

        // Example: two-sum
        // test("ex1", sol.twoSum(arr(2,7,11,15), 9), arr(0,1));
        // test("ex2", sol.twoSum(arr(3,2,4), 6), arr(1,2));

        System.out.printf("%n  %d passed, %d failed%n", pass, fail);
    }
}
