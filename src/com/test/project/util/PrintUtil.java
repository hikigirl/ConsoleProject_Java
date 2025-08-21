package com.test.project.util;

/**
 * 로그 출력용 PrintUtil 클래스
 */
public class PrintUtil {	
	/** 로그 출력할 여부를 저장하는 public 변수 */
	public boolean bLog = false;

	/**
	 * 로그 출력용 메서드
	 * @param str 출력할 내용
	 */
	public void prt_log(String str) {
		if(bLog == true) {
			System.out.println("------> " + str);
		}
	}
	
	
}