
class SuiteRoom extends Guest {

    public SuiteRoom(int guestId, String guestName, int daysStayed) {
        super(guestId, guestName, daysStayed);
    }

    @Override
    public double calculateBill() {
        return daysStayed * 7000;
    }
}