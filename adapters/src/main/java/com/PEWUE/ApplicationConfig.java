package com.PEWUE;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    AppointmentService appointmentService(
            AppointmentRepositoryProvider appointmentRepositoryProvider,
            DoctorRepositoryProvider doctorRepositoryProvider,
            PatientRepositoryProvider patientRepositoryProvider
    ) {
        return new AppointmentService(appointmentRepositoryProvider, doctorRepositoryProvider, patientRepositoryProvider);
    }

    @Bean
    DoctorService doctorService(
            DoctorRepositoryProvider doctorRepositoryProvider,
            UserRepositoryProvider userRepositoryProvider
    ) {
        return new DoctorService(doctorRepositoryProvider, userRepositoryProvider);
    }

    @Bean
    PatientService patientService(
            PatientRepositoryProvider patientRepositoryProvider,
            UserRepositoryProvider userRepositoryProvider
    ) {
        return new PatientService(patientRepositoryProvider, userRepositoryProvider);
    }

    @Bean
    UserService userService(UserRepositoryProvider userRepositoryProvider) {
        return new UserService(userRepositoryProvider);
    }
}
