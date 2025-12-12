# API Documentation - Th?i Khóa Bi?u

Base URL: `http://localhost:8080/api`

---

## Response Format

T?t c? các API ??u tr? v? format:

```json
{
  "code": 1000,
  "message": "Success message",
  "result": {}
}
```

---

## 1. Years API - N?m h?c

### 1.1 T?o n?m h?c m?i
**POST** `/years`

**Request Body:**
```json
{
  "name": "2024-2025",
  "startDate": "2024-09-01",
  "endDate": "2025-06-30"
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Year created successfully",
  "result": {
    "id": 1,
    "name": "2024-2025",
    "startDate": "2024-09-01",
    "endDate": "2025-06-30",
    "createdAt": "2024-09-01T10:00:00",
    "updatedAt": "2024-09-01T10:00:00"
  }
}
```

### 1.2 L?y danh sách n?m h?c
**GET** `/years`

**Response:**
```json
{
  "code": 1000,
  "message": "Success",
  "result": [
    {
      "id": 1,
      "name": "2024-2025",
      "startDate": "2024-09-01",
      "endDate": "2025-06-30",
      "createdAt": "2024-09-01T10:00:00",
      "updatedAt": "2024-09-01T10:00:00"
    }
  ]
}
```

### 1.3 L?y chi ti?t n?m h?c
**GET** `/years/{id}`

### 1.4 C?p nh?t n?m h?c
**PUT** `/years/{id}`

**Request Body:**
```json
{
  "name": "2024-2025",
  "startDate": "2024-09-01",
  "endDate": "2025-06-30"
}
```

### 1.5 Xóa n?m h?c
**DELETE** `/years/{id}`

### 1.6 Tìm theo tên n?m h?c
**GET** `/years/name/{name}`

---

## 2. Semesters API - H?c k?

### 2.1 T?o h?c k? m?i
**POST** `/semesters`

**Request Body:**
```json
{
  "yearId": 1,
  "name": "H?c k? 1",
  "semesterNumber": 1,
  "semesterCurrent": 1,
  "startDate": "2024-09-01",
  "endDate": "2025-01-15"
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Semester created successfully",
  "result": {
    "id": 1,
    "yearId": 1,
    "yearName": "2024-2025",
    "name": "H?c k? 1",
    "semesterNumber": 1,
    "semesterCurrent": 1,
    "startDate": "2024-09-01",
    "endDate": "2025-01-15",
    "createdAt": "2024-09-01T10:00:00",
    "updatedAt": "2024-09-01T10:00:00"
  }
}
```

**Note:**
- `semesterNumber`: 1-3 (H?c k? 1, 2, ho?c 3)
- `semesterCurrent`: 1 = h?c k? hi?n t?i, 0 = không ph?i

### 2.2 L?y danh sách h?c k?
**GET** `/semesters`

### 2.3 L?y chi ti?t h?c k?
**GET** `/semesters/{id}`

### 2.4 C?p nh?t h?c k?
**PUT** `/semesters/{id}`

### 2.5 Xóa h?c k?
**DELETE** `/semesters/{id}`

### 2.6 L?y h?c k? theo n?m h?c
**GET** `/semesters/year/{yearId}`

### 2.7 L?y h?c k? hi?n t?i
**GET** `/semesters/current`

---

## 3. Grade Levels API - Kh?i l?p

### 3.1 T?o kh?i l?p m?i
**POST** `/grade-levels`

**Request Body:**
```json
{
  "name": "Kh?i 10",
  "code": "K10",
  "ord": 10
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Grade level created successfully",
  "result": {
    "id": 1,
    "name": "Kh?i 10",
    "code": "K10",
    "ord": 10,
    "createdAt": "2024-09-01T10:00:00",
    "updatedAt": "2024-09-01T10:00:00"
  }
}
```

### 3.2 L?y danh sách kh?i l?p
**GET** `/grade-levels`

### 3.3 L?y chi ti?t kh?i l?p
**GET** `/grade-levels/{id}`

### 3.4 C?p nh?t kh?i l?p
**PUT** `/grade-levels/{id}`

### 3.5 Xóa kh?i l?p
**DELETE** `/grade-levels/{id}`

### 3.6 Tìm theo mã kh?i
**GET** `/grade-levels/code/{code}`

