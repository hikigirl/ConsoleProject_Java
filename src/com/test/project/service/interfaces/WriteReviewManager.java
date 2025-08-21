package com.test.project.service.interfaces;

import com.test.project.util.PageResult;

/**
 * 호텔 리뷰 작성 기능을 정의한 인터페이스.
 * 사용자가 호텔에 대한 리뷰를 작성할 수 있도록 하는 기능을 제공한다..
 */
public interface WriteReviewManager {
//	String selectHotel();
	/**
     * 호텔 리뷰 작성 기능
     * @return PageResult 작성 결과와 다음 페이지 정보
     */
	PageResult writeReview();

}
