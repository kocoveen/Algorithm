import java.util.*;

public class Main {
    static int N, M, R, V;
    static List<Integer>[] graph;
    static int[] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); // 정점 개수
        int M = sc.nextInt(); // 간선 개수
        int R = sc.nextInt(); // 시작 정점

        graph = new ArrayList[N+1];
        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int i = 0; i < M; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].add(v);
            graph[v].add(u);
        }

        for (int i = 1; i <= N; i++) {
            graph[i].sort(Integer::compareTo);
        }

        visited = new int[N+1];
        Queue<Integer> q = new ArrayDeque<>();
        visited[R] = ++V;
        q.add(R);
        while (!q.isEmpty()) {
            int u = q.remove();
            for (int v : graph[u]) {
                if (visited[v] > 0) continue;
                visited[v] = ++V;
                q.add(v);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            sb.append(visited[i]).append('\n');
        }
        System.out.println(sb);
    }
}