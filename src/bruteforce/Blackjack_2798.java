package bruteforce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * https://www.acmicpc.net/problem/2798
 *
 * 사고 과정 정리:
 * - 카드 N장 중 서로 다른 3장을 고르는 모든 조합을 검사
 * - 각 조합의 합이 M이하인지 확인하고 최대값 갱신
 *
 * 브루트포스가 가능했던 이유:
 * - 문제에서 카드는 최대 100장, 제한시간 1초 제시
 * - 3장을 골라 조합이니 최대 N³
 * - 최대 1,000,000의 연산이 필요하니 1초(1억번 계산)에 못미침
 *
 * 반복문 의미:
 * i: 첫번째 카드
 * j: 첫번째 카드 첫번째 다음 카드
 * k: 첫번째 카드의 두번째 다음 카드
 *
 * 조건문(if(num > blackjack && num <= max)) 의 의미:
 * max 값과 동일한 값중 최대값을 고름
 */
public class Blackjack_2798 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer stringTokenizer = new StringTokenizer(bufferedReader.readLine());

        int cardCount = Integer.parseInt(stringTokenizer.nextToken());
        int max = Integer.parseInt(stringTokenizer.nextToken());

        int[] cards = new int[cardCount];

        StringTokenizer stringTokenizer1 = new StringTokenizer(bufferedReader.readLine());
        for(int i=0; i<cards.length; i++){
            cards[i] = Integer.parseInt(stringTokenizer1.nextToken());
        }

        int blackjack = 0;
        for(int i=0; i<cards.length; i++){
            for(int j=i+1; j<cards.length; j++){
                for(int k=j+1; k<cards.length; k++){
                    int num = cards[i] + cards[j] + cards[k];
                    if(num > blackjack && num <= max){
                        blackjack = num;
                    }
                }
            }
        }

        System.out.println(blackjack);
    }
}
