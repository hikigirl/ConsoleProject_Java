package com.test.project.service.interfaces;

import com.test.project.util.PageResult;

/**
 * 기업회원 - 호텔 등록 기능을 정의하는 인터페이스
 */
public interface HotelRegisterManager {
	/**
	 * 호텔 등록 기능
	 * @return PageResult 등록 결과와 다음 페이지 이동 정보
	 */
	PageResult registerHotel();
}
