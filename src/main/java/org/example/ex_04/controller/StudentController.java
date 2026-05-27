package org.example.ex_04.controller;

import lombok.RequiredArgsConstructor;

import org.example.ex_04.model.Student;
import org.example.ex_04.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    private static final Logger logger=
            LoggerFactory.getLogger(
                    StudentController.class
            );

    @GetMapping
    public ResponseEntity<?> getAll(){

        logger.info(
                "GET /api/students"
        );

        return ResponseEntity.ok(
                studentService.getAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable Long id
    ){

        logger.info(
                "GET /api/students/{}",
                id
        );

        return ResponseEntity.ok(
                studentService.getById(id)
        );
    }

    @PostMapping
    public ResponseEntity<?> add(
            @RequestBody Student student
    ){

        logger.info(
                "POST /api/students"
        );

        return ResponseEntity
                .status(
                        HttpStatus.CREATED
                )
                .body(
                        studentService.add(
                                student
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Student student
    ){

        logger.info(
                "PUT /api/students/{}",
                id
        );

        return ResponseEntity.ok(
                studentService.update(
                        id,
                        student
                )
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id
    ){

        logger.info(
                "DELETE /api/students/{}",
                id
        );

        studentService.delete(id);

        return ResponseEntity
                .noContent()
                .build();
    }

}