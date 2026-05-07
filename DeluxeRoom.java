
class DeluxeRoom extends Guest {

    public DeluxeRoom(int guestId, String guestName, int daysStayed) {
        super(guestId, guestName, daysStayed);
    }

    @Override
    public double calculateBill() {
        return daysStayed * 4000;
    }
}