package tt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum g {
    EXACT_MATCH(0),
    WILDCARD_MATCH(1),
    REGULAR_MATCH(2);

    private final int level;

    g(int i) {
        this.level = i;
    }

    public final int getLevel() {
        return this.level;
    }
}
