package com.meta.springprepare;

public class programmers_meta {
    public int solution(int n) {
        int answer = 0;
        while(n>0){
            answer += n%10;
        }


        System.out.println(answer);

        return answer;
    }
}
