package daily.easy;

public class CenterStar1791 {
    static void main() {
        int[][] edges = {{1,2},{2,3},{4,2}};
        System.out.println(findCenter(edges));
    }

//    greedy
    public static int findCenter(int[][] edges) {
        int pre1 = edges[0][0], pre2 = edges[0][1];
        int next1 = edges[1][0], next2 = edges[1][1];
        if (pre1 == next1 || pre1 == next2)
            return pre1;
        return pre2;
    }
}

/*
There is an undirected star graph consisting of n nodes labeled from 1 to n. A star graph is a graph where there is
one center node and exactly n - 1 edges that connect the center node with every other node.
You are given a 2D integer array edges where each edges[i] = [ui, vi] indicates that there is an edge between the nodes
ui and vi. Return the center of the given star graph.
Example 1:
Input: edges = [[1,2],[2,3],[4,2]]
Output: 2
Explanation: As shown in the figure above, node 2 is connected to every other node, so 2 is the center.
Example 2:
Input: edges = [[1,2],[5,1],[1,3],[1,4]]
Output: 1

Constraints:
3 <= n <= 10^5
edges.length == n - 1
edges[i].length == 2
1 <= ui, vi <= n
ui != vi
The given edges represent a valid star graph.
 */
