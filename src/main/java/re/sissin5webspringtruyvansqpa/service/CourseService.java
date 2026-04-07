package re.sissin5webspringtruyvansqpa.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import re.sissin5webspringtruyvansqpa.dto.CourseDTO;
import re.sissin5webspringtruyvansqpa.dto.CourseResponse;
import re.sissin5webspringtruyvansqpa.entity.Course;
import re.sissin5webspringtruyvansqpa.repositories.ICourse;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private ICourse iCourse;

    public CourseService(ICourse iCourse) {
        this.iCourse = iCourse;
    }



    // bai 1
    public Page<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {

        // ── Safety check: page không được âm ──────────────────────────
        if (page < 0) {
            page = 0;
        }

        String sortField = (sortBy == null || sortBy.isBlank()) ? "id" : sortBy;


        Sort sort = Sort.by(direction, sortField);


        Pageable pageable = PageRequest.of(page, size, sort);

        // ── Truy vấn DB → Page<Course>
        Page<Course> coursePage = iCourse.findAll(pageable);

        // ── Map Page<Course> → Page<CourseResponse> dùng kỹ thuật .map()
      // return coursePage.map(course -> CourseResponse.fromEntity(course));
        return coursePage.map(CourseResponse::fromEntity);
    }


    public Page<Course> findbypage(Pageable  pageable) {
      //  Pageable pageable = PageRequest.of(pageNumber , pageSize);
        return iCourse.findAll(pageable);
    }
    // filed ; truong sap sep
    //order chiều săp xếp
    public List<Course> findAllSort(String filed ,String order ) {
    // sort
    Sort sort;
       if (order.equalsIgnoreCase("asc")) {
           sort= Sort.by(filed).ascending();
      }
       else {
           sort =Sort.by(filed).descending();
       }
       return iCourse.findAll(sort);
    }
    public List<Course> findbystrat(String start) {
        return iCourse.findbystats(start);
    }
    public List<Course> deletebystatus(String status) {
        // 1. Tìm danh sách cần xóa
        List<Course> courses = iCourse.findbystats(status);

        if (courses.isEmpty()) {
            return Collections.emptyList();
        }

        iCourse.deleteAll(courses);

        return courses;
    }
    public List<CourseDTO> findbytitleandstatus() {
        return iCourse.getCous();
    }
}
