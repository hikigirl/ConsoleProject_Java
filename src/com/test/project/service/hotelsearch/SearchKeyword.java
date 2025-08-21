package com.test.project.service.hotelsearch;

import java.util.Calendar;
/**
 * 사용자가 입력한 검색어를 저장하기 위한 클래스
 */
public class SearchKeyword {
	private String userhotelName;
	private String userAddressCity;
	private String userAddressCounty;
	private Calendar userStartDate;
	private Calendar userEndDate;
	private int userGuestCount;
	
	
	/**
	 * SearchKeyword 클래스의 생성자
	 * @param userhotelName 호텔명(검색어)
	 * @param userAddressCity 광역시(검색어)
	 * @param userAddressCounty 시군구(검색어)
	 * @param userStartDate 시작 날짜(검색 범위)
	 * @param userEndDate 끝 날짜(검색 범위)
	 * @param userGuestCount 숙박인원(검색어)
	 */
	public SearchKeyword(String userhotelName, String userAddressCity, String userAddressCounty, Calendar userStartDate, Calendar userEndDate,
			int userGuestCount) {
		this.userhotelName = userhotelName;
		this.userAddressCity = userAddressCity;
		this.userAddressCounty = userAddressCounty;
		this.userStartDate = userStartDate;
		this.userEndDate = userEndDate;
		this.userGuestCount = userGuestCount;
	}

	/**
	 * 호텔명(검색어)를 반환한다.
	 * @return userhotelName 호텔명(검색어)
	 */
	public String getUserhotelName() {
		return userhotelName;
	}

	/**
	 * 호텔명(검색어)를 설정한다.
	 * @param userhotelName 호텔명(검색어)
	 */
	public void setUserhotelName(String userhotelName) {
		this.userhotelName = userhotelName;
	}
	
	
	/**
	 * 광역시(검색어)를 반환한다.
	 * @return userAddressCity 광역시(검색어)
	 */
	public String getUserAddressCity() {
		return userAddressCity;
	}
	/**
	 * 광역시(검색어)를 설정한다.
	 * @param userAddressCity 광역시(검색어)
	 */
	public void setUserAddressCity(String userAddressCity) {
		this.userAddressCity = userAddressCity;
	}
	
	/**
	 * 시군구(검색어)를 반환한다.
	 * @return userAddressCounty 시군구(검색어)
	 */
	public String getUserAddressCounty() {
		return userAddressCounty;
	}
	/**
	 * 시군구(검색어)를 설정한다.
	 * @param userAddressCounty 시군구(검색어)
	 */
	public void setUserAddressCounty(String userAddressCounty) {
		this.userAddressCounty = userAddressCounty;
	}

	/**
	 * 시작 날짜(검색 범위)를 반환한다.
	 * @return userStartDate 시작 날짜(검색 범위)
	 */
	public Calendar getUserStartDate() {
		return userStartDate;
	}
	/**
	 * 시작 날짜(검색 범위)를 설정한다.
	 * @param userStartDate 시작 날짜(검색 범위)
	 */
	public void setUserStartDate(Calendar userStartDate) {
		this.userStartDate = userStartDate;
	}

	/**
	 * 끝 날짜(검색 범위)를 반환한다.
	 * @return userEndDate 끝 날짜(검색 범위)
	 */
	public Calendar getUserEndDate() {
		return userEndDate;
	}
	/**
	 * 끝 날짜(검색 범위)를 설정한다.
	 * @param userEndDate 끝 날짜(검색 범위)
	 */
	public void setUserEndDate(Calendar userEndDate) {
		this.userEndDate = userEndDate;
	}

	/**
	 * 숙박인원(검색어)를 반환한다.
	 * @return userGuestCount 숙박인원(검색어)
	 */
	public int getUserGuestCount() {
		return userGuestCount;
	}
	/**
	 * 숙박인원(검색어)를 설정한다.
	 * @param userGuestCount 숙박인원(검색어)
	 */
	public void setUserGuestCount(int userGuestCount) {
		this.userGuestCount = userGuestCount;
	}

	/**
	 * SearchKeyword 클래스의 toString 오버라이딩
	 */
	@Override
	public String toString() {
		
		return String.format("SearchKeyword [호텔명=%s, 광역시=%s , 시군구=%s, 시작날짜=%tF, 끝날짜 = %tF, 수용인원=%s]\n"
				, userhotelName, userAddressCity, userAddressCounty, userStartDate, userEndDate , userGuestCount);
	}
	
	
}
