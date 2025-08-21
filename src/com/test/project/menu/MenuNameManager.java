package com.test.project.menu;

/**
 * pageResult 클래스 등에서 사용할 메뉴명(final 상수)를 담은 클래스
 */
public class MenuNameManager {
	/** 프로그램 종료 */
	public static final String 프로그램_종료 = "Exit";
	
	//1. 시작화면 메뉴
	/** 시작화면 메뉴 */
	public static final String 시작화면 = "StartMenu";
	/** 일반회원으로 로그인 */
	public static final String 일반회원으로_로그인 = "GeneralUserLogin";
	/** 기업회원으로_로그인 */
	public static final String 기업회원으로_로그인 = "BusinessUserLogin";
	/** 회원가입 메뉴 */
	public static final String 회원가입 = "SignInMenu";
	
	//2. 회원가입메뉴
	/** 일반회원 가입 */
	public static final String 일반회원가입 = "GeneralUserSignIn";
	/** 기업회원 가입 */
	public static final String 기업회원가입 = "BusinessUserSignIn";
	
	
	//3. 일반회원메뉴
	/** 일반회원 메인 메뉴 */
	public static final String 일반회원메뉴 = "GeneralUserMenu";
	//일반회원메뉴 - 호텔검색
	/** 호텔 검색 메뉴 */
	public static final String 호텔검색 = "HotelSearchMenu";
	/** 검색 결과 정렬 기준 선택 */
	public static final String 검색결과정렬선택 = "SearchFilterMenu";
	/** 검색 결과 보기 */
	public static final String 검색결과보기 = "SearchResultMenu";
	/** 검색 결과 메뉴 보기 (입력 오류 시 다시 보여주는 용도) */
	public static final String 검색결과메뉴보기 = "showSearchResultMenu"; //메뉴 입력 잘못했을 경우 메뉴만 다시 보여주도록
	/** 검색 중 리뷰 상세 보기 */
	public static final String 검색중리뷰상세보기 = "SearchReviewDetailMenu";
	
	/** 예약 진행 */
	public static final String 예약진행 = "MakeReservation";
	/** 예약 메뉴 다시 보여주기 (입력 오류 시 다시 보여주는 용도) */
	public static final String 예약진행메뉴보기 = "showReservationResultMenu"; //메뉴 입력 잘못했을 경우 메뉴만 다시 보여주도록
	/** 예약 신청 완료 */
	public static final String 예약신청완료 = "ReservationComplete"; 
	//일반회원메뉴 - 마이페이지
	/** 마이페이지 메뉴 */
	public static final String 일반회원_마이페이지 = "MyPageMenu";
	/** 예약 현황 확인 */
	public static final String 일반회원_예약현황확인 = "GeneralUserReservationCheck";
	//일반회원메뉴 - 마이페이지 - 예약현황확인
	/** 예약 일정 변경 */
	public static final String 일반회원_예약일정변경 = "GeneralUserReservationEdit";
	/** 예약 취소 */
	public static final String 일반회원_예약취소 = "GeneralUserReservationCancel";
	//일반회원메뉴 - 마이페이지 - 회원정보수정
	/** 회원 정보 수정 */
	public static final String 일반회원_정보수정 = "GeneralUserInfoEdit";
	//일반회원메뉴 - 마이페이지 - 방문기록
	/** 방문 기록 보기 */
	public static final String 일반회원_방문기록 = "GeneralUserHistory";
	/** 리뷰 작성 */
	public static final String 일반회원_리뷰작성하기 = "GeneralUserWriteReview";
	/** 체크아웃 여부 확인 */
	public static final String 일반회원_체크아웃여부체크 = "CheckCheckOut";
	/** 작성한 리뷰 보기 */
	public static final String 일반회원_작성한리뷰보기 = "GeneralUserReviewHistory";
	
	
	
	//4. 기업회원메뉴
	/** 기업회원 메인 메뉴 */
	public static final String 기업회원메뉴 = "BusinessUserMenu";
	/** 예약 관리 메뉴 */
	public static final String 기업회원_예약관리 = "BusinessReservationConfigMenu";
	/** 호텔 관리 메뉴 */
	public static final String 기업회원_호텔관리 = "BusinessHotelConfigMenu";
	//기업회원메뉴 - 회원정보수정
	/** 기업회원 정보 수정 */
	public static final String 기업회원_정보수정 = "BusinessUserInfoEdit";
	//기업회원메뉴 - 예약관리메뉴
	/** 예약 승인 메뉴 */
	public static final String 기업회원_예약승인 = "BusinessReservationApproveMenu";
	/** 예약 일괄 승인 */
	public static final String 기업회원_예약일괄승인= "BizReservationAllApproveMenu";
	/** 예약 개별 승인 */
	public static final String 기업회원_예약개별승인= "BizReservationSingleApproveMenu";
	/** 예약 수정 */
	public static final String 기업회원_예약수정 = "BusinessReservationEditMenu";
	/** 예약 취소 */
	public static final String 기업회원_예약취소 = "BusinessReservationCancelMenu";
	//기업회원메뉴 - 호텔관리메뉴
	/** 등록한 호텔 및 객실 보기 */
	public static final String 기업회원_등록호텔객실보기 = "BusinessRegisteredHotelRooms";
	/** 호텔 정보 등록 */
	public static final String 기업회원_호텔정보등록 = "BusinessRegisterNewHotel";
	/** 호텔 정보 수정 */
	public static final String 기업회원_호텔정보수정 = "BusinessEditHotelInfo";
	/** 호텔 정보 삭제 */
	public static final String 기업회원_호텔정보삭제 = "BusinessDeleteHotelInfo";
	
	
	
	
	
}
