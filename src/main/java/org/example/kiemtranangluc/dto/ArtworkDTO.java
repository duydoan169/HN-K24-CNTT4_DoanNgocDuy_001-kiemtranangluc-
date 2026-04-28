package org.example.kiemtranangluc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArtworkDTO {
    @NotBlank(message = "Tên tác phẩm không được trống")
    @Length(min = 5, max = 150, message = "Tên tác phẩm không được quá 5-150 ký tự")
    private String title;

    @NotBlank(message = "Tên tác giả không được trống")
    private String artist;

    @NotNull(message = "Ngày sáng tác không được trống")
    @Past(message = "Ngày sáng tác không được ở trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
}
