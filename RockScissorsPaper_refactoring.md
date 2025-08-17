# 가위바위보 게임 객체지향 리팩토링 계획

## 1. 리팩토링 목적

### 현재 문제점
- `Game.judge(Choice, Choice)` static 메서드는 절차적 프로그래밍 스타일
- 게임 상태(플레이어 정보)가 분산되어 있음
- 확장성이 떨어짐 (점수, 라운드 수 등 추가 기능 구현 어려움)

### 목표
- 더 객체지향적인 설계로 리팩토링
- 게임 상태와 로직을 Game 객체에 캡슐화
- 기존 코드의 하위 호환성 유지

## 2. 리팩토링 전후 비교

### 현재 (절차적)
```java
Player player1 = new Player("Alice");
Player player2 = new Player("Bob");
player1.setChoice(Choice.ROCK);
player2.setChoice(Choice.SCISSORS);

GameResult result = Game.judge(player1.getChoice(), player2.getChoice());
```

### 목표 (객체지향)
```java
Player player1 = new Player("Alice");
Player player2 = new Player("Bob");
player1.setChoice(Choice.ROCK);
player2.setChoice(Choice.SCISSORS);

Game game = new Game(player1, player2);
GameResult result = game.judge();
```

## 3. 새로운 Game 클래스 설계

### 3.1 필드
```java
public class Game {
    private Player player1;    // 플레이어 1
    private Player player2;    // 플레이어 2
}
```

### 3.2 생성자
```java
public Game(Player player1, Player player2) {
    // null 검증
    // 플레이어 할당
}
```

### 3.3 메서드
```java
// 기존 static 메서드 (하위 호환성)
public static GameResult judge(Choice player1Choice, Choice player2Choice) { ... }

// 새로운 인스턴스 메서드
public GameResult judge() { ... }

// Getter 메서드
public Player getPlayer1() { ... }
public Player getPlayer2() { ... }
```

## 4. TDD 테스트 계획

### 4.1 기본 구조 테스트 (완료)
- [x] Game 생성자는 두 플레이어를 받아야 한다
- [x] Game은 player1을 반환해야 한다
- [x] Game은 player2를 반환해야 한다

### 4.2 게임 판정 테스트 (완료)
- [x] Game.judge()는 플레이어1 승리를 판정해야 한다
- [x] Game.judge()는 플레이어2 승리를 판정해야 한다
- [x] Game.judge()는 무승부를 판정해야 한다

### 4.3 예외 처리 테스트 (완료)
- [x] player1이 null이면 IllegalArgumentException 발생
- [x] player2가 null이면 IllegalArgumentException 발생
- [x] 두 플레이어 모두 null이면 IllegalArgumentException 발생
- [x] 플레이어의 choice가 null이면 IllegalArgumentException 발생

### 4.4 통합 테스트
- [ ] 새로운 방식으로 전체 게임 플로우 동작
- [ ] 여러 라운드 게임 가능
- [ ] 기존 static 메서드와 결과 일치

## 5. 구현 단계

### 단계 1: 기본 구조 테스트 및 구현 (완료)
1. ✅ Game 생성자 테스트 작성 (Red)
2. ✅ Game 생성자 구현 (Green)
3. ✅ Getter 메서드 테스트 작성 (Red)
4. ✅ Getter 메서드 구현 (Green)

### 단계 2: 게임 판정 로직 테스트 및 구현 (완료)
1. ✅ judge() 메서드 테스트 작성 (Red)
2. ✅ judge() 메서드 구현 (Green)
3. ✅ 기존 static 메서드 재사용

### 단계 3: 예외 처리 테스트 및 구현 (완료)
1. ✅ 생성자 예외 처리 테스트 (Red)
2. ✅ 생성자 예외 처리 구현 (Green)
3. ✅ judge() 예외 처리 테스트 (Red)
4. ✅ judge() 예외 처리 구현 (Green)

### 단계 4: 통합 테스트 및 리팩토링
1. 통합 테스트 작성
2. 코드 리팩토링 및 최적화
3. 기존 테스트와 호환성 확인

## 6. 하위 호환성 유지 전략

### 6.1 기존 static 메서드 유지
```java
// 기존 코드 그대로 유지
public static GameResult judge(Choice player1Choice, Choice player2Choice) {
    // 기존 로직 유지
}
```

### 6.2 새로운 인스턴스 메서드에서 static 메서드 활용
```java
public GameResult judge() {
    validatePlayerChoices();
    return Game.judge(player1.getChoice(), player2.getChoice());
}
```

## 7. 미래 확장 가능성

### 7.1 추가 기능 구상
- 게임 점수 관리
- 라운드 수 관리
- 게임 히스토리 저장
- 토너먼트 모드

### 7.2 확장된 Game 클래스 예시
```java
public class Game {
    private Player player1;
    private Player player2;
    private int player1Score;
    private int player2Score;
    private List<GameResult> gameHistory;
    
    public void playRound() { ... }
    public void playBestOf(int rounds) { ... }
    public Player getWinner() { ... }
    public List<GameResult> getHistory() { ... }
}
```

## 8. 현재 진행 상황

### 🎉 진행 완료 현황
- ✅ **단계 1 완료** (15분) - 기본 구조 
- ✅ **단계 2 완료** (10분) - 게임 판정
- ✅ **단계 3 완료** (15분) - 예외 처리
- 🔄 **단계 4 진행 중** - 통합 테스트

### 현재 테스트 상황
- **총 테스트 수**: 34개 (기존 24개 + 새로운 10개)
- **모든 테스트 통과** ✅
- **기존 기능 영향 없음** ✅

### 구현된 새로운 기능
```java
// 객체지향 방식으로 게임 생성 및 실행
Game game = new Game(player1, player2);
GameResult result = game.judge();

// 기존 static 방식도 여전히 사용 가능 (하위 호환성)
GameResult result = Game.judge(choice1, choice2);
```

**예상 소요 시간: 50분** (현재 25분 완료, 25분 남음)