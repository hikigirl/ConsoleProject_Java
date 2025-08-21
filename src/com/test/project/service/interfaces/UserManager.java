package com.test.project.service.interfaces;

import com.test.project.util.PageResult;

/**
 * 사용자 계정 관리 기능을 정의한 인터페이스.
 * 계정 등록과 수정 기능을 제공한다.
 */
public interface UserManager {
	/**
     * 사용자 계정을 등록한다.
     */
	void AccountRegister(); // 계정 등록 
	/**
     * 사용자 계정정보를 수정한다.
     * @return PageResult 수정 결과와 다음 페이지 정보
     */
	PageResult accountEdit();      // 계정 수정

}
