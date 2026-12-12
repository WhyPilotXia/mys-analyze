package p20;

/* renamed from: p20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1417a implements m20.i {
    public boolean a(java.lang.String str, java.lang.String str2) throws m20.C1123g {
        return e(str).equals(e(str2));
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj instanceof java.lang.String) {
            return e((java.lang.String) obj);
        }
        throw new m20.C1123g("Parameter supplied to Caverphone encode is not of type java.lang.String");
    }
}
