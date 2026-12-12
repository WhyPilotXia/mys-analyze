package com.mihoyo.reactlibrary.bean;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RequestMethod {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ com.mihoyo.reactlibrary.bean.RequestMethod[] $VALUES;
    public static final com.mihoyo.reactlibrary.bean.RequestMethod GET = new com.mihoyo.reactlibrary.bean.RequestMethod("GET", 0);
    public static final com.mihoyo.reactlibrary.bean.RequestMethod POST = new com.mihoyo.reactlibrary.bean.RequestMethod("POST", 1);

    private static final /* synthetic */ com.mihoyo.reactlibrary.bean.RequestMethod[] $values() {
        return new com.mihoyo.reactlibrary.bean.RequestMethod[]{GET, POST};
    }

    static {
        com.mihoyo.reactlibrary.bean.RequestMethod[] requestMethodArr$values = $values();
        $VALUES = requestMethodArr$values;
        $ENTRIES = az.b.c(requestMethodArr$values);
    }

    private RequestMethod(java.lang.String str, int i) {
    }

    @D60.l
    public static kotlin.enums.EnumEntries<com.mihoyo.reactlibrary.bean.RequestMethod> getEntries() {
        return $ENTRIES;
    }

    public static com.mihoyo.reactlibrary.bean.RequestMethod valueOf(java.lang.String str) {
        return (com.mihoyo.reactlibrary.bean.RequestMethod) java.lang.Enum.valueOf(com.mihoyo.reactlibrary.bean.RequestMethod.class, str);
    }

    public static com.mihoyo.reactlibrary.bean.RequestMethod[] values() {
        return (com.mihoyo.reactlibrary.bean.RequestMethod[]) $VALUES.clone();
    }
}
