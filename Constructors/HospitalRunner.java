class HospitalRunner {
    public static void main(String[] args) {

        Hospital.theHospitalPresent();

        new Hospital();

        new Hospital(250);
        new Hospital(500, true);
        new Hospital(75, 4.8d, 'H');
        new Hospital(8877665l, 1000, 15000, "Apollo");
    }
}
