package com.test.project.service.interfaces;

import com.test.project.util.PageResult;

/**
 * 기업회원 - 호텔 정보 수정 기능을 정의하는 인터페이스.
 */
public interface HotelEditManager {
	/**
	 * 호텔 정보를 수정하는 기능.
	 * @return 수정 결과와 다음 페이지 이동 정보
	 */
	PageResult editHotel();
}
