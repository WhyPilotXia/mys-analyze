package o40;

/* renamed from: o40.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1242l extends x40.e<c40.C0547b, a40.s> {
    public final N30.a i;
    public final c40.C0551f j;

    public C1242l(N30.a aVar, java.lang.String str, c40.C0547b c0547b, a40.s sVar, long j, java.util.concurrent.TimeUnit timeUnit) {
        super(str, c0547b, sVar, j, timeUnit);
        this.i = aVar;
        this.j = new c40.C0551f(c0547b);
    }

    @Override // x40.e
    public void a() {
        try {
            b().close();
        } catch (java.io.IOException e) {
            this.i.k("I/O error closing connection", e);
        }
    }

    @Override // x40.e
    public boolean j() {
        return !b().isOpen();
    }

    @Override // x40.e
    public boolean k(long j) {
        boolean zK = super.k(j);
        if (zK && this.i.f()) {
            this.i.o("Connection " + this + " expired @ " + new java.util.Date(d()));
        }
        return zK;
    }

    public c40.C0547b n() {
        return this.j.n();
    }

    public c40.C0547b o() {
        return f();
    }

    public c40.C0551f p() {
        return this.j;
    }
}
