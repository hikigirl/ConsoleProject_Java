package com.test.project.service.interfaces;

import java.util.ArrayList;
import java.util.List;

import com.test.project.data.HotelReviews;
import com.test.project.util.PageResult;

/**
 * 작성한 리뷰 목록을 조회하는 기능을 정의한 인터페이스.
 * 일반회원이 작성한 리뷰를 마이페이지에서 확인할 수 있도록 한다.
 */
public interface ShowReviewManager {
	/**
     * 현재 조회 중인 리뷰 데이터를 저장하는 정적 리스트.
     */
	static List<HotelReviews> reviews = new ArrayList<>();
	/**
     * 사용자가 작성한 리뷰를 출력한다.
     * @return PageResult 출력 결과와 다음 페이지 정보
     */
	PageResult showUserReview();
}
