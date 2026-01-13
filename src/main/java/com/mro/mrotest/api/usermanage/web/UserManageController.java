package com.mro.mrotest.api.usermanage.web;

import com.mro.mrotest.api.usermanage.model.UserManageDTO;
import com.mro.mrotest.api.usermanage.model.UserSearchDTO;
import com.mro.mrotest.api.usermanage.service.UserManageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/usermanage")
@RequiredArgsConstructor
public class UserManageController {

  private final UserManageService userManageService;

  @GetMapping("/users")
  public ResponseEntity<Map<String, Object>> selectUserList(UserSearchDTO searchDTO) {
    return ResponseEntity.ok(userManageService.selectUserList(searchDTO));
  }

  @GetMapping("/users/{id}")
  public ResponseEntity<UserManageDTO> selectUser(@PathVariable String id) {
    return ResponseEntity.ok(userManageService.selectUser(id));
  }

  @PostMapping("/users")
  public ResponseEntity<Void> insertUser(@RequestBody UserManageDTO userDTO) {
    userManageService.insertUser(userDTO);
    return ResponseEntity.ok().build();
  }

  @PutMapping("/users/{id}")
  public ResponseEntity<Void> updateUser(@PathVariable String id, @RequestBody UserManageDTO userDTO) {
    userDTO.setUniqId(id);
    userManageService.updateUser(userDTO);
    return ResponseEntity.ok().build();
  }

  @DeleteMapping("/users/{id}")
  public ResponseEntity<Void> deleteUser(@PathVariable String id) {
    userManageService.deleteUser(id);
    return ResponseEntity.ok().build();
  }

  @GetMapping("/users/check-id")
  public ResponseEntity<Boolean> checkIdDplct(@RequestParam String emplyrId) {
    return ResponseEntity.ok(userManageService.checkIdDplct(emplyrId));
  }
}
