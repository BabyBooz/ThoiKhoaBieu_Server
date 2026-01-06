package com.thoikhoabiet.webRest.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum EnumCode {
  USER_FIRSTNAME(1002,"First Name at least 3 characters!", HttpStatus.BAD_REQUEST),
  USER_EXISTED(1001,"User existed",HttpStatus.FOUND),
  USER_NOT_EXISTED(1003,"User not existed",HttpStatus.NOT_FOUND),
  PRODUCT_NOT_EXISTED(1003,"Product not existed",HttpStatus.NOT_FOUND),
  UNAUTHENTICATED(1004,"Unauthenticated",HttpStatus.UNAUTHORIZED),
  UNAUTHORIZED(1005,"You do not have permission",HttpStatus.FORBIDDEN),
  USER_EMAIL_EXISTED(1006,"Email user existed",HttpStatus.FOUND),
  WRONG_PASSWORD(1007,"Wrong Password please input again!",HttpStatus.UNAUTHORIZED),
  EMAIL_ALREADY_EXISTS(1008, "Email already exists", HttpStatus.CONFLICT),
  INVALID_AUTHENTICATION(1009, "Invalid username or password", HttpStatus.UNAUTHORIZED),
  INVALID_TOKEN(1010, "Invalid token", HttpStatus.UNAUTHORIZED),
  LOGOUT(1011, "You have been logged out", HttpStatus.UNAUTHORIZED),
  OutOfToken(1011, "Token is out of date", HttpStatus.UNAUTHORIZED),
  CATEGORY_NOT_EXISTED(1012, "Category not existed", HttpStatus.NOT_FOUND),

  // Year
  YEAR_NOT_FOUND(2001, "Year not found", HttpStatus.NOT_FOUND),
  YEAR_NAME_EXISTS(2002, "Year name already exists", HttpStatus.CONFLICT),
  YEAR_INVALID_DATES(2003, "End date must be after start date", HttpStatus.BAD_REQUEST),

  // Semester
  SEMESTER_NOT_FOUND(2101, "Semester not found", HttpStatus.NOT_FOUND),
  SEMESTER_EXISTS(2102, "Semester already exists for this year", HttpStatus.CONFLICT),
  SEMESTER_INVALID_DATES(2103, "End date must be after start date", HttpStatus.BAD_REQUEST),
  SEMESTER_INVALID_NUMBER(2104, "Semester number must be between 1 and 3", HttpStatus.BAD_REQUEST),

  // Subject
  SUBJECT_NOT_FOUND(2201, "Subject not found", HttpStatus.NOT_FOUND),
  SUBJECT_CODE_EXISTS(2202, "Subject code already exists", HttpStatus.CONFLICT),

  // Teacher
  TEACHER_NOT_FOUND(2301, "Teacher not found", HttpStatus.NOT_FOUND),
  TEACHER_CODE_EXISTS(2302, "Teacher code already exists", HttpStatus.CONFLICT),
  TEACHER_EMAIL_EXISTS(2303, "Teacher email already exists", HttpStatus.CONFLICT),

  // TeacherSubject
  TEACHER_SUBJECT_NOT_FOUND(2401, "Teacher-Subject assignment not found", HttpStatus.NOT_FOUND),
  TEACHER_SUBJECT_EXISTS(2402, "Teacher already assigned to this subject", HttpStatus.CONFLICT),

  // Class
  CLASS_NOT_FOUND(2501, "Class not found", HttpStatus.NOT_FOUND),
  CLASS_EXISTS(2502, "Class already exists for this semester", HttpStatus.CONFLICT),
  CLASS_INVALID_GRADE(2503, "Grade level must be between 1 and 12", HttpStatus.BAD_REQUEST),

  // Student
  STUDENT_NOT_FOUND(2601, "Student not found", HttpStatus.NOT_FOUND),
  STUDENT_CODE_EXISTS(2602, "Student code already exists", HttpStatus.CONFLICT),
  STUDENT_CODE_NOT_SAME(2603, "Can not update code student", HttpStatus.NOT_FOUND),
  STUDENT_EMAIL_EXISTS(2604, "Student email already exists", HttpStatus.CONFLICT),
  STUDENT_CODE_NOT_NULL(2605, "Student code must not be null", HttpStatus.BAD_REQUEST),
  STUDENT_EMAIL_NOT_NULL(2606, "Student email not null", HttpStatus.CONFLICT),
  // StudentClass
  STUDENT_CLASS_NOT_FOUND(2701, "Student-Class assignment not found", HttpStatus.NOT_FOUND),
  STUDENT_CLASS_EXISTS(2702, "Student already assigned to this class", HttpStatus.CONFLICT),

  // Schedule
  SCHEDULE_NOT_FOUND(2801, "Schedule not found", HttpStatus.NOT_FOUND),
  SCHEDULE_SLOT_CONFLICT(2802, "Schedule slot already taken for this class", HttpStatus.CONFLICT),
  SCHEDULE_TEACHER_CONFLICT(2803, "Teacher already has a schedule at this time", HttpStatus.CONFLICT),
  SCHEDULE_INVALID_DAY(2804, "Day of week must be between 2 and 7", HttpStatus.BAD_REQUEST),
  SCHEDULE_INVALID_PERIOD(2805, "Period number must be between 1 and 12", HttpStatus.BAD_REQUEST),

  // PeriodTime
  PERIOD_TIME_NOT_FOUND(2901, "Period time not found", HttpStatus.NOT_FOUND),
  PERIOD_TIME_EXISTS(2902, "Period number already exists", HttpStatus.CONFLICT),
  PERIOD_TIME_INVALID(2903, "End time must be after start time", HttpStatus.BAD_REQUEST),

  // GradeLevel
  GRADE_LEVEL_NOT_FOUND(3001, "Grade level not found", HttpStatus.NOT_FOUND),
  GRADE_LEVEL_EXISTS(3002, "Grade level code already exists", HttpStatus.CONFLICT),

  // StudentSemesterClass
  STUDENT_SEMESTER_CLASS_NOT_FOUND(3101, "Student semester class not found", HttpStatus.NOT_FOUND),
  STUDENT_SEMESTER_CLASS_EXISTS(3102, "Student already assigned to a class in this semester", HttpStatus.CONFLICT),


  // Semester Class Teacher
  SEMESTER_CLASS_TEACHER_NOT_FOUND(3101, "Semester class teacher not found", HttpStatus.NOT_FOUND),

  // Room
  ROOM_NOT_FOUND(3201, "Room not found", HttpStatus.NOT_FOUND),
  ROOM_EXISTS(3202, "Room code already exists", HttpStatus.CONFLICT);

  private int code;
  private String message;
  private HttpStatusCode statusCode;
}
