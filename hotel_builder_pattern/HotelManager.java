
// Director - ผู้จัดการโรงแรมผู้ควบคุมลำดับขั้นตอนจัดเตรียมห้องพัก
public class HotelManager {

    private RoomBuilder builder;

    // รับ Builder เข้ามาผ่าน Interface (Polymorphism)
    public HotelManager(RoomBuilder builder) {
        this.builder = builder;
    }

    // กำหนดขั้นตอนการจัดเตรียมห้องที่ตายตัว
    public void prepareRoom() {
        builder.buildBedType();
        builder.buildView();
        builder.buildBathroom();
        builder.buildPool();
        builder.buildParking();
    }
}
