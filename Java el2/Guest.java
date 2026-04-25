class Guest extends Person {
    private int roomNumber;
    private int daysStayed;

    public Guest(String name, String phone, int roomNumber, int daysStayed) {
        super(name, phone);
        this.roomNumber = roomNumber;
        this.daysStayed = daysStayed;
    }

    public int getRoomNumber() { return roomNumber; }
    public int getDaysStayed() { return daysStayed; }

    public String toFileString() {
        return name + "," + phone + "," + roomNumber + "," + daysStayed;
    }

    public static Guest fromFileString(String line) {
        String[] p = line.split(",");
        return new Guest(p[0], p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3]));
    }
}