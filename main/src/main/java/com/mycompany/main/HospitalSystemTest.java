package com.mycompany.main;

public class HospitalSystemTest {

public static void main(String[] args) {

System.out.println("========== TESTING HOSPITAL SYSTEM ==========");

testPatientCreation();
testBedAllocation();
testBedRelease();
testInpatient();

System.out.println();
System.out.println("========== ALL TESTS COMPLETED ==========");
}

// ========================================================
// TEST 1: PATIENT CREATION
// ========================================================

public static void testPatientCreation() {

Patient patient = new Patient(
"P001",
"John",
"Smith",
25,
"Male",
"Flu",
PatientCategory.OUTPATIENT
);

if (patient.getPatientId().equals("P001")
&& patient.getFirstName().equals("John")
&& patient.getLastName().equals("Smith")) {

System.out.println(
"TEST 1: Patient creation - PASSED"
);

} else {

System.out.println(
"TEST 1: Patient creation - FAILED"
);
}
}

// ========================================================
// TEST 2: BED ALLOCATION
// ========================================================

public static void testBedAllocation() {

Bed bed = new Bed("B01");

Patient patient = new Patient(
"P002",
"Mary",
"Jones",
30,
"Female",
"Flu",
PatientCategory.INPATIENT
);

bed.assignPatient(patient);

if (bed.isOccupied()
&& bed.getPatient() == patient) {

System.out.println(
"TEST 2: Bed allocation - PASSED"
);

} else {

System.out.println(
"TEST 2: Bed allocation - FAILED"
);
}
}

// ========================================================
// TEST 3: BED RELEASE
// ========================================================

public static void testBedRelease() {

Bed bed = new Bed("B02");

Patient patient = new Patient(
"P003",
"Peter",
"Brown",
35,
"Male",
"Infection",
PatientCategory.INPATIENT
);

bed.assignPatient(patient);
bed.releaseBed();

if (!bed.isOccupied()
&& bed.getPatient() == null) {

System.out.println(
"TEST 3: Bed release - PASSED"
);

} else {

System.out.println(
"TEST 3: Bed release - FAILED"
);
}
}

// ========================================================
// TEST 4: INPATIENT INHERITANCE
// ========================================================

public static void testInpatient() {

Inpatient inpatient = new Inpatient(
"P004",
"Sarah",
"White",
28,
"Female",
"Broken leg",
1,
"B03"
);

if (inpatient instanceof Patient
&& inpatient.getCategory()
== PatientCategory.INPATIENT
&& inpatient.getBedNumber().equals("B03")) {

System.out.println(
"TEST 4: Inpatient inheritance - PASSED"
);

} else {

System.out.println(
"TEST 4: Inpatient inheritance - FAILED"
);
}
}
}