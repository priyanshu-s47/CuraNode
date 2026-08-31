package com.example.CuraNode.service;

import com.example.CuraNode.entity.Appointment;
import com.example.CuraNode.entity.Users;
import com.example.CuraNode.repository.AppointmentRepository;
import com.example.CuraNode.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private UserRepository userRepository;

    public String bookAppointment(Long patientId, Long doctorId , String date){
    Optional<Users> patientOpt = userRepository.findById(patientId);

    Optional<Users> doctorOpt = userRepository.findById(patientId);

    if(patientOpt.isEmpty() || doctorOpt.isEmpty())
    {
        return "Error : Patient or Doctor is not available in the database";
    }
    Users patient = patientOpt.get();
    Users doctor = doctorOpt.get();

    //Security Validation check
        if(!doctor.getRole().equals("Doctor")){
            return " Error: Given id does not belongs to a Doctor";
        }
    // creating new object of appointment
    Appointment app = new Appointment();
    app.setAppointmentDate(date);
    app.setStatus("PENDING");
    app.setPatient(patient);
    app.setDoctor(doctor);

    appointmentRepository.save(app);

    return "Appointment booked Successfully in CuraNode";

    }
}
