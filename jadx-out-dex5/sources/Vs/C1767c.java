package vs;

/* renamed from: vs.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1767c {
    public static final boolean a(@D60.m java.lang.String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return vs.C1766b.a.b(android.net.Uri.parse(str).getHost());
    }
}
