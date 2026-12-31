class Solution {
    public int findCenter(int[][] edges) {
        // The center node is connected to every other node, 
        // so it must be present in both the first and second edges.
        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }
        
        return edges[0][1];
    }
}
