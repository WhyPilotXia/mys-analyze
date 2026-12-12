package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.e0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1326e0 {
    public static final R60.c e = R60.e.l(org.eclipse.jgit.transport.C1326e0.class);
    public static final byte[] f = {A20.i.Q0, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public final java.io.OutputStream a;
    public final byte[] b = new byte[5];
    public boolean c = true;
    public boolean d;

    public C1326e0(java.io.OutputStream outputStream) {
        this.a = outputStream;
    }

    public static void d(byte[] bArr, int i) {
        int i2 = 3;
        while (i2 >= 0 && i != 0) {
            bArr[i2] = f[i & 15];
            i >>>= 4;
            i2--;
        }
        while (i2 >= 0) {
            bArr[i2] = A20.i.Q0;
            i2--;
        }
    }

    public void a() throws java.io.IOException {
        c(0);
        this.a.write(this.b, 0, 4);
        e.h("git> 0000");
        if (this.c) {
            b();
        }
    }

    public void b() throws java.io.IOException {
        this.a.flush();
    }

    public final void c(int i) {
        d(this.b, i);
    }

    public boolean e() {
        return this.d;
    }

    public void f(boolean z) {
        this.c = z;
    }

    public void g(boolean z) {
        this.d = z;
    }

    public void h() throws java.io.IOException {
        c(1);
        this.a.write(this.b, 0, 4);
        e.h("git> 0001");
    }

    public void i(byte[] bArr) throws java.io.IOException {
        j(bArr, 0, bArr.length);
    }

    public void j(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.d) {
            c(i2 + 5);
            this.a.write(this.b, 0, 4);
            this.a.write(1);
        } else {
            c(i2 + 4);
            this.a.write(this.b, 0, 4);
        }
        this.a.write(bArr, i, i2);
        R60.c cVar = e;
        if (cVar.f()) {
            cVar.h("git> " + v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, i, i2));
        }
    }

    public void k(java.lang.String str) throws java.io.IOException {
        i(e60.C0805v.b(str));
    }
}
