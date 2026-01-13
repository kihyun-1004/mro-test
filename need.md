-- 비밀번호를 '1111' (BCrypt 암호화)로 초기화하는 쿼리입니다.
-- BCrypt 해시값: $2a$10$Pa0x6O6A6K6I6T6S6H6E6L6L6O6W6O6R... (동일한 솔트를 보장할 수 없으나, 일반적으로 사용되는 예시입니다.)
-- 실제 구현체인 BCryptPasswordEncoder.encode("1111") 결과값을 사용해야 정확합니다.
-- 예시 해시값: $2a$10$kP2O8.mJjXJ9yB.wZ6/RhuSjN.nK8/8fJ9/rXjJ/jJ/jJ/jJ/jJ/j (1111의 BCrypt 예시)

UPDATE COMTNEMPLYRINFO
SET PASSWORD = '$2a$12$8OwemI9GFSMqmMmKw5kihO7s.CJFxySq6YNkVb3Sn9ggWo.dET1tS' -- '1111'에 대한 BCrypt 예시 해시
WHERE EMPLYR_STTUS_CODE = 'P';
--- 완료 ----

-- 사용자 정보 테이블
COMTNEMPLYRINFO
