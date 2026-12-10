/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    class Pair{
        TreeNode node;
        long idx;

        Pair(TreeNode node, long idx) {
            this.node = node;
            this.idx = idx;

        }
    }
    private int bfs(TreeNode root) {
        int maxWidth = 0;
        Queue<Pair> q = new LinkedList<>();

        q.offer(new Pair(root, 1));

        while(!q.isEmpty()) {
            int size = q.size();

            long left = 0;
            long right = 0;
            
            long minIdx = q.peek().idx;
            
            for(int i=0; i<size; i++) {
                Pair curr = q.poll();
                TreeNode node = curr.node;
                long idx = curr.idx - minIdx;

                if(i == 0) left = idx;
                if(i == size - 1) right = idx;

                if(node.left != null) {
                    q.offer(new Pair(node.left, 2*idx));
                }
                if(node.right != null) {
                    q.offer(new Pair(node.right, (2*idx) + 1));
                }

            }
            int width = (int) (right - left + 1);
            maxWidth = Math.max(maxWidth, width);
        }
        return maxWidth;
    }
    public int widthOfBinaryTree(TreeNode root) {
        if(root == null) {
            return 0;
        }

        return bfs(root);
    }
}