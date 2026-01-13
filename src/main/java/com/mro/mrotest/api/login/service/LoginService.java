package com.mro.mrotest.api.login.service;

import com.mro.mrotest.api.login.model.LoginVO;

public interface LoginService {

  /**
   * 로그인을 처리한다.
   * 
   * @param vo 아이디, 비밀번호가 담긴 LoginVO
   * @return 로그인 처리 결과 (성공 시 LoginVO, 실패 시 null)
   * @throws Exception
   */
  LoginVO actionLogin(LoginVO vo) throws Exception;
}
