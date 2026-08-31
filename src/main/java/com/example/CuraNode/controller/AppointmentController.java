package com.example.CuraNode.controller;

import com.example.CuraNode.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.stereotype.Controller;

@Controller
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;


    @MutationMapping
    public String bookAppointment(@Argument Long patientId,
                                  @Argument Long doctorId,
                                  @Argument String appointmentDate) {

        return appointmentService.bookAppointment(patientId, doctorId, appointmentDate);
    }
}
