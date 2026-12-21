class Hospital {

    Hospital() {
        System.out.println("it contains constructor Hospital");
    }

    Hospital(int patients) {
        System.out.println("the Hospital patients are=" + patients);
    }

    Hospital(int beds, boolean available) {
        System.out.println("the Hospital beds are=" + beds);
        System.out.println("the Hospital available is=" + available);
    }

    Hospital(int doctors, double rating, char symbol) {
        System.out.println("the Hospital doctors are=" + doctors);
        System.out.println("the Hospital rating is=" + rating);
        System.out.println("the Hospital symbol is=" + symbol);
    }

    Hospital(long hospitalId, int discount, int totalCost, String name) {
        System.out.println("the Hospital hospitalId is=" + hospitalId);
        System.out.println("the Hospital discount is=" + discount);
        System.out.println("the Hospital totalCost is=" + totalCost);
        System.out.println("the Hospital name is=" + name);
    }

    static void theHospitalPresent() {
        System.out.println("Yes the Hospital is Present");
    }
}
