package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum a {
    ALPHA(24),
    RED(16),
    GREEN(8),
    BLUE(0);

    private final int shift;

    a(int i) {
        this.shift = i;
    }

    public int argbComponent(int i) {
        return (i >> this.shift) & 255;
    }
}
