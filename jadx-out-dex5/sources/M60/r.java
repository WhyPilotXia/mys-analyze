package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r extends u60.l {
    public final u60.h c;
    public final F50.d d;
    public m60.D e;

    public r(u60.h hVar, F50.d dVar) {
        this.c = hVar;
        this.d = dVar;
    }

    public static m60.r f(java.lang.String str, F50.d dVar) {
        return new m60.r(u60.h.g(str), dVar);
    }

    @Override // u60.l
    /* renamed from: a */
    public u60.l clone() {
        return new m60.r(this.c.clone(), this.d);
    }

    @Override // u60.l
    public boolean b(t60.C1601g c1601g) throws java.io.IOException {
        return this.c.b(c1601g) && u60.l.b.b(c1601g);
    }

    @Override // u60.l
    public boolean e() {
        return this.c.e() || u60.l.b.e();
    }

    public java.lang.String g() {
        return this.c.h();
    }

    public m60.D h() {
        return this.e;
    }

    public void i(m60.D d) {
        this.e = d;
    }

    @Override // u60.l
    public java.lang.String toString() {
        return "(FOLLOW(" + this.c.toString() + ") AND " + u60.l.b.toString() + ")";
    }
}
