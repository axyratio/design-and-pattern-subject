
public class StandardRoomBuilder implements RoomBuilder {
    private Room room = new Room();

    @Override
    public void buildBedType() {
        room.setBedType("เตียงคู่ขนาดมาตรฐาน (Double Bed)");
    }

    @Override
    public void buildView() {
        room.setView("วิวถนนด้านหน้าโรงแรม");
    }

    @Override
    public void buildBathroom() {
        room.setBathroom("ห้องน้ำมาตรฐานพร้อมอ่างอาบน้ำ");
    }

    @Override
    public void buildPool() {
        room.setPool("ไม่มีสระส่วนตัว (ใช้สระรวม)");
    }

    @Override
    public void buildParking() {
        room.setParking("ที่จอดรถ 1 คันสำหรับแขก");
    }

    @Override
    public Room getRoom() {
        return this.room;
    }
}
