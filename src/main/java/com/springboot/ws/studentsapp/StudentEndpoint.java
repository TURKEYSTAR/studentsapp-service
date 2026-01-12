package com.springboot.ws.studentsapp;

import io.spring.guides.studentws.*;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class StudentEndpoint {

    private static final String NAMESPACE_URI = "https://spring.io/guides/studentws";

    private final StudentService service;

    public StudentEndpoint(StudentService service) {
        this.service = service;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSizeRequest")
    @ResponsePayload
    public GetSizeResponse getSize() {
        GetSizeResponse response = new GetSizeResponse();
        response.setSize(service.getSize());
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getMoyenneRequest")
    @ResponsePayload
    public GetMoyenneResponse getMoyenne(@RequestPayload GetMoyenneRequest request) {
        GetMoyenneResponse response = new GetMoyenneResponse();
        response.setMoyenne(
                service.getMoyenne(request.getNom(), request.getPrenom())
        );
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createStudentRequest")
    @ResponsePayload
    public CreateStudentResponse createStudent(@RequestPayload CreateStudentRequest request) {
        service.createStudent(
                request.getNom(),
                request.getPrenom(),
                request.getMoyenne()
        );
        return new CreateStudentResponse();
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getStudentsRequest")
    @ResponsePayload
    public GetStudentsResponse getStudents() {
        GetStudentsResponse response = new GetStudentsResponse();
        response.getStudent().addAll(service.getAllStudents());
        return response;
    }
}