
class StandardRoom extends Guest {

    public StandardRoom(int guestId, String guestName, int daysStayed) {
        super(guestId, guestName, daysStayed);
    }

    @Override
    public double calculateBill() {
        return daysStayed * 2000;
    }
}