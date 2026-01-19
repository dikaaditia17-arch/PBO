package util;

public class DiskonUtil {

    public static int getPersenDiskon(int jam) {
        if (jam > 5) return 20;
        else if (jam >= 3) return 10;
        else return 0;
    }
}
