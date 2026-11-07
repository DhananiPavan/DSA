import java.util.PriorityQueue;

class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        // Priority queue for free servers: [weight, index]
        PriorityQueue<int[]> freeServers = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        // Priority queue for busy servers: [free_time, weight, index]
        PriorityQueue<int[]> busyServers = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });

        // Initialize free servers
        for (int i = 0; i < servers.length; i++) {
            freeServers.offer(new int[] { servers[i], i });
        }

        int n = servers.length;
        int m = tasks.length;
        int[] ans = new int[m];
        
        long currentTime = 0;

        for (int j = 0; j < m; j++) {
            // Time moves forward to at least the current task's arrival time,
            // or we fast-forward if no servers are free.
            currentTime = Math.max(currentTime, j);

            // If there are no free servers, fast-forward time to when the next server becomes free
            if (freeServers.isEmpty() && !busyServers.isEmpty()) {
                currentTime = Math.max(currentTime, busyServers.peek()[0]);
            }

            // Move all servers that have finished their tasks by currentTime back to freeServers
            while (!busyServers.isEmpty() && busyServers.peek()[0] <= currentTime) {
                int[] busy = busyServers.poll();
                freeServers.offer(new int[] { busy[1], busy[2] }); // [weight, index]
            }

            // Assign the current task (j) to the best available free server
            int[] server = freeServers.poll();
            ans[j] = server[1]; // Store the server index

            // Push the server into the busy heap with its new free time
            busyServers.offer(new int[] { (int) currentTime + tasks[j], server[0], server[1] });
        }

        return ans;
    }
}