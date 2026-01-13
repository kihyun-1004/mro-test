package com.mro.mrotest.api.login.web;

import com.mro.mrotest.api.login.model.LoginVO;
import com.mro.mrotest.api.login.service.LoginService;
import com.mro.mrotest.core.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LoginController {

  private final LoginService loginService;
  private final JwtTokenProvider tokenProvider;

  @PostMapping("/login")
  public ResponseEntity<?> actionLogin(@RequestBody LoginVO loginVO) throws Exception {
    LoginVO resultVO = loginService.actionLogin(loginVO);

    if (resultVO != null) {
      // 토큰 생성을 위한 Authentication 객체 생성 (기본 권한: ROLE_USER)
      UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
          resultVO.getId(),
          null,
          Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")));

      String jwt = tokenProvider.createToken(authentication);

      Map<String, Object> response = new HashMap<>();
      response.put("token", jwt);
      response.put("user", resultVO);

      return ResponseEntity.ok(response);
    } else {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("로그인 정보가 올바르지 않습니다.");
    }
  }
}
