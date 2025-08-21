package com.test.project.service.interfaces;

import java.util.ArrayList;
import java.util.List;

import com.test.project.data.HotelReviews;
import com.test.project.util.PageResult;

/**
 * 호텔 리뷰 상세 보기 기능을 정의하는 인터페이스.
 * 호텔 검색 중 특정 호텔의 리뷰를 상세히 조회하는 기능을 제공한다.
 */
public interface ReviewDetailManager {
	/**현재 검색된 리뷰 목록을 저장하는 정적 리스트 */
	static List<HotelReviews> reviews = new ArrayList<>();
	
	/**
     * 호텔의 리뷰 상세 정보를 출력한다.
     * @return PageResult 출력 결과와 다음 페이지 정보
     */
	PageResult showReviewDetail();
}
