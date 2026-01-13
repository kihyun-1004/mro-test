package com.mro.mrotest.api.usermanage.service;

import com.mro.mrotest.api.usermanage.mapper.UserManageMapper;
import com.mro.mrotest.api.usermanage.model.UserManageDTO;
import com.mro.mrotest.api.usermanage.model.UserSearchDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserManageService {

  private final UserManageMapper userManageMapper;
  private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

  public Map<String, Object> selectUserList(UserSearchDTO searchDTO) {
    searchDTO.setFirstIndex((searchDTO.getPageIndex() - 1) * searchDTO.getRecordCountPerPage());

    List<UserManageDTO> list = userManageMapper.selectUserList(searchDTO);
    int totalCount = userManageMapper.selectUserListTotCnt(searchDTO);

    Map<String, Object> result = new HashMap<>();
    result.put("list", list);
    result.put("totalCount", totalCount);
    return result;
  }

  public UserManageDTO selectUser(String uniqId) {
    return userManageMapper.selectUser(uniqId);
  }

  @Transactional
  public void insertUser(UserManageDTO userDTO) {
    if (userDTO.getUniqId() == null) {
      userDTO.setUniqId("USRCNFRM_" + UUID.randomUUID().toString().substring(0, 11));
    }

    if (userDTO.getPassword() != null) {
      userDTO.setPassword(passwordEncoder.encode(userDTO.getPassword()));
    }

    userManageMapper.insertUser(userDTO);
  }

  @Transactional
  public void updateUser(UserManageDTO userDTO) {
    userManageMapper.updateUser(userDTO);
  }

  @Transactional
  public void deleteUser(String uniqId) {
    userManageMapper.deleteUser(uniqId);
  }

  public boolean checkIdDplct(String emplyrId) {
    return userManageMapper.checkIdDplct(emplyrId) > 0;
  }
}
