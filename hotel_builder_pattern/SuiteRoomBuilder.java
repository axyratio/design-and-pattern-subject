
public class SuiteRoomBuilder implements RoomBuilder {
    private Room room = new Room();

    @Override
    public void buildBedType() {
        room.setBedType("เตียง King Size พร้อมผ้าปูเตียงระดับพรีเมียม");
    }

    @Override
    public void buildView() {
        room.setView("วิวทะเล 180 องศา ชั้นสูงสุด");
    }

    @Override
    public void buildBathroom() {
        room.setBathroom("ห้องน้ำ Jacuzzi พร้อมอ่างอาบน้ำฝังพื้น");
    }

    @Override
    public void buildPool() {
        room.setPool("สระว่ายน้ำส่วนตัวบนระเบียง (Private Pool)");
    }

    @Override
    public void buildParking() {
        room.setParking("ที่จอดรถ VIP 2 คัน พร้อมบริการ Valet");
    }

    @Override
    public Room getRoom() {
        return this.room;
    }
}
