package com.karat;
/*
 * We are building the back end for a clinic appointment management system.
 * The system tracks doctors, appointments, and patient visits.
 *
 * Definitions:
 * - A doctor has a doctorId and a name.
 * - An appointment has an appointmentId, doctorId, patientId,
 *   durationMinutes, and status.
 * - AppointmentStatus is one of: SCHEDULED, COMPLETED, CANCELLED, NO_SHOW.
 * - ClinicManager manages doctors and appointments, and provides statistics.
 *
 * Tasks:
 * 1. Read and understand the code below. You may run it.
 * 2. Fix the bug that causes the ClinicManager test to fail.
 */

/*
 * We are extending the platform to track patient visits to doctors.
 *
 * Each PatientVisit represents one patient's visit to a doctor:
 * - visitId: unique identifier for the visit
 * - patientId: the patient who visited
 * - doctorId: the doctor the patient visited
 * - startTime: visit start time in minutes from the start of the day
 * - durationMinutes: how long the visit lasted, in minutes
 * - visitType: CONSULTATION, FOLLOWUP, or EMERGENCY
 *
 * Add these functions to ClinicManager:
 *
 * 2.1. addPatientVisit should store a visit. If the visit's doctorId does not
 *      refer to a doctor known to ClinicManager, ignore the visit.
 *
 * 2.2. getAverageVisitDurationByType should return a map from each visit type
 *      to that doctor's average visit duration in minutes for that type.
 *      Include only visit types that doctor has visits for. If the doctor has
 *      no visits, return an empty map.
 *
 * Use the provided testAddPatientVisit and
 * testGetAverageVisitDurationByType tests to check the implementation.
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

enum VisitType {
    CONSULTATION,
    FOLLOWUP,
    EMERGENCY
}

class PatientVisit {
    int visitId;
    int patientId;
    int doctorId;
    int startTime;
    int durationMinutes;
    VisitType visitType;

    PatientVisit(
            int visitId,
            int patientId,
            int doctorId,
            int startTime,
            int durationMinutes,
            VisitType visitType
    ) {
        this.visitId = visitId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.visitType = visitType;
    }
}

enum AppointmentStatus {
    SCHEDULED,
    COMPLETED,
    CANCELLED,
    NO_SHOW
}

class Doctor {
    public int doctorId;
    public String name;

    public Doctor(int doctorId, String name) {
        this.doctorId = doctorId;
        this.name = name;
    }
}

class Appointment {
    public int appointmentId;
    public int doctorId;
    public int patientId;
    public int durationMinutes;
    public AppointmentStatus status;

    public Appointment(
            int appointmentId,
            int doctorId,
            int patientId,
            int durationMinutes,
            AppointmentStatus status
    ) {
        this.appointmentId = appointmentId;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }
}

class AppointmentStats {
    public int totalAppointments;
    public int completedAppointments;
    public double noShowRate;

    public AppointmentStats(
            int totalAppointments,
            int completedAppointments,
            double noShowRate
    ) {
        this.totalAppointments = totalAppointments;
        this.completedAppointments = completedAppointments;
        this.noShowRate = noShowRate;
    }
}

class ClinicManager {
    public Map<Integer, Doctor> doctors;
    public List<Appointment> appointments;
    public List<PatientVisit> patientVisits = new ArrayList<>();

    public ClinicManager() {
        doctors = new HashMap<>();
        appointments = new ArrayList<>();
    }

    public void addDoctor(Doctor doctor) {
        doctors.put(doctor.doctorId, doctor);
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    /** Stores visits only when their doctor is registered. */
    public void addPatientVisit(PatientVisit visit) {
        if (doctors.containsKey(visit.doctorId)) {
            patientVisits.add(visit);
        }
    }

    /**
     * Returns average visit duration by type for the specified doctor.
     * Types with no visits are omitted; no visits produce an empty map.
     */
    public Map<VisitType, Double> getAverageVisitDurationByType(int doctorId) {
        Map<VisitType, Integer> totalDuration = new HashMap<>();
        Map<VisitType, Integer> visitCount = new HashMap<>();

        for (PatientVisit visit : patientVisits) {
            if (visit.doctorId == doctorId) {
                totalDuration.merge(visit.visitType, visit.durationMinutes, Integer::sum);
                visitCount.merge(visit.visitType, 1, Integer::sum);
            }
        }

        Map<VisitType, Double> averages = new HashMap<>();
        for (Map.Entry<VisitType, Integer> entry : totalDuration.entrySet()) {
            VisitType type = entry.getKey();
            averages.put(type, (double) entry.getValue() / visitCount.get(type));
        }
        return averages;
    }

    public AppointmentStats getAppointmentStatistics() {
        int total = appointments.size();
        int completed = 0;
        int noShows = 0;

        for (Appointment appointment : appointments) {
            if (appointment.status == AppointmentStatus.COMPLETED) {
                completed++;
            }
            if (appointment.status == AppointmentStatus.NO_SHOW) {
                noShows++;
            }
        }

        double noShowRate = total == 0 ? 0.0 : (double) noShows / total;
        return new AppointmentStats(total, completed, noShowRate);
    }
}

public class ClinicAppointmentManagementSystem {
    public static void main(String[] args) {
        testGetAppointmentStatistics();
        testAddPatientVisit();
        testGetAverageVisitDurationByType();
        System.out.println("All tests passed.");
    }

