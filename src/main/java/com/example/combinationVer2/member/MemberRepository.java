package com.example.combinationVer2.member;

//인터페이스라 메인 x
public interface MemberRepository {
        //회원 저장  //save() , findById()
        void save(Member member); //Member 타입의 member객체 리턴값없는 메서드로 가져와 저장
        Member findById(Long memberId); //findById 메서드 Long 타입의 memberId 매개변수로 가져옴

    }

