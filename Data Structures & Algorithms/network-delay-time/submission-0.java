/*
 * PROMPT:
 * You are given network of n directed nodes, labeled from 1 to n.
 * You're also given times, a list of directed edges where
 * times[i] = (ui, vi, ti)
 *
 * ui is source node (an integer from 1 to n)
 * vi is target node (an integer from 1 to n)
 * ti is time it takes for signal to travel from source to target
 * (an integer >= 0)
 *
 * Also given an integer k, representing node we will send signal from
 *
 * Return minimum time for all n nodes to receive signal. If impossible,
 * return -1 instead
 *
 * CONSTRAINTS:
 * 1 <= k <= n <= 100
 * 1 <= times.length <= 1000
 *
 * ALGORITHM:
 *
 */
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> graph = new HashMap<>();

        // Build adjacency list
        for (int[] edge : times) {
            graph.computeIfAbsent(edge[0], key -> new ArrayList<>())
                .add(new int[] {edge[1], edge[2]});
        }

        // Min-heap: [node, cumulative time]
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        minHeap.offer(new int[] {k, 0});

        Set<Integer> visited = new HashSet<>();
        int delay = 0;

        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int node = current[0];
            int time = current[1];

            if (!visited.add(node))
                continue;

            delay = time;

            if (visited.size() == n)
                return delay;

            for (int[] neighbor : graph.getOrDefault(node, Collections.emptyList())) {
                if (!visited.contains(neighbor[0])) {
                    minHeap.offer(new int[] {neighbor[0], time + neighbor[1]});
                }
            }
        }

        return -1;
    }
}
