import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign distinct group IDs to ungrouped items (-1)
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // 2. Build item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>(m);
        int[] groupInDegree = new int[m];
        for (int i = 0; i < m; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int gPrev = group[prev];
                int gCurr = group[curr];
                if (gPrev != gCurr && groupGraph.get(gPrev).add(gCurr)) {
                    groupInDegree[gCurr]++;
                }
            }
        }

        // 3. Topologically sort groups and items
        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree, m);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSortList(itemGraph, itemInDegree, n);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        // 4. Bucket items by group in topological item order
        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : itemOrder) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // 5. Emit items following topological group order
        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> items = itemsByGroup.get(g);
            if (items != null) {
                for (int item : items) {
                    result[idx++] = item;
                }
            }
        }
        return result;
    }

    private List<Integer> topoSort(List<Set<Integer>> graph, int[] inDegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(totalNodes);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : graph.get(u)) {
                if (--inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order.size() == totalNodes ? order : Collections.emptyList();
    }

    private List<Integer> topoSortList(List<List<Integer>> graph, int[] inDegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(totalNodes);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : graph.get(u)) {
                if (--inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order.size() == totalNodes ? order : Collections.emptyList();
    }
}