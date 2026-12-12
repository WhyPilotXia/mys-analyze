package h60;

/* renamed from: h60.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0994f {
    public final h60.C0989a a;
    public final h60.C0996h<F50.q> b;
    public final java.util.List<java.lang.String> c;
    public final java.nio.charset.Charset d;
    public final boolean e;
    public java.lang.String f;

    public C0994f(java.io.OutputStream outputStream, h60.C0996h<F50.q> c0996h, java.util.List<java.lang.String> list, java.nio.charset.Charset charset) {
        this.a = new h60.C0989a(outputStream);
        this.b = c0996h;
        this.c = list;
        this.d = charset;
        this.e = c0996h.g().size() == 3;
    }

    public void a() throws java.io.IOException {
        java.util.Iterator<h60.C0991c> it = this.b.iterator();
        boolean zO = false;
        while (it.hasNext()) {
            h60.C0991c next = it.next();
            F50.q qVar = (F50.q) this.b.g().get(next.d());
            d(next);
            for (int iA = next.a(); iA < next.c(); iA++) {
                f(qVar, iA);
            }
            zO = qVar.o();
        }
        if (this.f != null) {
            c();
        }
        if (zO) {
            return;
        }
        this.a.a();
    }

    public final void b(h60.C0991c c0991c) throws java.io.IOException {
        java.lang.String str;
        this.f = this.c.get(c0991c.d());
        if (this.e) {
            str = "=======";
        } else {
            str = "======= " + this.f;
        }
        g(str);
    }

    public final void c() throws java.io.IOException {
        g(">>>>>>> " + this.f);
        this.f = null;
    }

    public final void d(h60.C0991c c0991c) throws java.io.IOException {
        if (this.f != null && c0991c.b() != h60.C0991c.a.NEXT_CONFLICTING_RANGE) {
            c();
        }
        if (c0991c.b() == h60.C0991c.a.FIRST_CONFLICTING_RANGE) {
            e(c0991c);
        } else if (c0991c.b() == h60.C0991c.a.NEXT_CONFLICTING_RANGE) {
            b(c0991c);
        }
    }

    public final void e(h60.C0991c c0991c) throws java.io.IOException {
        this.f = this.c.get(c0991c.d());
        g("<<<<<<< " + this.f);
    }

    public final void f(F50.q qVar, int i) throws java.io.IOException {
        this.a.a();
        qVar.q(this.a, i);
        if (this.a.b()) {
            this.a.write(10);
        }
    }

    public final void g(java.lang.String str) throws java.io.IOException {
        this.a.a();
        this.a.write((java.lang.String.valueOf(str) + b60.C0535b.h).getBytes(this.d));
    }
}
