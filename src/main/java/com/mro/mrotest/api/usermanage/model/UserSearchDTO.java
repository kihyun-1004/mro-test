package com.mro.mrotest.api.usermanage.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSearchDTO {
  private String searchCondition; // 0: ID, 1: Name
  private String searchKeyword;
  private String sbscrbSttus; // 0: All, A: Pending, P: Approved
  private int pageIndex = 1;
  private int pageUnit = 10;
  private int pageSize = 10;
  private int firstIndex = 0;
  private int recordCountPerPage = 10;
}
