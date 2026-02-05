package com.Spring.DB_Fundamentals.Repository;

import com.Spring.DB_Fundamentals.Entity.MyEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MyRepo extends JpaRepository<MyEntity,Integer> {

    @Query("Select m from MyEntity m where m.age > :age AND m.address LIKE %:address%")
    List<MyEntity> findByAgeAndAdress(@Param("age") int age, @Param("address") String address);


    Optional<MyEntity> findByName(String name);

    @Modifying
    @Transactional
    @Query("Delete from MyEntity m where m.age > :age")
    void findByAgeGreaterThan(@Param("age") int age);
}
