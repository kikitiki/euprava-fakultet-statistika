package com.euprava.fakultet_service.service;

import com.euprava.fakultet_service.dto.ExamRegistrationRequest;
import com.euprava.fakultet_service.dto.ExamRegistrationResponse;
import com.euprava.fakultet_service.execption.BusinessRuleException;
import com.euprava.fakultet_service.execption.ResourceNotFoundException;
import com.euprava.fakultet_service.model.*;
import com.euprava.fakultet_service.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ExamRegistrationService {
    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final SubjectEnrollmentRepository subjectEnrollmentRepository;
    private final ExamRegistrationRepository examRegistrationRepository;
    private final ExamResultRepository examResultRepository;

    public ExamRegistrationService(StudentRepository studentRepository,
                                   ExamRepository examRepository,
                                   EnrollmentRepository enrollmentRepository,
                                   SubjectEnrollmentRepository subjectEnrollmentRepository,
                                   ExamRegistrationRepository examRegistrationRepository,
                                   ExamResultRepository examResultRepository) {
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.subjectEnrollmentRepository = subjectEnrollmentRepository;
        this.examRegistrationRepository = examRegistrationRepository;
        this.examResultRepository = examResultRepository;
    }

    @Transactional
    public ExamRegistrationResponse registarExam(ExamRegistrationRequest request){

        // 1. Validacija ulaznih podataka
        if (request.getStudentId() == null
            || request.getExamId() == null
            || request.getStudentId() <= 0
            || request.getExamId() <= 0 ){
            throw new BusinessRuleException(
                    "Student ID i exam ID moraju biti validni!");
        }

        // 2. Provera da li student postoji
        Student student = studentRepository
                .findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student nije pronadjen!"));

        // 3. Provera da li ispit postoji
        Exam exam = examRepository
                .findById(request.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Ispit nije pronadjen."));

        LocalDateTime now = LocalDateTime.now();

        ExamPeriod examPeriod = exam.getExamPeriod();
        Subject subject = exam.getSubject();

        // 4. Provera perioda prijave ispita
        if (now.isBefore(examPeriod.getRegistrationStart())
                || now.isAfter(examPeriod.getRegistrationEnd())
        ) {
            throw new BusinessRuleException(
                    "Prijava ispita trenutno nije dozvoljena! ");
        }

        // 5. Provera da li je ispit vec poceo
        if (!now.isBefore(exam.getStartTime())){
            throw new BusinessRuleException(
                    "Ispit je vec poceo ili je zavrsen!");
        }

        // 6. Pronalazenje aktuelnog upisa studenta

        Enrollment enrollment = enrollmentRepository
                .findFirstByStudentIdOrderByAcademicYearDesc(
                        student.getId())
                .orElseThrow(() -> new BusinessRuleException(
                        "Student nema evidentiran upis!"));

        // 7. Provera da li je student upisao predmet

        boolean subjectEnrolled = subjectEnrollmentRepository
                .existsByEnrollmentIdAndSubjectId(
                        enrollment.getId(),
                        subject.getId());

        if(!subjectEnrolled){
            throw new BusinessRuleException(
                    "Student nije upisao ovaj predmet.");
        }

        // 8. Provera da li je predmet vec polozen

        boolean alreadyPassed = examResultRepository
                .existsByExamRegistrationStudentIdAndExamRegistrationExamSubjectIdAndStatus(
                        student.getId(),
                        subject.getId(),
                        ExamResultStatus.PASSED);

        if (alreadyPassed) {
            throw new BusinessRuleException(
                    "Student je vec polozio ovaj predmet!");
        }

        // 9. Provera duple prijave ispita

        boolean alreadyRegistered = examRegistrationRepository
                .existsByStudentIdAndExamId(
                        student.getId(),
                        exam.getId());

        if (alreadyRegistered){
            throw new BusinessRuleException(
                    "Student je vec prijavio ispit!");
        }

        // 10. Kreiranje prijave ispita

        ExamRegistration registration = new ExamRegistration();

        registration.setStudent(student);
        registration.setExam(exam);
        registration.setRegistrationDate(now);

        // 11. Cuvanje prijave u bazi

        ExamRegistration savedRegistration =
                examRegistrationRepository.save(registration);

        // 12. Kreiranje odgovora

        return new ExamRegistrationResponse(
                savedRegistration.getId(),
                student.getId(),
                student.getFirstName() + " "  + student.getLastName(),
                exam.getId(),
                subject.getName(),
                examPeriod.getName(),
                exam.getStartTime(),
                savedRegistration.getRegistrationDate(),
                "Ispit je uspesno prijavljen!"

        );
    }
}