---

## 4. Teachers API - Giáo viên

### 4.1 T?o giáo viên m?i
**POST** `/teachers`

**Request Body:**
```json
{
  "code": "GV001",
  "name": "Nguy?n V?n A",
  "email": "nva@school.com",
  "phone": "0123456789",
  "dob": "1985-05-15",
  "gender": "Nam",
  "address": "123 ???ng ABC, Qu?n 1, TP.HCM"
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Teacher created successfully",
  "result": {
    "id": 1,
    "code": "GV001",
    "name": "Nguy?n V?n A",
    "email": "nva@school.com",
    "phone": "0123456789",
    "dob": "1985-05-15",
    "gender": "Nam",
    "address": "123 ???ng ABC, Qu?n 1, TP.HCM",
    "createdAt": "2024-09-01T10:00:00",
    "updatedAt": "2024-09-01T10:00:00"
  }
}
```

**Gender Values:** `Nam`, `N?`, `Khác`

### 4.2 L?y danh sách giáo viên
**GET** `/teachers`

### 4.3 L?y chi ti?t giáo viên
**GET** `/teachers/{id}`

### 4.4 C?p nh?t giáo viên
**PUT** `/teachers/{id}`

### 4.5 Xóa giáo viên
**DELETE** `/teachers/{id}`

### 4.6 Tìm theo mã giáo viên
**GET** `/teachers/code/{code}`

### 4.7 Tìm theo tên giáo viên
**GET** `/teachers/search?name=Nguy?n`

---

## 5. Subjects API - Môn h?c

### 5.1 T?o môn h?c m?i
**POST** `/subjects`

**Request Body:**
```json
{
  "code": "TOAN10",
  "name": "Toán 10",
  "description": "Môn toán l?p 10"
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Subject created successfully",
  "result": {
    "id": 1,
    "code": "TOAN10",
    "name": "Toán 10",
    "description": "Môn toán l?p 10",
    "createdAt": "2024-09-01T10:00:00",
    "updatedAt": "2024-09-01T10:00:00"
  }
}
```

### 5.2 L?y danh sách môn h?c
**GET** `/subjects`

### 5.3 L?y chi ti?t môn h?c
**GET** `/subjects/{id}`

### 5.4 C?p nh?t môn h?c
**PUT** `/subjects/{id}`

### 5.5 Xóa môn h?c
**DELETE** `/subjects/{id}`

### 5.6 Tìm theo mã môn h?c
**GET** `/subjects/code/{code}`

---

## 6. Teacher Subjects API - Phân công gi?ng d?y

### 6.1 T?o phân công m?i
**POST** `/teacher-subjects`

**Request Body:**
```json
{
  "teacherId": 1,
  "subjectId": 1
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Teacher-Subject assignment created successfully",
  "result": {
    "id": 1,
    "teacherId": 1,
    "teacherCode": "GV001",
    "teacherName": "Nguy?n V?n A",
    "subjectId": 1,
    "subjectCode": "TOAN10",
    "subjectName": "Toán 10",
    "createdAt": "2024-09-01T10:00:00"
  }
}
```

### 6.2 L?y danh sách phân công
**GET** `/teacher-subjects`

### 6.3 L?y chi ti?t phân công
**GET** `/teacher-subjects/{id}`

### 6.4 Xóa phân công
**DELETE** `/teacher-subjects/{id}`

### 6.5 L?y môn h?c c?a giáo viên
**GET** `/teacher-subjects/teacher/{teacherId}`

### 6.6 L?y giáo viên d?y môn
**GET** `/teacher-subjects/subject/{subjectId}`

---

## 7. Classes API - L?p h?c

### 7.1 T?o l?p h?c m?i
**POST** `/classes`

**Request Body:**
```json
{
  "name": "10A1",
  "code": "10A1-2024",
  "gradeLevelId": 1,
  "teacherId": 1
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Class created successfully",
  "result": {
    "id": 1,
    "name": "10A1",
    "code": "10A1-2024",
    "gradeLevelId": 1,
    "gradeLevelName": "Kh?i 10",
    "teacherId": 1,
    "teacherName": "Nguy?n V?n A",
    "createdAt": "2024-09-01T10:00:00",
    "updatedAt": "2024-09-01T10:00:00"
  }
}
```

