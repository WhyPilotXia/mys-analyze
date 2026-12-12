package Js;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ Js.j[] $VALUES;
    public static final Js.j LIGHT = new Js.j("LIGHT", 0);
    public static final Js.j MEDIUM = new Js.j("MEDIUM", 1);
    public static final Js.j HEAVY = new Js.j("HEAVY", 2);
    public static final Js.j EXTREME = new Js.j("EXTREME", 3);

    private static final /* synthetic */ Js.j[] $values() {
        return new Js.j[]{LIGHT, MEDIUM, HEAVY, EXTREME};
    }

    static {
        Js.j[] jVarArr$values = $values();
        $VALUES = jVarArr$values;
        $ENTRIES = az.b.c(jVarArr$values);
    }

    private j(java.lang.String str, int i) {
    }

    @D60.l
    public static kotlin.enums.EnumEntries<Js.j> getEntries() {
        return $ENTRIES;
    }

    public static Js.j valueOf(java.lang.String str) {
        return (Js.j) java.lang.Enum.valueOf(Js.j.class, str);
    }

    public static Js.j[] values() {
        return (Js.j[]) $VALUES.clone();
    }
}
