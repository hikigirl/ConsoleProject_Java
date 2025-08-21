package com.test.project.service.interfaces;

import com.test.project.util.PageResult;

/**
 * 기업회원 - 호텔 삭제 기능을 정의하는 인터페이스
 * 
 */
public interface HotelDeleteManager {
	/**
	 * 호텔 삭제 기능
	 * @return PageResult 호텔 삭제 후 다음 페이지 흐름에 대한 결과 정보
	 */
	PageResult hotelDelete();
}
