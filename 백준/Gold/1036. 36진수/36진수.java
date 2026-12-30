import java.math.BigInteger;
import java.util.*;

public class Main {
    // chars[자릿수(0~49)][36진수 숫자(0~35)] : 각 자릿수에 특정 숫자가 등장한 횟수 저장
    static int[][] chars = new int[50][36];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        // 1. N개의 36진수 문자열 입력 및 자릿수별 빈도수 카운팅
        for (int i = 0; i < N; i++) {
            char[] s = sc.next().toCharArray();
            for (int k = s.length - 1; k >= 0; k--) {
                char c = s[k];
                // 문자를 0~35 사이의 정수로 변환 ('0'~'9' -> 0~9, 'A'~'Z' -> 10~35)
                int n = ('A' <= c && c <= 'Z' ? c - 7 : c) - '0';
                // 1의 자리가 0번 인덱스에 오도록 문자열의 뒤에서부터 자릿수 계산
                chars[s.length - 1 - k][n]++;
            }
        }
        int K = sc.nextInt();

        BigInteger totalSum = BigInteger.ZERO; // 원래 수들의 총합
        List<BigInteger> gains = new ArrayList<>(); // 각 숫자를 Z(35)로 바꿨을 때 얻는 이득 리스트

        // 2. 0부터 35까지 모든 숫자에 대해 원래 값의 합과 Z로 변경 시 이득 계산
        for (int j = 0; j < 36; j++) {
            totalSum = totalSum.add(calcValue(j, j));
            gains.add(calcValue(j, 35 - j));
        }

        // 3. 이득이 가장 큰 숫자부터 선택하기 위해 내림차순 정렬
        gains.sort(Comparator.reverseOrder());

        // 4. 상위 K개의 이득을 원래 총합에 더해 최댓값 도출
        for (int i = 0; i < K; i++) {
            totalSum = totalSum.add(gains.get(i));
        }

        // 5. 계산된 10진수 BigInteger 결과를 36진수 문자열(대문자)로 변환하여 출력
        System.out.println(totalSum.toString(36).toUpperCase());
    }


    static BigInteger calcValue(int j, int weight) {
        BigInteger sum = BigInteger.ZERO;
        BigInteger power = BigInteger.ONE;        // 현재 자릿수 (36^0 부터 시작)
        BigInteger base36 = BigInteger.valueOf(36);
        BigInteger w = BigInteger.valueOf(weight);

        for (int i = 0; i < 50; i++) {
            if (chars[i][j] > 0) {
                // 해당 자릿수의 값 = 등장 횟수 * 계수 * 36^자릿수
                BigInteger val = BigInteger.valueOf(chars[i][j]).multiply(w)
                    .multiply(power);
                sum = sum.add(val);
            }
            power = power.multiply(base36); // 다음 자릿수로 이동 (36을 곱함)
        }
        return sum;
    }
}