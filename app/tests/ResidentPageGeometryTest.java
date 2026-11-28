package dev.hoyoswitch.app;

public final class ResidentPageGeometryTest {
    public static void main(String[] args) {
        check(40, 200, -10, 250);
        check(40, 200, 10, 230);
        check(80, 200, -10, 290);
        check(40, 0, 100, 0);
        System.out.println("Resident page scroll anchor: PASS");
    }

    private static void check(int listTop, int cardTop, int offset, int expected) {
        if (MainActivity.anchorScrollY(listTop, cardTop, offset) != expected) {
            throw new AssertionError("Scroll anchor lost the list heading offset");
        }
    }
}
