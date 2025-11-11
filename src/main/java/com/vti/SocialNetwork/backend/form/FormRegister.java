package com.vti.SocialNetwork.backend.form;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.vti.SocialNetwork.backend.common.Gender;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FormRegister {
    private String firstName;

    private String lastName;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "Asia/Ho_Chi_Minh")
    private LocalDate dateOfBirth;

    private Gender gender;

    private String email;

    private String password;
}
