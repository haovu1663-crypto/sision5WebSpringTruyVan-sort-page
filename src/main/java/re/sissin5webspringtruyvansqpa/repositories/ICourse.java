package re.sissin5webspringtruyvansqpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import re.sissin5webspringtruyvansqpa.dto.CourseDTO;
import re.sissin5webspringtruyvansqpa.entity.Course;

import java.util.List;

@Repository
public interface ICourse extends JpaRepository<Course, Integer> {
// tao câu truy vấn riêng
    // nativeQuery = true -> thần truy vấn kiểu sql
    // nativeQuery = fale -> truy vấn kiểu jpql

 @Query("SELECT k FROM Course k WHERE k.strat LIKE CONCAT('%',:key,'%')")
    List<Course> findbystats (@Param("key") String stast);

    // nếu query là kiêu insert,update,delete thì phải thêm  transaction
    @Transactional
    @Modifying
    @Query("DELETE FROM Course k WHERE k.strat = :key")
    int deletebystatus(@Param("key") String stast);

    // dùng DTO projection để lấy ra cacs thông tin cần thiết
    @Query("SELECT new re.sissin5webspringtruyvansqpa.dto.CourseDTO(c.strat,c.title) from Course c")
    List<CourseDTO> getCous();

}
