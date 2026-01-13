package com.mro.mrotest.api.login.mapper;

import com.mro.mrotest.api.login.model.LoginVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginMapper {

  /**
   * 일반 로그인을 처리한다
   * 
   * @param vo LoginVO
   * @return LoginVO
   * @exception Exception
   */
  LoginVO actionLogin(LoginVO vo) throws Exception;

}
