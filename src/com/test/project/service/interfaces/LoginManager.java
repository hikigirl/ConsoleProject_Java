package com.test.project.service.interfaces;

import com.test.project.util.PageResult;

/**
 * 로그인 및 로그아웃 기능을 정의한 인터페이스.
 * 일반회원 및 기업회원의 로그인, 로그아웃, 사용자 정보 확인 기능을 포함한다.
 */
public interface LoginManager {
	/**
	 * 로그인 절차를 진행한다.
	 * @return PageResult 로그인 후 다음 흐름 정보
	 */
	PageResult login();
	
	/**
	 * 로그아웃 절차를 진행한다.
	 * @return PageResult 로그인 후 다음 흐름 정보
	 */
	PageResult logOut();
	
	/**
	 * 입력된 아이디와 비밀번호가 일치하는 사용자가 존재하는지 확인한다.
	 * @param id 사용자 아이디
	 * @param password 사용자 비밀번호
	 * @return 사용자 정보가 존재하면 true, 아니면 false 반환
	 */
	boolean userInfoLoad(String id, String password);

}
