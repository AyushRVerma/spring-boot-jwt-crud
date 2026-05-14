//package com.crud.CRUD.DTO;
//
//import jakarta.validation.constraints.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//
//public class Regreq {
//
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    private Long id;
//
//    @NotBlank(message = "Username cannot be empty")
//   private String username;
//
//    @Min(value=19 , message= " Age must be greater than or equal to 19")
//    @Max(value=59, message ="Age must be less than or equal to 47")
//   private int age;
//
//
//    @NotBlank(message = "Gender cannot be empty")
//   private String gender;
//
//
//    @NotBlank(message = "Email cannot be empty")
//    @Email(message = "Please provide a valid email")
//   private String email;
//
//
//    @NotNull(message = "Contact number cannot be empty")
//    @Positive(message = "Contact number must be a valid positive number")
////    @Column(name = "contact_no")
//   private Long contactNo;
//
//    @NotBlank(message = "Department cannot be empty")
//   private String department;
//
////    private String username;
//@NotBlank(message = "Password cannot be empty")
//@Size(min = 8, message = "Password must be at least 8 characters")
//    private String password;
//
//
//
//}
//
//
