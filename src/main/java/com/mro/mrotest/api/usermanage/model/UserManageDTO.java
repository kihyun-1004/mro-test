package com.mro.mrotest.api.usermanage.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserManageDTO {
  private String uniqId;
  private String userTy;
  private String emplyrId;
  private String emplyrNm;
  private String emailAdres;
  private String areaNo;
  private String homemiddleTelno;
  private String homeendTelno;
  private String moblphonNo;
  private String groupId;
  private String emplyrSttusCode;
  private String sbscrbDe;
  private String orgnztId;
  private String insttCode;
  private String password;

  // Status labels for UI
  public String getStatusLabel() {
    if ("P".equals(emplyrSttusCode))
      return "회원 가입 승인 상태";
    if ("A".equals(emplyrSttusCode))
      return "회원 가입 신청 상태";
    if ("D".equals(emplyrSttusCode))
      return "회원 가입 삭제 상태";
    return emplyrSttusCode;
  }
}
