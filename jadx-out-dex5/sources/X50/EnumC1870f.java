package x50;

/* renamed from: x50.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum EnumC1870f {
    UNSET(0),
    TRUE(1),
    FALSE(2);

    private final int mValue;

    EnumC1870f(int value) {
        this.mValue = value;
    }

    public static x50.EnumC1870f fromBoolean(java.lang.Boolean value) {
        return value == null ? UNSET : value.booleanValue() ? TRUE : FALSE;
    }

    public int getValue() {
        return this.mValue;
    }
}
