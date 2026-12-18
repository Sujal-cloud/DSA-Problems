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
    static void make_parent(TreeNode root, Map<TreeNode, TreeNode> parent) {
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()) {
            TreeNode node = q.poll();

            if(node.left != null) {
                parent.put(node.left, node);
                q.offer(node.left);
            }
            if(node.right != null) {
                parent.put(node.right, node);
                q.offer(node.right);
            }
        }
    }
    static TreeNode dfs(TreeNode root, int start) {
        if(root == null) return null;

        if(root.val == start) return root;

        TreeNode left = dfs(root.left, start);
        if(left != null) return left;

        return dfs(root.right, start);
    }
    public int amountOfTime(TreeNode root, int start) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        make_parent(root, parent);


        TreeNode target = dfs(root, start);

        int time = 0;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(target);    

        Map<TreeNode, Boolean> visited = new HashMap<>();
        visited.put(target, true);

        while(!q.isEmpty()) {
            int size = q.size();

            for(int i=0; i<size; i++) {
                TreeNode curr = q.poll();

                if(curr.left != null && visited.get(curr.left) == null) {
                    visited.put(curr.left, true);
                    q.offer(curr.left);
                }

                if(curr.right != null && visited.get(curr.right) == null) {
                    visited.put(curr.right, true);
                    q.offer(curr.right);
                }
                
                if(parent.get(curr) != null && visited.get(parent.get(curr)) == null) {
                    visited.put(parent.get(curr), true);
                    q.offer(parent.get(curr));
                }
            }
            if(!q.isEmpty())  time++;
        }

        return time;
    }
}