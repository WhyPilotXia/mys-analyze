package c30;

/* renamed from: c30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0542a {
    public final java.lang.String a;

    public AbstractC0542a(java.lang.String str) {
        this.a = str;
    }

    public abstract byte[] a() throws java.io.IOException;

    public byte[] b(int i, int i2) throws java.io.IOException {
        return c(4294967295L & i, i2);
    }

    public abstract byte[] c(long j, int i) throws java.io.IOException;

    public abstract java.lang.String d();

    public final java.lang.String e() {
        return this.a;
    }

    public abstract java.io.InputStream f() throws java.io.IOException;

    public final java.io.InputStream g(long j) throws java.lang.Throwable {
        java.io.InputStream inputStreamF;
        try {
            inputStreamF = f();
            try {
                b30.C0522d.x(inputStreamF, j);
                return inputStreamF;
            } catch (java.lang.Throwable th) {
                th = th;
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
            inputStreamF = null;
        }
    }

    public abstract long h() throws java.io.IOException;
}
