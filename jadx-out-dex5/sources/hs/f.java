package hs;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ hs.f[] $VALUES;
    public static final hs.f HORIZONTAL1 = new hs.f("HORIZONTAL1", 0);
    public static final hs.f HORIZONTAL2 = new hs.f("HORIZONTAL2", 1);
    public static final hs.f HORIZONTAL3 = new hs.f("HORIZONTAL3", 2);
    public static final hs.f VIDEO = new hs.f("VIDEO", 3);

    private static final /* synthetic */ hs.f[] $values() {
        return new hs.f[]{HORIZONTAL1, HORIZONTAL2, HORIZONTAL3, VIDEO};
    }

    static {
        hs.f[] fVarArr$values = $values();
        $VALUES = fVarArr$values;
        $ENTRIES = az.b.c(fVarArr$values);
    }

    private f(java.lang.String str, int i) {
    }

    @D60.l
    public static kotlin.enums.EnumEntries<hs.f> getEntries() {
        return $ENTRIES;
    }

    public static hs.f valueOf(java.lang.String str) {
        return (hs.f) java.lang.Enum.valueOf(hs.f.class, str);
    }

    public static hs.f[] values() {
        return (hs.f[]) $VALUES.clone();
    }
}
