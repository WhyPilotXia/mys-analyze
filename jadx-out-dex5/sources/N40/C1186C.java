package n40;

@Q30.b
/* renamed from: n40.C, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1186C extends n40.u {
    public static final java.lang.String[] d = {"GET", "POST", "HEAD"};

    @Override // n40.u
    public boolean f(java.lang.String str) {
        for (java.lang.String str2 : d) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
