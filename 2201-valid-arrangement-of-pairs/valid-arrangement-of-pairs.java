class Solution {

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> graph = new HashMap<>();

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Step 1: Build graph and calculate degrees
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>())
                 .add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);

            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Step 2: Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {

            int outgoing = out.getOrDefault(node, 0);
            int incoming = in.getOrDefault(node, 0);

            if (outgoing - incoming == 1) {
                start = node;
                break;
            }
        }

        // Step 3: Hierholzer's Algorithm
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {

            int node = stack.peek();

            if (graph.containsKey(node) &&
                !graph.get(node).isEmpty()) {

                int next = graph.get(node).pollLast();

                stack.push(next);

            } else {

                path.add(stack.pop());
            }
        }

        // Step 4: Reverse path
        Collections.reverse(path);

        // Step 5: Convert nodes into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}
