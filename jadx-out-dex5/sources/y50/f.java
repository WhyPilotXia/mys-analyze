package Y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static final java.lang.String a = "stage/";

    public static boolean a(e60.g0 g0Var, java.lang.String str) {
        if (!(g0Var instanceof Y50.e)) {
            return false;
        }
        Y50.e eVar = (Y50.e) g0Var;
        if (str.equals(eVar.I())) {
            return true;
        }
        java.lang.String strJ = eVar.J();
        if (strJ == null || !str.startsWith(strJ)) {
            return false;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(strJ);
        sb.append("stage/");
        return !str.startsWith(sb.toString());
    }
}
