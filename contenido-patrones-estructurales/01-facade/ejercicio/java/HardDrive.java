public class HardDrive {
    public byte[] readBootSector() {
        System.out.println("Leyendo sector de arranque...");
        return new byte[512];
    }
}
