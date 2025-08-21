package com.test.project.data;

import java.util.Calendar;

/**
 * 방문 내역에 대한 클래스
 */
public class VisitHistory {
	
	private String generalUserId;		//일반회원아이디
	private int roomSerial;				//객실일련번호
	private String hotelName;			//호텔명
	private Calendar reservationDate;	//예약(체크인) 날짜
	
	/**
	 * VisitHistory 클래스의 생성자
	 * @param generalUserId 일반회원아이디
	 * @param roomSerial 객실일련번호
	 * @param hotelName 호텔명
	 * @param reservationDate 예약(체크인) 날짜
	 */
	public VisitHistory(String generalUserId, int roomSerial, String hotelName, Calendar reservationDate) {
		this.generalUserId = generalUserId;
		this.roomSerial = roomSerial;
		this.hotelName = hotelName;
		this.reservationDate = reservationDate;
	}
	
	/**
	 * 일반회원 ID를 반환
	 * @return generalUserId 일반회원ID
	 */
	public String getGeneralUserId() {
		return generalUserId;
	}
	
	/**
	 * 일반회원 ID를 설정
	 * @param generalUserId 일반회원ID
	 */
	public void setGeneralUserId(String generalUserId) {
		this.generalUserId = generalUserId;
	}
	
	/**
	 * 객실일련번호를 반환
	 * @return roomSerial 객실일련번호
	 */
	public int getRoomSerial() {
		return roomSerial;
	}
	
	/**
	 * 객실일련번호를 설정
	 * @param roomSerial 객실일련번호
	 */
	public void setRoomSerial(int roomSerial) {
		this.roomSerial = roomSerial;
	}
	
	/**
	 * 호텔명을 반환
	 * @return hotelName 호텔명
	 */
	public String getHotelName() {
		return hotelName;
	}

	/**
	 * 호텔명을 설정
	 * @param hotelName 호텔명
	 */
	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}

	/**
	 * 예약(체크인) 날짜를 반환
	 * @return reservationDate 예약(체크인) 날짜
	 */
	public Calendar getReservationDate() {
		return reservationDate;
	}

	/**
	 * 예약(체크인) 날짜를 설정
	 * @param reservationDate 예약(체크인) 날짜
	 */
	public void setReservationDate(Calendar reservationDate) {
		this.reservationDate = reservationDate;
	}
	
	/**
	 * VisitHistory 클래스의 toString 오버라이딩
	 */
	@Override
	public String toString() {
		return "History [generalUserId=" + generalUserId + ", roomSerial=" + roomSerial + ", hotelName=" + hotelName
				+ ", reservationDate=" + reservationDate + "]";
	}

	
	
}
