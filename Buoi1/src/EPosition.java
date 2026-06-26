public enum EPosition {
    DEV("Dev"),
    TEST("Test"),
    SCRUM_MASTER("Scrum Master"),
    PM("PM");

    private final String positionName;

    EPosition(String positionName) {
        this.positionName = positionName;
    }

    public String getPositonName() {
        return positionName;
    }

    public static void main(String[] args) {
        System.out.println(EPosition.TEST.getPositonName());
    }
}
