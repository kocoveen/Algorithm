import java.io.*;
import java.util.*;

public class Main {
    static class Log implements Comparable<Log> {
        int id, x1, x2;

        Log(int id, int x1, int x2) {
            this.id = id;
            this.x1 = x1;
            this.x2 = x2;
        }

        @Override
        public int compareTo(Log o) {
            return Integer.compare(this.x1, o.x1);
        }
    }

    static int[] parent;

    public static void main(String[] args) throws IOException {
        // 입력 속도를 위해 BufferedReader 사용 권장
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());

        Log[] logs = new Log[N];
        parent = new int[N+1];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken()); // y좌표는 점프 가능 여부에 영향 없음

            int id = i + 1;
            logs[i] = new Log(id, x1, x2);
            parent[id] = id; // 초기 부모는 자기 자신
        }

        Arrays.sort(logs);

        int curRoot = logs[0].id; // 현재 그룹에서의 루트
        int maxR = logs[0].x2;    // 현재 그룹에서 최대 x2

        for (int i = 1; i < N; i++) {
            if (logs[i].x1 <= maxR) {
                // 구간이 겹치므로 같은 그룹으로 병합
                union(curRoot, logs[i].id);
                maxR = Math.max(maxR, logs[i].x2);
            } else {
                // 겹치지 않으면 새로운 그룹 시작
                curRoot = logs[i].id;
                maxR = logs[i].x2;
            }
        }

        StringBuilder sb = new StringBuilder();
        while (Q-- > 0) {
            st = new StringTokenizer(br.readLine());
            int l1 = Integer.parseInt(st.nextToken());
            int l2 = Integer.parseInt(st.nextToken());

            sb.append(find(l1) == find(l2) ? 1 : 0).append('\n');
        }
        System.out.print(sb);
    }

    static int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]); // 경로 압축
    }

    static boolean union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a == b) return false;

        // 작은 쪽을 부모로
        if (a > b) {
            int t = a;
            a = b;
            b = t;
        }
        parent[b] = a;
        return true;
    }
}