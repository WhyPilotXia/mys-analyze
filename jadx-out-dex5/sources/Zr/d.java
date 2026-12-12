package Zr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ Zr.d[] $VALUES;
    public static final Zr.d NONE = new Zr.d("NONE", 0);
    public static final Zr.d WIFI_ONLY = new Zr.d("WIFI_ONLY", 1);
    public static final Zr.d ALL = new Zr.d(q20.g.f, 2);

    private static final /* synthetic */ Zr.d[] $values() {
        return new Zr.d[]{NONE, WIFI_ONLY, ALL};
    }

    static {
        Zr.d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = az.b.c(dVarArr$values);
    }

    private d(java.lang.String str, int i) {
    }

    @D60.l
    public static kotlin.enums.EnumEntries<Zr.d> getEntries() {
        return $ENTRIES;
    }

    public static Zr.d valueOf(java.lang.String str) {
        return (Zr.d) java.lang.Enum.valueOf(Zr.d.class, str);
    }

    public static Zr.d[] values() {
        return (Zr.d[]) $VALUES.clone();
    }
}
