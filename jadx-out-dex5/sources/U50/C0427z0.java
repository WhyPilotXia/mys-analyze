package U50;

/* renamed from: U50.z0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0427z0 {
    public final java.io.File a;

    public C0427z0(java.io.File file, v60.AbstractC1745f abstractC1745f) {
        this.a = new java.io.File(file.getParentFile(), java.lang.String.valueOf(file.getName().substring(0, r5.length() - 5)) + ".keep");
    }

    public boolean a(java.lang.String str) throws java.lang.Throwable {
        if (str == null) {
            return false;
        }
        if (!str.endsWith(b60.C0535b.h)) {
            str = str + b60.C0535b.h;
        }
        U50.C0386e0 c0386e0 = new U50.C0386e0(this.a);
        if (!c0386e0.l()) {
            return false;
        }
        c0386e0.w(e60.C0805v.b(str));
        return c0386e0.c();
    }

    public void b() throws java.io.IOException {
        v60.C1758t.g(this.a);
    }
}
