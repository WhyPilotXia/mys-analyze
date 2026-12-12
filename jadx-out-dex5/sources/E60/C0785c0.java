package e60;

/* renamed from: e60.c0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0785c0 implements java.util.Comparator<e60.InterfaceC0783b0> {
    public static final e60.C0785c0 a = new e60.C0785c0();

    public static int b(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        return interfaceC0783b0.getName().compareTo(interfaceC0783b02.getName());
    }

    public static int c(e60.InterfaceC0783b0 interfaceC0783b0, java.lang.String str) {
        return interfaceC0783b0.getName().compareTo(str);
    }

    public static java.util.Collection<e60.InterfaceC0783b0> d(java.util.Collection<e60.InterfaceC0783b0> collection) {
        java.util.ArrayList arrayList = new java.util.ArrayList(collection);
        java.util.Collections.sort(arrayList, a);
        return arrayList;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
        return b(interfaceC0783b0, interfaceC0783b02);
    }
}
