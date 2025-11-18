package com.j15.heu_db_design.repository;

import com.j15.heu_db_design.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // 声明这是一个 Repository Bean
public interface UserRepository extends JpaRepository<User, Integer> {
    // JpaRepository<实体类名, 主键类型>
    // Spring Data JPA 会自动提供 .save(), .findById(), .findAll(), .deleteById() 等方法
}