package com.example.DiaryApp.screen.diarylist

data class DiaryListState (
    //데이터 보관 클래스 DiaryListState=diarylist의 초기화상태값 보관
    val isLoading : Boolean = false,
    // 읽기만 가능한 isLoading이름의 변수 타입은 참/거짓 인데 false가 초기값인 데이터
    val diarylist : List<Map<String, String>> = emptyList(), //TODO : ENTITY 적용
    // 읽기만 가능한 diaryRooms라는 이름의 변수 타입은 리스트 배열이고 초기값은 비어있는리스트
    val error : String? = null
    // 읽기만 가능한 error라는 이름의 변수타입은 String과 null인데 초기값은 null
){
    //이 클래스를 읽어들이면 값이 초기화??????된다??
}