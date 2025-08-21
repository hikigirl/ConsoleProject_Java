package com.test.project.service.interfaces;

import java.util.List;

import com.test.project.data.Hotels;
import com.test.project.service.hotelsearch.SearchKeyword;
import com.test.project.util.PageResult;

/**
 * 일반회원 - 호텔 검색 및 예약 관련 기능을 정의하는 인터페이스.
 * 호텔 검색 과정에서 사용자 입력 처리, 조건에 맞는 호텔 조회, 상세 조회할 호텔 선택, 예약 신청 등의 기능을 담당한다.
 */
public interface HotelSearchManager {
	/**
	 * 사용자로부터 호텔 검색에 필요한 입력값을 받는다.
	 * @return PageResult 다음 흐름으로 이동하기 위한 결과 정보
	 */
	PageResult getUserInput();							//사용자 입력 받기
	
	/**
	 * 검색 조건에 해당하는 호텔 목록을 반환한다.
	 * @param keyword 사용자 입력 검색 조건
	 * @return {@code List<Hotels>} 조건에 맞는 호텔 목록
	 */
	List<Hotels> checkEmptyRoom(SearchKeyword keyword); //검색어에 맞는 호텔을 컬렉션에 저장
	
	/**
	 * 사용자로부터 상세히 볼 호텔명을 입력받는다.
	 * @return PageResult 호텔명 입력 결과에 따른 처리 흐름 정보
	 */
	PageResult getUserHotelName();						//사용자로부터 상세히 볼 호텔명 입력받기
	
	//PageResult sorting();
	
	/**
	 * 검색 결과를 테이블 형태로 출력하고 다음 흐름을 반환한다.
	 * @return PageResult 검색 결과 테이블 출력 후 다음 흐름 정보
	 */
	PageResult getResultTable();
	/**
	 * 호텔 예약 신청 절차를 진행한다.
	 * @return 예약 신청 결과 및 다음 흐름 정보
	 */
	PageResult makeReservation();
	
}