package com.example.CuraNode.service;

import com.example.CuraNode.entity.Users;
import com.example.CuraNode.service.AppointmentService;
import com.example.CuraNode.repository.AppointmentRepository;
import com.example.CuraNode.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) // Mockito framework ko active karne ke liye
public class AppointmentServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private AppointmentService appointmentService;

    @Test
    public void testBookAppointment_shouldFail_WhenUserIsNotADoctor() {
        Users fakePatient = new Users();
        fakePatient.setRole("PATIENT");

        Users fakeDoctorButNotReally = new Users();
        fakeDoctorButNotReally.setRole("PATIENT"); // Setting the wrong role to break validation

        // Mockito Rule Machine Setupp : when service is asking the repositories findByID then dont open real repository return these fake wrappers
        when(userRepository.findById(1L)).thenReturn(Optional.of(fakePatient));
        when(userRepository.findById(2L)).thenReturn(Optional.of(fakeDoctorButNotReally));

        //Actual Execution : Executing the Service function with test variables
        String result = appointmentService.bookAppointment(1L, 2L, "2026-09-15 10:30 AM");

        // Assertion (The verification matrix : checking the system that is the output is matching to our expectation
        assertEquals(" Error: Given id does not belongs to a Doctor",result);
    }
}
