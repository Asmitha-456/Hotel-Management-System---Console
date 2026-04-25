class SuiteRoom extends Room {
    public SuiteRoom(int roomNumber) {
        super(roomNumber, 300);
    }

    public String getRoomType() {
        return "Suite Room";
    }
}