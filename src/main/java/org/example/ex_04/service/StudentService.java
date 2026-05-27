package org.example.ex_04.service;

import lombok.RequiredArgsConstructor;
import org.example.ex_04.exception.StudentNotFoundException;
import org.example.ex_04.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private static final Logger logger=
            LoggerFactory.getLogger(
                    StudentService.class
            );

    private List<Student> students=
            new ArrayList<>();

    private Long currentId=1L;

    public List<Student> getAll(){

        return students;
    }

    public Student getById(Long id){

        return students.stream()
                .filter(
                        s->s.getId().equals(id)
                )
                .findFirst()
                .orElseThrow(
                        ()->{

                            logger.warn(
                                    "Student {} not found",
                                    id
                            );

                            return new StudentNotFoundException(id);
                        }
                );
    }

    public Student add(Student student){

        student.setId(currentId++);

        students.add(student);

        return student;
    }

    public Student update(
            Long id,
            Student newStudent
    ){

        Student old=getById(id);

        old.setStudentCode(
                newStudent.getStudentCode()
        );

        old.setFullName(
                newStudent.getFullName()
        );

        old.setMajor(
                newStudent.getMajor()
        );

        old.setGpa(
                newStudent.getGpa()
        );

        return old;
    }

    public void delete(Long id){

        students.remove(
                getById(id)
        );
    }

}