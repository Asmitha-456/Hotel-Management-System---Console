class SingleRoom extends Room {
    public SingleRoom(int roomNumber) {
        super(roomNumber, 100);
    }

    public String getRoomType() {
        return "Single Room";
    }
}