### 7.2 L?y danh sách l?p h?c
**GET** `/classes`

### 7.3 L?y chi ti?t l?p h?c
**GET** `/classes/{id}`

### 7.4 C?p nh?t l?p h?c
**PUT** `/classes/{id}`

### 7.5 Xóa l?p h?c
**DELETE** `/classes/{id}`

### 7.6 L?y l?p theo kh?i
**GET** `/classes/grade-level/{gradeLevelId}`

### 7.7 L?y l?p theo giáo viên ch? nhi?m
**GET** `/classes/teacher/{teacherId}`

---

## 8. Semester Class API - L?p theo h?c k?

### 8.1 Gán l?p cho h?c k?
**POST** `/semester-classes`

**Request Body:**
```json
{
  "semesterId": 1,
  "classId": 1
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Semester-Class assignment created successfully",
  "result": {
    "id": 1,
    "semesterId": 1,
    "semesterName": "H?c k? 1",
    "classId": 1,
    "className": "10A1",
    "createdAt": "2024-09-01T10:00:00"
  }
}
```

### 8.2 L?y danh sách
**GET** `/semester-classes`

### 8.3 L?y chi ti?t
**GET** `/semester-classes/{id}`

### 8.4 Xóa
**DELETE** `/semester-classes/{id}`

### 8.5 L?y l?p theo h?c k?
**GET** `/semester-classes/semester/{semesterId}`

### 8.6 L?y h?c k? theo l?p
**GET** `/semester-classes/class/{classId}`

---

## 9. Students API - H?c sinh

### 9.1 T?o h?c sinh m?i
**POST** `/students`

**Request Body:**
```json
{
  "code": "HS001",
  "name": "Tr?n Th? B",
  "dob": "2008-03-20",
  "gender": "N?",
  "email": "ttb@student.com",
  "phone": "0987654321",
  "address": "456 ???ng XYZ, Qu?n 2, TP.HCM"
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Student created successfully",
  "result": {
    "id": 1,
    "code": "HS001",
    "name": "Tr?n Th? B",
    "dob": "2008-03-20",
    "gender": "N?",
    "email": "ttb@student.com",
    "phone": "0987654321",
    "address": "456 ???ng XYZ, Qu?n 2, TP.HCM",
    "createdAt": "2024-09-01T10:00:00",
    "updatedAt": "2024-09-01T10:00:00"
  }
}
```

**Gender Values:** `Nam`, `N?`, `Khác`

### 9.2 L?y danh sách h?c sinh
**GET** `/students`

### 9.3 L?y chi ti?t h?c sinh
**GET** `/students/{id}`

### 9.4 C?p nh?t h?c sinh
**PUT** `/students/{id}`

### 9.5 Xóa h?c sinh
**DELETE** `/students/{id}`

### 9.6 Tìm theo mã h?c sinh
**GET** `/students/code/{code}`

---

## 10. Student Semester Classes API - H?c sinh theo l?p và h?c k?

### 10.1 Thêm h?c sinh vào l?p trong h?c k?
**POST** `/student-semester-classes`

**Request Body:**
```json
{
  "studentId": 1,
  "classId": 1,
  "semesterId": 1
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Student semester class created successfully",
  "result": {
    "id": 1,
    "studentId": 1,
    "studentCode": "HS001",
    "studentName": "Tr?n Th? B",
    "classId": 1,
    "className": "10A1",
    "semesterId": 1,
    "semesterName": "H?c k? 1"
  }
}
```

**Note:** M?i h?c sinh ch? ???c x?p vào 1 l?p trong 1 h?c k? (constraint: `unique_student_semester`)

### 10.2 L?y danh sách
**GET** `/student-semester-classes`

### 10.3 L?y chi ti?t
**GET** `/student-semester-classes/{id}`

### 10.4 Xóa h?c sinh kh?i l?p
**DELETE** `/student-semester-classes/{id}`

### 10.5 L?y l?p c?a h?c sinh
**GET** `/student-semester-classes/student/{studentId}`

### 10.6 L?y h?c sinh trong l?p
**GET** `/student-semester-classes/class/{classId}`

### 10.7 L?y h?c sinh theo h?c k?
**GET** `/student-semester-classes/semester/{semesterId}`

