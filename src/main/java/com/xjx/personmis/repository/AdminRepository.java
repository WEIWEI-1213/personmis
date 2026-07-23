package com.xjx.personmis.repository;
import com.xjx.personmis.entity.UserEntity;
import org.springframework.stereotype.Repository;
@Repository
public interface AdminRepository {
    UserEntity login(UserEntity buser);
}
