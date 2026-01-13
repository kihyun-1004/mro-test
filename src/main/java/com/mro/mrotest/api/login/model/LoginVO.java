package com.mro.mrotest.api.login.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

@Getter
@Setter
@ToString
public class LoginVO implements Serializable {

  private static final long serialVersionUID = -8274004534207618049L;

  /** 아이디 */
  private String id;
  /** 이름 */
  private String name;
  /** 주민등록번호 */
  private String ihidNum;
  /** 이메일주소 */
  private String email;
  /** 비밀번호 */
  private String password;
  /** 사용자구분 */
  private String userSe;
  /** 조직아이디 */
  private String orgnztId;
  /** 고유아이디 */
  private String uniqId;
  /** 로그인 후 이동할 페이지 */
  private String url;
  /** IP 정보 */
  private String ip;
  /** DN 정보 */
  private String dn;
}