### 10.8 L?y h?c sinh theo l?p và h?c k?
**GET** `/student-semester-classes/class/{classId}/semester/{semesterId}`

---

## 11. Period Times API - Th?i gian ti?t h?c

### 11.1 T?o ti?t h?c m?i
**POST** `/period-times`

**Request Body:**
```json
{
  "periodNumber": 1,
  "startTime": "07:00:00",
  "endTime": "07:45:00"
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Period time created successfully",
  "result": {
    "id": 1,
    "periodNumber": 1,
    "startTime": "07:00:00",
    "endTime": "07:45:00"
  }
}
```

**Note:**
- `periodNumber`: 1-12 (ti?t h?c)
- `endTime` ph?i l?n h?n `startTime`

### 11.2 L?y danh sách ti?t h?c
**GET** `/period-times`

### 11.3 L?y chi ti?t ti?t h?c
**GET** `/period-times/{id}`

### 11.4 C?p nh?t ti?t h?c
**PUT** `/period-times/{id}`

### 11.5 Xóa ti?t h?c
**DELETE** `/period-times/{id}`

### 11.6 Tìm theo s? ti?t
**GET** `/period-times/period/{periodNumber}`

---

## 12. Schedules API - Th?i khóa bi?u

### 12.1 T?o l?ch h?c m?i
**POST** `/schedules`

**Request Body:**
```json
{
  "classId": 1,
  "subjectId": 1,
  "teacherId": 1,
  "semesterId": 1,
  "dayOfWeek": 2,
  "periodTimeId": 1,
  "room": 101
}
```

**Response:**
```json
{
  "code": 1000,
  "message": "Schedule created successfully",
  "result": {
    "id": 1,
    "classId": 1,
    "className": "10A1",
    "subjectId": 1,
    "subjectName": "Toán 10",
    "subjectCode": "TOAN10",
    "teacherId": 1,
    "teacherName": "Nguy?n V?n A",
    "teacherCode": "GV001",
    "semesterId": 1,
    "semesterName": "H?c k? 1",
    "dayOfWeek": 2,
    "periodTimeId": 1,
    "room": 101,
    "createdAt": "2024-09-01T10:00:00",
    "updatedAt": "2024-09-01T10:00:00"
  }
}
```

**Note:**
- `dayOfWeek`: 2=Th? 2, 3=Th? 3, 4=Th? 4, 5=Th? 5, 6=Th? 6, 7=Th? 7
- `periodTimeId`: ID c?a ti?t h?c (1-12)

### 12.2 L?y danh sách l?ch h?c
**GET** `/schedules`

### 12.3 L?y chi ti?t l?ch h?c
**GET** `/schedules/{id}`

### 12.4 C?p nh?t l?ch h?c
**PUT** `/schedules/{id}`

### 12.5 Xóa l?ch h?c
**DELETE** `/schedules/{id}`

### 12.6 L?y l?ch theo l?p
**GET** `/schedules/class/{classId}`

### 12.7 L?y l?ch theo giáo viên
**GET** `/schedules/teacher/{teacherId}`

### 12.8 L?y l?ch theo h?c k?
**GET** `/schedules/semester/{semesterId}`

### 12.9 L?y l?ch theo l?p và h?c k?
**GET** `/schedules/class/{classId}/semester/{semesterId}`

### 12.10 L?y l?ch theo giáo viên và h?c k?
**GET** `/schedules/teacher/{teacherId}/semester/{semesterId}`

### 12.11 L?y chi ti?t th?i khóa bi?u (v?i filter)
**GET** `/schedules/details?yearName=2024-2025&semesterId=1&classId=1`

**Query Parameters:**
- `yearName` (optional): Tên n?m h?c
- `semesterId` (optional): ID h?c k?
- `classId` (optional): ID l?p

---

## Error Codes

