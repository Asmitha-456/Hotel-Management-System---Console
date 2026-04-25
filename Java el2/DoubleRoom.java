class DoubleRoom extends Room {
    public DoubleRoom(int roomNumber) {
        super(roomNumber, 180);
    }

    public String getRoomType() {
        return "Double Room";
    }
}