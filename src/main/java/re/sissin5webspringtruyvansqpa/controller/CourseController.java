package re.sissin5webspringtruyvansqpa.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.sissin5webspringtruyvansqpa.dto.CourseDTO;
import re.sissin5webspringtruyvansqpa.dto.CourseResponse;
import re.sissin5webspringtruyvansqpa.entity.Course;
import re.sissin5webspringtruyvansqpa.repositories.ICourse;
import re.sissin5webspringtruyvansqpa.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/sion5/course")
public class CourseController {
private CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // bài 1
    @GetMapping("/bai1")
    public ResponseEntity<?> getCoureseRespone( @RequestParam(defaultValue = "0") int page,
                                               @RequestParam(defaultValue = "10") int size,
                                               @RequestParam(required = false) String sortBy,                        // không bắt buộc
                                               @RequestParam(defaultValue = "DESC") Sort.Direction direction      ){
        Page<CourseResponse> n = courseService.getPagedCourses(page,size,sortBy,direction);
        if(n.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(n,HttpStatus.OK);

    }
    @GetMapping
    public ResponseEntity<?> getAllbypage(
//            @RequestParam(defaultValue = "0") int pageNumber,
//            @RequestParam(defaultValue = "5") int pageSize
            @PageableDefault(page=0,size = 3,sort={"id"},direction = Sort.Direction.ASC ) Pageable  pageable
            ) {
        Page<Course> courses = courseService.findbypage(pageable);
        if(courses.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }
    @GetMapping("/sort")
    public ResponseEntity<?>getAllsort(@RequestParam (defaultValue = "id") String filed , @RequestParam(defaultValue = "ASC") String order){
        List<Course> courses = courseService.findAllSort(filed,order);
        if(courses.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }
    @GetMapping("/query")
    public ResponseEntity<?> getbystaus(@RequestParam String status){
        List<Course>  courses= courseService.findbystrat(status);
    if(courses.isEmpty()){
        return ResponseEntity.notFound().build();
    }
    return new ResponseEntity<>(courses, HttpStatus.OK);
    }
    @DeleteMapping("/status")
    public ResponseEntity<?> deletebystatus(@RequestParam String status) {
        List<Course> deleted = courseService.deletebystatus(status);
        if (deleted.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(deleted, HttpStatus.OK);
    }
    @GetMapping("/getcourse")
    public ResponseEntity<?> getcourse(){
        List<CourseDTO> lists = courseService.findbytitleandstatus();
        if(lists.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(lists, HttpStatus.OK);
    }
}
