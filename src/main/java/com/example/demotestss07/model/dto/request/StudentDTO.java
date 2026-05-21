package com.example.demotestss07.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentDTO {
    @NotBlank(message = "Ten sinh vien khong duoc de trong")
    private String name;

    @Min(message = "Tuoi  khong duoc <18 tuoi", value = 18)
    private int age;

    @NotBlank(message = "Nhap emaill hop le")
    private String email;
}
