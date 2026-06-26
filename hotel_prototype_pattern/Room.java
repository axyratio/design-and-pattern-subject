// Step 2: คลาส Room ที่ implement Prototype
class Room implements Prototype {

    // Attributes
    private String type;        // ประเภทห้อง (เช่น Standard, Deluxe, Suite)
    private int bedrooms;       // จำนวนห้องนอน
    private int bathrooms;      // จำนวนห้องน้ำ
    private String color;       // โทนสีห้อง

    // Constructor
    public Room(String type, int bedrooms, int bathrooms, String color) {
        this.type      = type;
        this.bedrooms  = bedrooms;
        this.bathrooms = bathrooms;
        this.color     = color;
    }

    // Override Method clone()
    @Override
    public Room clone() {
        try {
            return (Room) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported for this object.");
        }
    }

    // Method สำหรับแสดงข้อมูลห้องพัก
    @Override
    public String toString() {
        return "Room [Type: " + type
             + ", Bedrooms: " + bedrooms
             + ", Bathrooms: " + bathrooms
             + ", Color: " + color + "]";
    }

    // Setter สำหรับการแก้ไขค่าบางส่วน
    public void setColor(String color) {
        this.color = color;
    }
}
