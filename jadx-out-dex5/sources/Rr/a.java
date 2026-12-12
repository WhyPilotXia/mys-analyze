package Rr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ Rr.a[] $VALUES;
    public static final Rr.a PREPARE = new Rr.a("PREPARE", 0);
    public static final Rr.a START = new Rr.a("START", 1);
    public static final Rr.a PAUSE = new Rr.a("PAUSE", 2);
    public static final Rr.a STOP = new Rr.a("STOP", 3);
    public static final Rr.a RELEASE = new Rr.a("RELEASE", 4);
    public static final Rr.a SEEK_TO = new Rr.a("SEEK_TO", 5);
    public static final Rr.a SET_SPEED = new Rr.a("SET_SPEED", 6);

    private static final /* synthetic */ Rr.a[] $values() {
        return new Rr.a[]{PREPARE, START, PAUSE, STOP, RELEASE, SEEK_TO, SET_SPEED};
    }

    static {
        Rr.a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = az.b.c(aVarArr$values);
    }

    private a(java.lang.String str, int i) {
    }

    @D60.l
    public static kotlin.enums.EnumEntries<Rr.a> getEntries() {
        return $ENTRIES;
    }

    public static Rr.a valueOf(java.lang.String str) {
        return (Rr.a) java.lang.Enum.valueOf(Rr.a.class, str);
    }

    public static Rr.a[] values() {
        return (Rr.a[]) $VALUES.clone();
    }
}
