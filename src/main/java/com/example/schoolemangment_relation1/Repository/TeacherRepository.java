package com.example.schoolemangment_relation1.Repository;

import com.example.schoolemangment_relation1.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository <Teacher , Integer> {

    Teacher findTeacherById(Integer id);
}
