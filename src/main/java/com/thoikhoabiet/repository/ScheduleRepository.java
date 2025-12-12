package com.thoikhoabiet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.thoikhoabiet.domain.Schedule;
import com.thoikhoabiet.service.dto.response.ScheduleDetailResponse;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Integer> {

    List<Schedule> findByClassEntityId(Integer classId);

    List<Schedule> findByTeacherId(Integer teacherId);

    List<Schedule> findBySemesterId(Integer semesterId);

    List<Schedule> findByClassEntityIdAndSemesterId(Integer classId, Integer semesterId);

    List<Schedule> findByTeacherIdAndSemesterId(Integer teacherId, Integer semesterId);


    boolean existsByClassEntityIdAndDayOfWeekAndPeriodTimeIdAndSemesterId(
            Integer classId, Byte dayOfWeek, Integer periodTimeId, Integer semesterId);

    boolean existsByTeacherIdAndDayOfWeekAndPeriodTimeIdAndSemesterId(
            Integer teacherId, Byte dayOfWeek, Integer periodTimeId, Integer semesterId);

    @Query(value = "SELECT " +
           "c.name as className, " +
           "sb.name as subjectName, " +
           "t.name as teacherName, " +
           "sm.name as semesterName, " +
           "s.day_of_week as dayOfWeek, " +
           "s.period_times_id as periodNumber, " +
           "s.room as room, " +
           "y.name as yearName " +
           "FROM schedules s " +
           "JOIN classes c ON s.class_id = c.id " +
           "JOIN subjects sb ON s.subject_id = sb.id " +
           "JOIN teachers t ON s.teacher_id = t.id " +
           "JOIN semesters sm ON s.semester_id = sm.id " +
           "JOIN years y ON y.id = sm.year_id " +
           "WHERE (:yearName IS NULL OR y.name = :yearName) " +
           "AND (:semesterId IS NULL OR sm.id = :semesterId) " +
           "AND (:classId IS NULL OR c.id = :classId)",
           nativeQuery = true)
    List<ScheduleDetailResponse> findScheduleDetails(
            @Param("yearName") String yearName,
            @Param("semesterId") Integer semesterId,
            @Param("classId") Integer classId
    );
}
