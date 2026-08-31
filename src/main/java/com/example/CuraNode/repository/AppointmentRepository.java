package com.example.CuraNode.repository;
import com.example.CuraNode.entity.Appointment;
import com.example.CuraNode.entity.Users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment , Long> {
    List<Appointment> findByPatient(Users patient);
    List<Appointment> findByDoctor(Users doctor);

}
