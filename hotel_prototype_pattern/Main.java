// Step 3: การใช้งาน Prototype
public class Main {
    public static void main(String[] args) {

        // สร้างห้องพักต้นแบบ
        Room prototypeRoom = new Room("Standard", 1, 1, "Beige");

        // สร้างห้องพักใหม่โดยการคัดลอกจากต้นแบบ แล้วแก้ไขสี
        Room room1 = prototypeRoom.clone();
        room1.setColor("Sky Blue");

        Room room2 = prototypeRoom.clone();
        room2.setColor("Mint Green");

        // แสดงข้อมูลห้องพักแต่ละห้อง
        System.out.println("Prototype Room: " + prototypeRoom);
        System.out.println("Room 1: " + room1);
        System.out.println("Room 2: " + room2);
    }
}
