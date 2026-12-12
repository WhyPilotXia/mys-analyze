package O50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h extends O50.a {
    public static final java.lang.String d = "**";
    public static final java.lang.String e = "/**";

    public h(boolean z) {
        super(d, z);
    }

    public static boolean d(java.lang.String str) {
        int iIndexOf = str.indexOf(47);
        return iIndexOf >= 0 && iIndexOf < str.length() - 1;
    }

    @Override // N50.b
    public final boolean a(java.lang.String str, int i, int i2) {
        return true;
    }

    @Override // N50.b
    public final boolean b(java.lang.String str, boolean z, boolean z2) {
        if (!this.b || z) {
            return true;
        }
        return !z2 && d(str);
    }
}
