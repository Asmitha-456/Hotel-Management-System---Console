abstract class Room {
    protected int roomNumber;
    protected double pricePerDay;
    protected boolean isBooked;

    public Room(int roomNumber, double pricePerDay) {
        this.roomNumber = roomNumber;
        this.pricePerDay = pricePerDay;
        this.isBooked = false;
    }

    public int getRoomNumber() { return roomNumber; }
    public double getPricePerDay() { return pricePerDay; }
    public boolean isBooked() { return isBooked; }

    public void bookRoom() { isBooked = true; }
    public void freeRoom() { isBooked = false; }

    public abstract String getRoomType();
}