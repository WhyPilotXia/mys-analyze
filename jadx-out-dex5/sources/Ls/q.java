package ls;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class q {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ ls.q[] $VALUES;
    public static final ls.q LOCAL = new ls.q("LOCAL", 0);
    public static final ls.q UPLOADING = new ls.q("UPLOADING", 1);
    public static final ls.q FAIL = new ls.q("FAIL", 2);
    public static final ls.q SUCCESS = new ls.q("SUCCESS", 3);

    private static final /* synthetic */ ls.q[] $values() {
        return new ls.q[]{LOCAL, UPLOADING, FAIL, SUCCESS};
    }

    static {
        ls.q[] qVarArr$values = $values();
        $VALUES = qVarArr$values;
        $ENTRIES = az.b.c(qVarArr$values);
    }

    private q(java.lang.String str, int i) {
    }

    @D60.l
    public static kotlin.enums.EnumEntries<ls.q> getEntries() {
        return $ENTRIES;
    }

    public static ls.q valueOf(java.lang.String str) {
        return (ls.q) java.lang.Enum.valueOf(ls.q.class, str);
    }

    public static ls.q[] values() {
        return (ls.q[]) $VALUES.clone();
    }
}
