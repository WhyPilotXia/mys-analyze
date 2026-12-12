package U50;

/* renamed from: U50.w0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0421w0 extends U50.AbstractC0417u0 {
    public static final int f = Integer.MAX_VALUE;
    public static final int g = Integer.MIN_VALUE;

    public C0421w0(java.io.OutputStream outputStream) {
        super(outputStream);
    }

    @Override // U50.AbstractC0417u0
    public void g() throws java.io.IOException {
        h(2);
        f();
        j();
        i();
        k();
        l();
        e();
    }

    public final void i() throws java.io.IOException {
        java.util.Iterator<? extends org.eclipse.jgit.transport.C1320c0> it = this.c.iterator();
        while (it.hasNext()) {
            v60.I.k(this.b, 0, it.next().Q0());
            this.a.write(this.b, 0, 4);
        }
    }

    public final void j() throws java.io.IOException {
        java.util.Iterator<? extends org.eclipse.jgit.transport.C1320c0> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().f(this.a);
        }
    }

    public final void k() throws java.io.IOException {
        java.util.Iterator<? extends org.eclipse.jgit.transport.C1320c0> it = this.c.iterator();
        int i = 0;
        while (it.hasNext()) {
            long jS0 = it.next().S0();
            if (jS0 <= 2147483647L) {
                v60.I.k(this.b, 0, (int) jS0);
            } else {
                v60.I.k(this.b, 0, i | Integer.MIN_VALUE);
                i++;
            }
            this.a.write(this.b, 0, 4);
        }
    }

    public final void l() throws java.io.IOException {
        java.util.Iterator<? extends org.eclipse.jgit.transport.C1320c0> it = this.c.iterator();
        while (it.hasNext()) {
            long jS0 = it.next().S0();
            if (2147483647L < jS0) {
                v60.I.l(this.b, 0, jS0);
                this.a.write(this.b, 0, 8);
            }
        }
    }
}
