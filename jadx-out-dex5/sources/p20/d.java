package p20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements m20.i {
    public final p20.c a = new p20.c();

    public java.lang.String a(java.lang.String str) {
        return this.a.e(str);
    }

    public boolean b(java.lang.String str, java.lang.String str2) {
        return a(str).equals(a(str2));
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) {
        return a(str);
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj instanceof java.lang.String) {
            return a((java.lang.String) obj);
        }
        throw new m20.C1123g("Parameter supplied to Caverphone encode is not of type java.lang.String");
    }
}
