# [Gold III] 개구리 점프 - 17619 

[문제 링크](https://acmicpc.net/problem/17619) 

### 성능 요약

메모리: 76036 KB, 시간: 619 ms, 언어: Java 11, 점수: 100점

### 분류

자료 구조, 분리 집합, 정렬, 스위핑

### 제출 일자

2026년 12월 09일 23:54:29

### 문제 설명

<p>통나무 N개가 가로 (수평) 방향으로 연못에 떠 있다. 개구리는 한 통나무 A에서 다른 통나무 B로 정확히 수직 방향으로 점프할 수 있다. 단, 점프할 때 다른 통나무 위를 (끝 점 포함) 지나면 안된다.</p>

<p>예를 들어 &lt;그림 1&gt;에서 1번 통나무에서 2번 통나무로 점선을 따라 개구리가 점프하는 것이 가능하다. 1번 통나무에서 2번 통나무로 점프한 후 다시 3번 통나무로 점프하면 1번 통나무에서 3번 통나무로 이동하는 것이 가능하다. (통나무 위에서 걸어서 움직이는 것은 언제든 가능하다.)</p>

<p style="text-align: center;"><img alt="" src="https://upload.acmicpc.net/98a76e73-0187-43bb-90f9-435f8055e74f/-/preview/" style="width: 521px; height: 186px;"></p>

<p style="text-align: center;">&lt;그림 1&gt;</p>

<p>통나무들의 위치를 입력받아 질문으로 주어진 통나무들의 쌍에 대해서 개구리가 한 통나무에서 다른 통나무로 한번 이상의 점프로 이동이 가능한지 판단하는 프로그램을 작성하라.</p>

### 입력 

 <p>첫 번째 줄에 통나무 개수 N과 질문의 개수 Q가 주어진다. 다음 N개의 줄에 각 통나무에 x<sub>1</sub>, x<sub>2</sub>, y의 세 정수 좌표가 주어진다. 주어진 통나무는 두 점 (x<sub>1</sub>, y)와 (x<sub>2</sub>, y)를 잇는 형태이다. (x<sub>1</sub> &lt; x<sub>2</sub>)&nbsp;모든 좌표는 0이상 10<sup>9</sup>이하이다. 통나무들은 주어진 순서대로 1번부터 번호가 붙어 있다. 서로 다른 두 통나무는 (끝점에서도) 만나지 않는다. 다음 Q개의 줄에 서로 다른 두 통나무의 번호가 주어진다. (1 ≤ N ≤ 100,000, 1 ≤ Q ≤ 100,000)</p>

### 출력 

 <p>Q개의 줄을 출력한다. 각 줄에는 주어진 순서대로 질문에 대한 대답이 출력되어야 한다. 질문에 주어진 두 통나무에 대해서 개구리가 한 통나무에서 다른 통나무로 한번 이상의 점프로 이동이 가능한 경우 대답은 1, 그렇지 않은 경우 대답은 0이다.</p>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>19</td><td class="subtask-body"><p>모든 좌표는 0이상 1,000이하이고, 1 ≤ N ≤ 100, 1 ≤ Q ≤ 100이다.</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>31</td><td class="subtask-body"><p>1 ≤ N ≤ 100,000, 1 ≤ Q ≤ 100이다.</p>
</td></tr><tr data-subtask-id="3"><td>3</td><td>50</td><td class="subtask-body"><p>원래의 제약조건 이외에 아무 제약조건이 없다.</p>
</td></tr></tbody></table></div>