| Code | Meaning | HTTP Status |
|------|---------|-------------|
| 1000 | Success | 200 OK |
| 2001 | Year not found | 404 Not Found |
| 2002 | Year name already exists | 409 Conflict |
| 2003 | Invalid year dates | 400 Bad Request |
| 2101 | Semester not found | 404 Not Found |
| 2102 | Semester already exists | 409 Conflict |
| 2103 | Invalid semester dates | 400 Bad Request |
| 2104 | Invalid semester number | 400 Bad Request |
| 2201 | Subject not found | 404 Not Found |
| 2202 | Subject code already exists | 409 Conflict |
| 2301 | Teacher not found | 404 Not Found |
| 2302 | Teacher code already exists | 409 Conflict |
| 2303 | Teacher email already exists | 409 Conflict |
| 2401 | Teacher-Subject not found | 404 Not Found |
| 2402 | Teacher-Subject already exists | 409 Conflict |
| 2501 | Class not found | 404 Not Found |
| 2502 | Class already exists | 409 Conflict |
| 2503 | Invalid grade level | 400 Bad Request |
| 2601 | Student not found | 404 Not Found |
| 2602 | Student code already exists | 409 Conflict |
| 2603 | Student email already exists | 409 Conflict |
| 2701 | Student-Class not found | 404 Not Found |
| 2702 | Student-Class already exists | 409 Conflict |
| 2801 | Schedule not found | 404 Not Found |
| 2802 | Schedule slot conflict | 409 Conflict |
| 2803 | Teacher schedule conflict | 409 Conflict |
| 2804 | Invalid day of week | 400 Bad Request |
| 2805 | Invalid period number | 400 Bad Request |
| 2901 | Period time not found | 404 Not Found |
| 2902 | Period time already exists | 409 Conflict |
| 2903 | Invalid period time | 400 Bad Request |
| 3001 | Grade level not found | 404 Not Found |
| 3002 | Grade level already exists | 409 Conflict |
| 3101 | Student semester class not found | 404 Not Found |
| 3102 | Student semester class already exists | 409 Conflict |

---

## Constraints (Ràng bu?c)

### Schedule Constraints:
1. **unique_schedule_slot**: 1 l?p không th? có 2 ti?t trùng nhau trong cùng ngày và h?c k?
2. **unique_teacher_slot**: 1 giáo viên không th? d?y 2 l?p cùng lúc (cùng ngày, ti?t, h?c k?)
3. **unique_room_time**: 1 phòng ch? ch?a 1 l?p trong 1 ti?t (cùng ngày, h?c k?)

### Student Semester Class Constraints:
- **unique_student_semester**: 1 h?c sinh ch? ???c x?p vào 1 l?p trong 1 h?c k?

### Date Constraints:
- `endDate` ph?i l?n h?n `startDate`
- `semesterNumber`: 1-3
- `dayOfWeek`: 2-7 (Th? 2 ??n Th? 7)
- `periodNumber`: 1-12

### Gender Enum Values:
- `Nam`
- `N?`
- `Khác`

---

## Database Schema

### Tables:
1. **years** - N?m h?c
2. **semesters** - H?c k?
3. **grade_level** - Kh?i l?p
4. **teachers** - Giáo viên
5. **subjects** - Môn h?c
6. **teacher_subjects** - Phân công gi?ng d?y
7. **classes** - L?p h?c
8. **semester_class** - L?p theo h?c k?
9. **students** - H?c sinh
10. **student_semester_class** - H?c sinh theo l?p và h?c k?
11. **period_times** - Th?i gian ti?t h?c
12. **schedules** - Th?i khóa bi?u

---

## Sample Data Flow

### 1. Kh?i t?o h? th?ng:
```
1. T?o n?m h?c (POST /years)
2. T?o h?c k? (POST /semesters)
3. T?o kh?i l?p (POST /grade-levels)
4. T?o ti?t h?c (POST /period-times)
```

### 2. Qu?n lý giáo viên và môn h?c:
```
1. T?o giáo viên (POST /teachers)
2. T?o môn h?c (POST /subjects)
3. Phân công giáo viên d?y môn (POST /teacher-subjects)
```

### 3. Qu?n lý l?p h?c:
```
1. T?o l?p h?c (POST /classes)
2. Gán l?p vào h?c k? (POST /semester-classes)
```

### 4. Qu?n lý h?c sinh:
```
1. T?o h?c sinh (POST /students)
2. X?p h?c sinh vào l?p theo h?c k? (POST /student-semester-classes)
```

### 5. T?o th?i khóa bi?u:
```
1. T?o l?ch h?c cho t?ng l?p (POST /schedules)
```

