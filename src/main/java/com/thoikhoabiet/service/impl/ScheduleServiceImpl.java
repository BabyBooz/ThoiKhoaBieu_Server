package com.thoikhoabiet.service.impl;

import com.thoikhoabiet.domain.*;
import com.thoikhoabiet.repository.*;
import com.thoikhoabiet.service.ScheduleService;
import com.thoikhoabiet.service.dto.response.ScheduleDetailResponse;
import com.thoikhoabiet.webRest.exception.AppException;
import com.thoikhoabiet.webRest.exception.EnumCode;
import com.thoikhoabiet.service.dto.request.ScheduleRequest;
import com.thoikhoabiet.service.dto.response.ScheduleResponse;
import com.thoikhoabiet.service.mapper.ScheduleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final ClassRepository classRepository;
    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;
    private final SemesterRepository semesterRepository;
    private final PeriodTimeRepository periodTimeRepository;
    private final ScheduleMapper scheduleMapper;
    private final RoomRepository roomRepository;
    private final SemesterClassTeacherRepository semesterClassTeacherRepository;

    @Override
    public ScheduleResponse create(ScheduleRequest request) {
        validateScheduleRequest(request);

        SemesterClassTeacher semesterClassTeacher = semesterClassTeacherRepository.findById(request.getSemesterClassTeacherId())
                .orElseThrow(() -> new AppException(EnumCode.CLASS_NOT_FOUND));

        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new AppException(EnumCode.SUBJECT_NOT_FOUND));

        Teacher teacher = teacherRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new AppException(EnumCode.TEACHER_NOT_FOUND));

        Semester semester = semesterRepository.findById(request.getSemesterId())
                .orElseThrow(() -> new AppException(EnumCode.SEMESTER_NOT_FOUND));

        PeriodTime periodTime = periodTimeRepository.findById(request.getPeriodTimeId())
                .orElseThrow(() -> new AppException(EnumCode.PERIOD_TIME_NOT_FOUND));

        Room room = roomRepository.findById(request.getSemesterClassTeacherId())
                .orElseThrow(() -> new AppException(EnumCode.ROOM_NOT_FOUND));
        // Check for class schedule conflict
