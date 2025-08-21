package com.test.project.service.interfaces;

import com.test.project.util.PageResult;

/**
 * 등록된 호텔 정보를 출력하는 기능을 정의하는 인터페이스.
 * 기업회원이 등록한 호텔 정보를 확인할 수 있도록 한다.
 */
public interface RegisteredHotelInfoManager {
	/**
	 * 등록된 호텔 정보를 출력한다.
	 * @return PageResult 출력 결과와 다음 페이지 정보
	 */
	PageResult showHotelInfo();
}