    public static void testGetAppointmentStatistics() {
        System.out.println("Running testGetAppointmentStatistics");
        ClinicManager clinicManager = new ClinicManager();

        clinicManager.addAppointment(
                new Appointment(1, 10, 100, 30, AppointmentStatus.COMPLETED)
        );
        clinicManager.addAppointment(
                new Appointment(2, 10, 101, 45, AppointmentStatus.COMPLETED)
        );
        clinicManager.addAppointment(
                new Appointment(3, 10, 102, 30, AppointmentStatus.NO_SHOW)
        );
        clinicManager.addAppointment(
                new Appointment(4, 10, 103, 60, AppointmentStatus.CANCELLED)
        );
        clinicManager.addAppointment(
                new Appointment(5, 10, 104, 30, AppointmentStatus.SCHEDULED)
        );

        AppointmentStats stats = clinicManager.getAppointmentStatistics();
        assert stats.totalAppointments == 5
                : "totalAppointments should be 5, was " + stats.totalAppointments;
        assert stats.completedAppointments == 2
                : "completedAppointments should be 2, was " + stats.completedAppointments;
        assert Math.abs(stats.noShowRate - 0.2) < 1e-4
                : "noShowRate should be 0.2, was " + stats.noShowRate;
    }

    static void testAddPatientVisit() {
        System.out.println("Running testAddPatientVisit");
        ClinicManager clinicManager = new ClinicManager();
        clinicManager.addDoctor(new Doctor(1, "dr_smith"));
        clinicManager.addDoctor(new Doctor(2, "dr_jones"));

        clinicManager.addPatientVisit(
                new PatientVisit(1, 100, 1, 540, 30, VisitType.CONSULTATION)
        );
        clinicManager.addPatientVisit(
                new PatientVisit(2, 101, 2, 600, 45, VisitType.FOLLOWUP)
        );

        // Visits for unknown doctors are ignored.
        clinicManager.addPatientVisit(
                new PatientVisit(3, 102, 99, 660, 30, VisitType.EMERGENCY)
        );

        Map<VisitType, Double> doctorOneAverages =
                clinicManager.getAverageVisitDurationByType(1);
        assert doctorOneAverages.containsKey(VisitType.CONSULTATION)
                : "Expected CONSULTATION for doctor 1";
        assert Math.abs(doctorOneAverages.get(VisitType.CONSULTATION) - 30.0) < 1e-4
                : "Expected 30.0 for doctor 1 CONSULTATION";

        Map<VisitType, Double> doctorTwoAverages =
                clinicManager.getAverageVisitDurationByType(2);
        assert doctorTwoAverages.containsKey(VisitType.FOLLOWUP)
                : "Expected FOLLOWUP for doctor 2";
        assert Math.abs(doctorTwoAverages.get(VisitType.FOLLOWUP) - 45.0) < 1e-4
                : "Expected 45.0 for doctor 2 FOLLOWUP";

        clinicManager.addDoctor(new Doctor(99, "dr_unknown"));
        assert clinicManager.getAverageVisitDurationByType(99).isEmpty()
                : "Unknown doctor's visit should have been ignored";
    }

    static void testGetAverageVisitDurationByType() {
        System.out.println("Running testGetAverageVisitDurationByType");
        ClinicManager clinicManager = new ClinicManager();
        clinicManager.addDoctor(new Doctor(1, "dr_smith"));
        clinicManager.addDoctor(new Doctor(2, "dr_jones"));

        clinicManager.addPatientVisit(
                new PatientVisit(1, 100, 1, 540, 30, VisitType.CONSULTATION)
        );
        clinicManager.addPatientVisit(
                new PatientVisit(2, 101, 1, 600, 50, VisitType.CONSULTATION)
        );
        clinicManager.addPatientVisit(
                new PatientVisit(3, 102, 1, 660, 20, VisitType.FOLLOWUP)
        );
        clinicManager.addPatientVisit(
                new PatientVisit(4, 103, 2, 540, 40, VisitType.EMERGENCY)
        );

        Map<VisitType, Double> doctorOneAverages =
                clinicManager.getAverageVisitDurationByType(1);
        assert Math.abs(40.0 - doctorOneAverages.get(VisitType.CONSULTATION)) < 1e-4
                : "Expected 40.0 for CONSULTATION";
        assert Math.abs(20.0 - doctorOneAverages.get(VisitType.FOLLOWUP)) < 1e-4
                : "Expected 20.0 for FOLLOWUP";
        assert !doctorOneAverages.containsKey(VisitType.EMERGENCY)
                : "EMERGENCY should not be in doctor 1's averages";

        Map<VisitType, Double> doctorTwoAverages =
                clinicManager.getAverageVisitDurationByType(2);
        assert Math.abs(40.0 - doctorTwoAverages.get(VisitType.EMERGENCY)) < 1e-4
                : "Expected 40.0 for EMERGENCY";
        assert !doctorTwoAverages.containsKey(VisitType.CONSULTATION)
                : "CONSULTATION should not be in doctor 2's averages";
        assert !doctorTwoAverages.containsKey(VisitType.FOLLOWUP)
                : "FOLLOWUP should not be in doctor 2's averages";

        clinicManager.addDoctor(new Doctor(3, "dr_brown"));
        assert clinicManager.getAverageVisitDurationByType(3).isEmpty()
                : "Expected an empty map for a doctor with no visits";
    }
}
