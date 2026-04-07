package re.sissin5webspringtruyvansqpa.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PageResponse<T> {

    private List<T> items;       // danh sách phần tử của trang hiện tại
    private int page;            // trang hiện tại (0-based)
    private int size;            // số phần tử mỗi trang
    private long totalItems;     // tổng số phần tử trong DB
    private int totalPages;      // tổng số trang
    private boolean isLast;      // đây có phải trang cuối không

    /**
     * Static factory: tạo PageResponse từ một Page<T> của Spring
     * Dùng khi T của Page và T của PageResponse là cùng kiểu
     */
    public static <T> PageResponse<T> from(Page<T> page) {
        return new PageResponse<>(
                page.getContent(),          // List<T> items
                page.getNumber(),           // số trang hiện tại
                page.getSize(),             // size mỗi trang
                page.getTotalElements(),    // tổng phần tử
                page.getTotalPages(),       // tổng trang
                page.isLast()              // có phải trang cuối không
        );
    }
}
