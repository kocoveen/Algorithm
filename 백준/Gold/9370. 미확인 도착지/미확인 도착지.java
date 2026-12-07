import java.util.*;

public class Main {
    static class Info implements Comparable<Info> {
        int node, dist;
        Info(int node, int dist) {
            this.node = node;
            this.dist = dist;
        }

        @Override
        public int compareTo(Info o) {
            return Integer.compare(this.dist, o.dist);
        }
    }

    static List<Info>[] graph;
    static int[] destinations;
    static final int INF = 1_000_000_000;
    static int ghDist;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt(); // 교차로 개수
            graph = new ArrayList[n+1];
            for (int i = 1; i <= n; i++) {
                graph[i] = new ArrayList<>();
            }

            int m = sc.nextInt(); // 도로 개수
            int t = sc.nextInt(); // 목적지 후보 개수
            int s = sc.nextInt(); // 출발지
            int g = sc.nextInt(); // 지나야 하는 교차로 1
            int h = sc.nextInt(); // 지나야 하는 교차로 2
            for (int i = 0; i < m; i++) {
                int a = sc.nextInt(); // 교차로 1
                int b = sc.nextInt(); // 교차로 2
                int d = sc.nextInt(); // 길이
                graph[a].add(new Info(b, d));
                graph[b].add(new Info(a, d));

                if ((a == g && b == h) || (a == h && b == g)) {
                    ghDist = d;
                }
            }

            destinations = new int[t];
            for (int i = 0; i < t; i++) {
                int x = sc.nextInt(); // 목적지 후보
                destinations[i] = x;
            }
            Arrays.sort(destinations);

            int[] distFromS = dijkstra(n, s);
            int[] distFromG = dijkstra(n, g);
            int[] distFromH = dijkstra(n, h);

            for (int dest : destinations) {
                // 경로 1 : s -> g -> h -> t
                long sgh = (long) distFromS[g] + ghDist + distFromH[dest];
                // 경로 2 : s -> h -> g -> t
                long shg = (long) distFromS[h] + ghDist + distFromG[dest];

                // dest로 향하는 gh, hg를 경유하는 경로가 최단 거리일 경우
                if (distFromS[dest] != INF && (sgh == distFromS[dest] || shg == distFromS[dest])) {
                    System.out.print(dest + " ");
                }
            }
            System.out.println();
        }
    }

    static int[] dijkstra(int n, int start) {
        int[] dist = new int[n+1];
        Arrays.fill(dist, INF);
        dist[start] = 0;

        PriorityQueue<Info> pq = new PriorityQueue<>();
        pq.add(new Info(start, 0));

        while (!pq.isEmpty()) {
            Info curr = pq.remove();

            if (curr.dist > dist[curr.node]) continue;
            
            for (Info next : graph[curr.node]) {
                if (dist[next.node] > dist[curr.node] + next.dist) {
                    dist[next.node] = dist[curr.node] + next.dist;
                    pq.add(new Info(next.node, dist[next.node]));
                }
            }
        }
        return dist;
    }
}