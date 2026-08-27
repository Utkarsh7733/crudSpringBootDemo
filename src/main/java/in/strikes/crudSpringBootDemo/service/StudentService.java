package in.strikes.crudSpringBootDemo.service;

import in.strikes.crudSpringBootDemo.entity.Student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class StudentService {
// Here in this class my work is to listen End Points
//  Logic
// Store key value pairs in DB using postman
// send response back to client
    StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student createStudent( Student studentReq) {
        System.out.println("Service");
       Student studentResp =  studentRepository.saveStudent(studentReq);
       return studentResp;
    }
}
