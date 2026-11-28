
package com.student.studentmanagementsystem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query("SELECT s FROM Student s ORDER BY " +
            "(s.programmingScore + s.mathematicsScore) / 2 DESC")
    List<Student> findMeritList();
}
