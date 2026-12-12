package ds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ds.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class EnumC0703c {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ ds.EnumC0703c[] $VALUES;
    public static final ds.EnumC0703c STATIC = new ds.EnumC0703c("STATIC", 0);
    public static final ds.EnumC0703c DYNAMIC = new ds.EnumC0703c("DYNAMIC", 1);
    public static final ds.EnumC0703c HD_DYNAMIC = new ds.EnumC0703c("HD_DYNAMIC", 2);

    private static final /* synthetic */ ds.EnumC0703c[] $values() {
        return new ds.EnumC0703c[]{STATIC, DYNAMIC, HD_DYNAMIC};
    }

    static {
        ds.EnumC0703c[] enumC0703cArr$values = $values();
        $VALUES = enumC0703cArr$values;
        $ENTRIES = az.b.c(enumC0703cArr$values);
    }

    private EnumC0703c(java.lang.String str, int i) {
    }

    @D60.l
    public static kotlin.enums.EnumEntries<ds.EnumC0703c> getEntries() {
        return $ENTRIES;
    }

    public static ds.EnumC0703c valueOf(java.lang.String str) {
        return (ds.EnumC0703c) java.lang.Enum.valueOf(ds.EnumC0703c.class, str);
    }

    public static ds.EnumC0703c[] values() {
        return (ds.EnumC0703c[]) $VALUES.clone();
    }
}
