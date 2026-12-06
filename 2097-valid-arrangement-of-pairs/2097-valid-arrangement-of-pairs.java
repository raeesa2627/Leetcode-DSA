import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>())
                 .addLast(p[1]);

            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> route = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                stack.push(graph.get(node).removeLast());
            } else {
                route.add(stack.pop());
            }
        }

        Collections.reverse(route);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = route.get(i);
            ans[i][1] = route.get(i + 1);
        }

        return ans;
    }
}