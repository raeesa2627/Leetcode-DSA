
import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign a unique group to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Store items belonging to each group
        List<List<Integer>> groups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groups.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groups.get(group[i]).add(i);
        }

        // Topologically sort groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, m);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        List<Integer> result = new ArrayList<>();

        // Topologically sort items within each group
        for (int g : sortedGroups) {

            Queue<Integer> queue = new LinkedList<>();
            Map<Integer, Integer> indegree = new HashMap<>();

            for (int item : groups.get(g)) {
                indegree.put(item, 0);
            }

            for (int item : groups.get(g)) {
                for (int next : itemGraph.get(item)) {
                    if (group[next] == g) {
                        indegree.put(next, indegree.get(next) + 1);
                    }
                }
            }

            for (int item : groups.get(g)) {
                if (indegree.get(item) == 0) {
                    queue.offer(item);
                }
            }

            int count = 0;

            while (!queue.isEmpty()) {
                int curr = queue.poll();
                result.add(curr);
                count++;

                for (int next : itemGraph.get(curr)) {
                    if (group[next] == g) {
                        indegree.put(next, indegree.get(next) - 1);

                        if (indegree.get(next) == 0) {
                            queue.offer(next);
                        }
                    }
                }
            }

            if (count != groups.get(g).size()) {
                return new int[0];
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    // Kahn's Algorithm for topological sorting
    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}
