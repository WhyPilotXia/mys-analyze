package n30;

/* renamed from: n30.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1181h {
    public static final java.util.Map<java.lang.Integer, n30.InterfaceC1180g> a = new java.util.HashMap();

    static {
        for (n30.EnumC1182i enumC1182i : n30.EnumC1182i.values()) {
            a.put(java.lang.Integer.valueOf(enumC1182i.getType()), enumC1182i);
        }
    }

    public static n30.InterfaceC1180g a(int i) {
        java.util.Map<java.lang.Integer, n30.InterfaceC1180g> map = a;
        return !map.containsKey(java.lang.Integer.valueOf(i)) ? n30.EnumC1182i.getUnknown(i) : map.get(java.lang.Integer.valueOf(i));
    }
}
