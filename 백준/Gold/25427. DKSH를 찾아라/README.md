# [Gold V] DKSH를 찾아라 - 25427 

[문제 링크](https://acmicpc.net/problem/25427) 

### 성능 요약

메모리: 16048 KB, 시간: 128 ms, 언어: Java 11, 점수: 100점

### 분류

다이나믹 프로그래밍, 누적 합

### 제출 일자

2026년 12월 16일 14:25:38

### 문제 설명

<p>준혁이는 DKSH(단국대학교부속소프트웨어고등학교)에 다니는 학생이다. 어느 날, 준혁이는 길을 걷다가 $N$ 개의 알파벳 대문자가 써있는 종이를 발견했다. 평소에 자신이 DKSH에 다니는 학생이라는 것을 자랑스러워하던 준혁이는 이 종이에서 네 개의 문자를 골라서 그 문자들을 제외한 나머지 문자를 전부 지웠을 때 "DKSH"가 되도록 하려고 한다. 준혁이는 이렇게 네 개의 문자를 고르는 방법의 수를 세어 보기로 했다. 하지만 영어울렁증이 있는 준혁이는 금방 포기해버리고 말았다. 준혁이를 도와 네 개의 문자를 골라 나머지 문자를 전부 지웠을 때 "DKSH"가 되는 경우의 수를 세어 주자.(큰 따옴표 제외) 정확히는, 문자열에서 $a$번째 문자가 'D', $b$번째 문자가 'K', $c$번째 문자가 'S', $d$번째 문자가 'H'이고 $a&lt;b&lt;c&lt;d$인 순서쌍 ($a, b, c, d$)의 갯수를 찾자.</p>

### 입력 

 <p>첫째 줄에 $N$이 주어진다. $(1≤N≤100,000)$</p>

<p>둘째 줄에 길이 $N$의 문자열 $S$가 주어진다. ($S$는 알파벳 대문자로만 이루어져 있다.)</p>

### 출력 

 <p>첫째 줄에 문제에서 설명한 순서쌍 ($a, b, c, d$)의 갯수를 출력한다.</p>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>7</td><td class="subtask-body"><p>$N ≤ 10$</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>13</td><td class="subtask-body"><p>$N ≤ 1,000$</p>
</td></tr><tr data-subtask-id="3"><td>3</td><td>80</td><td class="subtask-body"><p>추가 제약 조건 없음.</p>
</td></tr></tbody></table></div>

