package sesson13_bai4.ptit_cntt1_it210_session13_bai4.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "medicine_ss13") // Cấu hình để tên bảng khác tên Class
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Medicine {

    // cấu hình khóa chính
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Cấu hình cho khóa chính tự động tăng
    private Long id;

    @Column(name = "name") // Cấu hình cột
    private String name;

    @Column(name = "unit")
    private String unit;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;
}
