package re.sissin5webspringtruyvansqpa.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import re.sissin5webspringtruyvansqpa.entity.Course;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CourseResponse {
    private int id;
    private String title;
    private String strat;
    private String instructorName; // lấy thêm tên instructor nếu có

    // Static factory method: map từ Course entity → CourseResponse
    public static CourseResponse fromEntity(Course course) {
        CourseResponse dto = new CourseResponse();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setStrat(course.getStrat());
        // kiểm tra null để tránh NullPointerException khi instructor chưa được set
        if (course.getInstructor() != null) {
            dto.setInstructorName(course.getInstructor().getName());
        }
        return dto;
    }
}
