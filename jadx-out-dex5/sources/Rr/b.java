package Rr;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ Rr.b[] $VALUES;
    public static final Rr.b ProgressUpdateInfo = new Rr.b("ProgressUpdateInfo", 0, 1000);
    private final int code;

    private static final /* synthetic */ Rr.b[] $values() {
        return new Rr.b[]{ProgressUpdateInfo};
    }

    static {
        Rr.b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = az.b.c(bVarArr$values);
    }

    private b(java.lang.String str, int i, int i2) {
        this.code = i2;
    }

    @D60.l
    public static kotlin.enums.EnumEntries<Rr.b> getEntries() {
        return $ENTRIES;
    }

    public static Rr.b valueOf(java.lang.String str) {
        return (Rr.b) java.lang.Enum.valueOf(Rr.b.class, str);
    }

    public static Rr.b[] values() {
        return (Rr.b[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