//        if (scheduleRepository.existsByClassEntityIdAndDayOfWeekAndPeriodTimeIdAndSemesterId(
//                request.getSemesterClassTeacherId(), request.getDayOfWeek(), request.getPeriodTimeId(), request.getSemesterId())) {
//            throw new AppException(EnumCode.SCHEDULE_SLOT_CONFLICT);
//        }

        // Check for teacher schedule conflict
        if (scheduleRepository.existsByTeacherIdAndDayOfWeekAndPeriodTimeIdAndSemesterId(
                request.getTeacherId(), request.getDayOfWeek(), request.getPeriodTimeId(), request.getSemesterId())) {
            throw new AppException(EnumCode.SCHEDULE_TEACHER_CONFLICT);
        }
        Schedule schedule = scheduleMapper.simpleToEntity(request);
        schedule.setSemesterClassTeacher(semesterClassTeacher);
        schedule.setSubject(subject);
        schedule.setTeacher(teacher);
        schedule.setSemester(semester);
        schedule.setPeriodTime(periodTime);
        schedule.setRoom(room);
        schedule = scheduleRepository.save(schedule);
        return scheduleMapper.toResponse(schedule);
    }

    @Override
    public ScheduleResponse update(Integer id, ScheduleRequest request) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.SCHEDULE_NOT_FOUND));

        validateScheduleRequest(request);

        SemesterClassTeacher semesterClassTeacher = semesterClassTeacherRepository.findById(request.getSemesterClassTeacherId())
                .orElseThrow(() -> new AppException(EnumCode.CLASS_NOT_FOUND));

        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new AppException(EnumCode.SUBJECT_NOT_FOUND));

        Teacher teacher = teacherRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new AppException(EnumCode.TEACHER_NOT_FOUND));

        Semester semester = semesterRepository.findById(request.getSemesterId())
                .orElseThrow(() -> new AppException(EnumCode.SEMESTER_NOT_FOUND));

        PeriodTime periodTime = periodTimeRepository.findById(request.getPeriodTimeId())
                .orElseThrow(() -> new AppException(EnumCode.PERIOD_TIME_NOT_FOUND));

        // Check for class schedule conflict (excluding current schedule)
        if (!schedule.getDayOfWeek().equals(request.getDayOfWeek()) ||
            !schedule.getPeriodTime().getId().equals(request.getPeriodTimeId()) ||
            !schedule.getSemester().getId().equals(request.getSemesterId())) {

//            if (scheduleRepository.existsByClassEntityIdAndDayOfWeekAndPeriodTimeIdAndSemesterId(
//                    request.getSemesterClassTeacherId(), request.getDayOfWeek(), request.getPeriodTimeId(), request.getSemesterId())) {
//                throw new AppException(EnumCode.SCHEDULE_SLOT_CONFLICT);
//            }
        }

        // Check for teacher schedule conflict (excluding current schedule)
        if (!schedule.getTeacher().getId().equals(request.getTeacherId()) ||
            !schedule.getDayOfWeek().equals(request.getDayOfWeek()) ||
            !schedule.getPeriodTime().getId().equals(request.getPeriodTimeId()) ||
            !schedule.getSemester().getId().equals(request.getSemesterId())) {

            if (scheduleRepository.existsByTeacherIdAndDayOfWeekAndPeriodTimeIdAndSemesterId(
                    request.getTeacherId(), request.getDayOfWeek(), request.getPeriodTimeId(), request.getSemesterId())) {
                throw new AppException(EnumCode.SCHEDULE_TEACHER_CONFLICT);
            }
        }
        Schedule scheduleDto = scheduleMapper.simpleToEntity(request);
        scheduleDto.setSemesterClassTeacher(semesterClassTeacher);
        scheduleDto.setSubject(subject);
        scheduleDto.setTeacher(teacher);
        scheduleDto.setSemester(semester);
        scheduleDto.setPeriodTime(periodTime);
        schedule = scheduleRepository.save(scheduleDto);
        return scheduleMapper.toResponse(schedule);
    }

    @Override
    public void delete(Integer id) {
        if (!scheduleRepository.existsById(id)) {
            throw new AppException(EnumCode.SCHEDULE_NOT_FOUND);
        }
        scheduleRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public ScheduleResponse getById(Integer id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new AppException(EnumCode.SCHEDULE_NOT_FOUND));
        return scheduleMapper.toResponse(schedule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScheduleResponse> getAll() {
        return scheduleRepository.findAll().stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    @Transactional(readOnly = true)
    public List<ScheduleResponse> getByTeacherId(Integer teacherId) {
        return scheduleRepository.findByTeacherId(teacherId).stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScheduleResponse> getBySemesterId(Integer semesterId) {
        return scheduleRepository.findBySemesterId(semesterId).stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScheduleResponse> getByTeacherIdAndSemesterId(Integer teacherId, Integer semesterId) {
        return scheduleRepository.findByTeacherIdAndSemesterId(teacherId, semesterId).stream()
                .map(scheduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ScheduleDetailResponse> getScheduleDetails(String yearName, Integer semesterId,
        Integer classId) {
        return scheduleRepository.findScheduleDetails(yearName, semesterId, classId);
    }

    private void validateScheduleRequest(ScheduleRequest request) {
        if (request.getDayOfWeek() < 2 || request.getDayOfWeek() > 7) {
            throw new AppException(EnumCode.SCHEDULE_INVALID_DAY);
        }
        if (request.getPeriodTimeId() < 1 || request.getPeriodTimeId() > 12) {
            throw new AppException(EnumCode.SCHEDULE_INVALID_PERIOD);
        }
    }
}

