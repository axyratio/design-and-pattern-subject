
public class Room {
    private String bedType;       // ประเภทเตียง
    private String view;          // วิวจากห้อง
    private String bathroom;      // ห้องน้ำ
    private String pool;          // สระว่ายน้ำ
    private String parking;       // ที่จอดรถ

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    public void setView(String view) {
        this.view = view;
    }

    public void setBathroom(String bathroom) {
        this.bathroom = bathroom;
    }

    public void setPool(String pool) {
        this.pool = pool;
    }

    public void setParking(String parking) {
        this.parking = parking;
    }

    public void showRoom() {
        System.out.println("ประเภทเตียง: " + bedType);
        System.out.println("วิวจากห้อง: " + view);
        System.out.println("ห้องน้ำ: " + bathroom);
        System.out.println("สระว่ายน้ำ: " + pool);
        System.out.println("ที่จอดรถ: " + parking);
    }
}
