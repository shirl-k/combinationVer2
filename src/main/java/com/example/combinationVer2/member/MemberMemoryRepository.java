package com.example.combinationVer2.member;

import java.util.HashMap;
import java.util.Map;
//아직 데이터베이스 확정이 되지 않은 상태의 인터페이스
public class MemberMemoryRepository implements MemberRepository {
    //Map - get메서드, put 메서드 (Map은 List와 비슷하지만 다른 컬렉션을 다룸)
    //List: 값을 추가하고 인덱스를 사용해서 원하는 값만 가져옴
    //Map: 값을 가져오기 위해 키도 추가함! 키와 값을 쌍으로 저장, 키가 중복될 수 없음

    private static Map<Long, Member> store = new HashMap<>();

    //Map 쓰는 이유: 데이터 고유 키로 저장하고 빠르게 CRUD하기 위해서
    //HashMap은 빠른 조회 성능! store.get()처럼 회원 빨리 조회해서 가져올 수 있음. 

    @Override
    public void save(Member member) { //부모클래스 MemberRepository에 있는 메서드 재정의
        store.put(member.getId(), member);  //put(키, 값) -> 값을 추가 //void 리턴값 없음

    }

    @Override
    public Member findById(Long memberId) { //findById() 해당 ID 로 바로 조회 가능
        return store.get(memberId); //get(Object Key) -> 값을 가져옴. 키로 값 조회
    }
}
