package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class U {
    public static final java.lang.String f = "1.day.ago";
    public final U50.F a;
    public final java.io.File b;
    public final U50.C0386e0 c;
    public java.time.Instant d;
    public boolean e = false;

    public U(U50.F f2) {
        this.a = f2;
        java.io.File file = new java.io.File(f2.B(), "gc.log");
        this.b = file;
        this.c = new U50.C0386e0(file);
    }

    public final boolean a() {
        try {
        } catch (java.nio.file.NoSuchFileException unused) {
        } catch (java.io.IOException e) {
            e = e;
            throw new C50.p(e.getMessage(), e);
        } catch (java.text.ParseException e2) {
            e = e2;
            throw new C50.p(e.getMessage(), e);
        }
        return java.nio.file.Files.getLastModifiedTime(v60.C1758t.M(this.b), new java.nio.file.LinkOption[0]).toInstant().compareTo(c()) > 0;
    }

    public boolean b() {
        if (this.e) {
            return this.c.c();
        }
        this.b.delete();
        this.c.s();
        return true;
    }

    public final java.time.Instant c() throws java.text.ParseException {
        if (this.d == null) {
            java.lang.String strG = this.a.z().G(e60.C0802s.l, null, e60.C0802s.x0);
            if (strG == null) {
                strG = f;
            }
            this.d = v60.C1761w.d(strG, null, v60.g0.i().k()).toInstant();
        }
        return this.d;
    }

    public boolean d() {
        try {
            if (!this.c.l()) {
                return false;
            }
            if (!a()) {
                return true;
            }
            this.c.s();
            return false;
        } catch (java.io.IOException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public void e() {
        this.c.s();
    }

    public void f(java.lang.String str) throws java.lang.Throwable {
        if (str.length() > 0) {
            this.e = true;
        }
        this.c.w(str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }
}
