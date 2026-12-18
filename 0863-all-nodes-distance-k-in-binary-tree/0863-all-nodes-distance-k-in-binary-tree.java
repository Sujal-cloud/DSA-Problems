/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    static void make_parent(TreeNode root, int k, Map<TreeNode, TreeNode> parent) {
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
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        make_parent(root, k, parent);

        Map<TreeNode, Boolean> visited = new HashMap<>();

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(target);
        visited.put(target, true);

        int dist = 0;
        while(!q.isEmpty()) {
            int size = q.size();
            if(dist == k) break;
            dist++;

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
        }   

        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()) {
            TreeNode curr = q.poll();
            ans.add(curr.val);
        }

        return ans;
    }
}