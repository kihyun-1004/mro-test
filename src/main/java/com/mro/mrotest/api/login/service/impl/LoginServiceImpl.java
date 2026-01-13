package com.mro.mrotest.api.login.service.impl;

import com.mro.mrotest.api.login.mapper.LoginMapper;
import com.mro.mrotest.api.login.model.LoginVO;
import com.mro.mrotest.api.login.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

  private final LoginMapper loginMapper;
  private final PasswordEncoder passwordEncoder;

  @Override
  public LoginVO actionLogin(LoginVO vo) throws Exception {
    // 1. 아이디로 사용자 정보를 조회한다. (비밀번호는 DB에서 체크하지 않고 가져와서 Java에서 체크)
    LoginVO resultVO = loginMapper.actionLogin(vo);

    // 2. 결과를 확인한다.
    if (resultVO != null && resultVO.getId() != null) {
      // 3. BCrypt 비밀번호 검증
      if (passwordEncoder.matches(vo.getPassword(), resultVO.getPassword())) {
        return resultVO;
      }
    }

    return null;
  }
}
