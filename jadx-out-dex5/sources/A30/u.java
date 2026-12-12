package A30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum u {
    CHUNKY(1),
    PLANAR(2);

    public final int codeValue;

    u(int i) {
        this.codeValue = i;
    }

    public static A30.u lenientValueOf(int i) {
        if (i != 1 && i == 2) {
            return PLANAR;
        }
        return CHUNKY;
    }
}
