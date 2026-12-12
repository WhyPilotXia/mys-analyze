package S60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum e {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, V30.k.h);

    private final int levelInt;
    private final java.lang.String levelStr;

    e(int i, java.lang.String str) {
        this.levelInt = i;
        this.levelStr = str;
    }

    public static S60.e intToLevel(int i) {
        if (i == 0) {
            return TRACE;
        }
        if (i == 10) {
            return DEBUG;
        }
        if (i == 20) {
            return INFO;
        }
        if (i == 30) {
            return WARN;
        }
        if (i == 40) {
            return ERROR;
        }
        throw new java.lang.IllegalArgumentException("Level integer [" + i + "] not recognized.");
    }

    public int toInt() {
        return this.levelInt;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.levelStr;
    }
}
