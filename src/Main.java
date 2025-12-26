public static void main(String[] args) {
    int currentYear = 2024;
    Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0 ,"A" , 95670610 );
    patient.displayDetails(currentYear);
    Patient invalidPatient = new Patient(1002, "Joe Dohn", 1990, 160.0, 65.0 ,"ab" ,123456789);
    invalidPatient.displayDetails(currentYear);
}
