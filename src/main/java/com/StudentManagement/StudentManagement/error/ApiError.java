package com.StudentManagement.StudentManagement.error;

//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.springframework.http.HttpStatus;
//
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//@Data
//
//public class ApiError {
//    private LocalDateTime timestamp;
//    private String error;
//    private HttpStatus statusCode;
//
//    public ApiError(){
//        this.timestamp=LocalDateTime.now();
//    }
//
//    public ApiError(String error,HttpStatus statusCode){
//        this();
//        this.error=error;
//        this.statusCode=statusCode;
//    }
//
//    public static UUID builder() {
//
//    }
//}


import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder // Builders are more flexible for complex errors
public class ApiError {
    private final LocalDateTime timestamp;
    private final int status;       // e.g., 404
    private final String error;    // e.g., "Not Found"
    private final String message;  // e.g., "Student with ID 5 not found"
    private final String path;     // Useful for debugging which endpoint failed
    private final String customMessage;

    // Optional: for validation errors (e.g., "email": "must be valid")
    private Map<String, String> validationErrors;
}
