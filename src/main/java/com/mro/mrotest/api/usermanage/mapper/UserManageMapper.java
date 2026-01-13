package com.mro.mrotest.api.usermanage.mapper;

import com.mro.mrotest.api.usermanage.model.UserManageDTO;
import com.mro.mrotest.api.usermanage.model.UserSearchDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserManageMapper {
  List<UserManageDTO> selectUserList(UserSearchDTO searchDTO);

  int selectUserListTotCnt(UserSearchDTO searchDTO);

  UserManageDTO selectUser(String uniqId);

  void insertUser(UserManageDTO userDTO);

  void updateUser(UserManageDTO userDTO);

  void deleteUser(String uniqId);

  int checkIdDplct(String emplyrId);
}
