package S30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {
    public static java.lang.String a(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        java.lang.String str = (java.lang.String) iVar.a(S30.a.a);
        return str == null ? y40.C1889e.u.name() : str;
    }

    public static void b(w40.i iVar, java.lang.String str) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.e(S30.a.a, str);
    }
}
