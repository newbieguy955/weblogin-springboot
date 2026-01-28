package com.weblogin.weblogin.repo;

import com.weblogin.weblogin.model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserInfoRepository extends JpaRepository<UserInfo, Long> {
}
