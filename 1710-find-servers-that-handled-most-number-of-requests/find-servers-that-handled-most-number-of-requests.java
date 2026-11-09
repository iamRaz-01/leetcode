import java.util.*;

class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        // Count of requests handled by each server
        int[] requestCount = new int[k];

        // Available servers ordered by ID
        TreeSet<Integer> available = new TreeSet<>();
        for (int i = 0; i < k; i++) {
            available.add(i);
        }

        // Busy servers min-heap: stores int[]{endTime, serverId}
        // Ordered primarily by endTime
        PriorityQueue<int[]> busy = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int n = arrival.length;
        for (int i = 0; i < n; i++) {
            int curTime = arrival[i];
            int duration = load[i];

            // Free up all servers that finished their tasks before or at curTime
            while (!busy.isEmpty() && busy.peek()[0] <= curTime) {
                available.add(busy.poll()[1]);
            }

            // If no server is available, drop the request
            if (available.isEmpty()) {
                continue;
            }

            // Preferred server is i % k
            int preferred = i % k;
            Integer assigned = available.ceiling(preferred);

            // Wrap around if no server ID >= preferred is free
            if (assigned == null) {
                assigned = available.first();
            }

            // Assign request to the selected server
            available.remove(assigned);
            busy.offer(new int[]{curTime + duration, assigned});
            requestCount[assigned]++;
        }

        // Find the maximum number of requests handled
        int maxRequests = 0;
        for (int count : requestCount) {
            maxRequests = Math.max(maxRequests, count);
        }

        // Collect all server IDs that achieved the maximum count
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            if (requestCount[i] == maxRequests) {
                result.add(i);
            }
        }

        return result;
    }
}