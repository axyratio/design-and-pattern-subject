
public class BuilderPattern {
    public static void main(String[] args) {
        RoomBuilder suiteContractor = new SuiteRoomBuilder();
        HotelManager managerA = new HotelManager(suiteContractor);
        managerA.prepareRoom();
        Room suiteRoom = suiteContractor.getRoom();
        suiteRoom.showRoom();

        System.out.println("=================" );

        RoomBuilder standardContractor = new StandardRoomBuilder();
        HotelManager managerB = new HotelManager(standardContractor);
        managerB.prepareRoom();
        Room standardRoom = standardContractor.getRoom();
        standardRoom.showRoom();
    }
}
