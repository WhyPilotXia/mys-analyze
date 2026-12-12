package q20;

/* renamed from: q20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1437a implements m20.i {
    public q20.e a = new q20.e(q20.d.GENERIC, q20.h.APPROX, true);

    public q20.d a() {
        return this.a.f();
    }

    public q20.h b() {
        return this.a.g();
    }

    public boolean c() {
        return this.a.h();
    }

    public void d(boolean z) {
        this.a = new q20.e(this.a.f(), this.a.g(), z);
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) throws m20.C1123g {
        if (str == null) {
            return null;
        }
        return this.a.c(str);
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj instanceof java.lang.String) {
            return e((java.lang.String) obj);
        }
        throw new m20.C1123g("BeiderMorseEncoder encode parameter is not of type String");
    }

    public void f(q20.d dVar) {
        this.a = new q20.e(dVar, this.a.g(), this.a.h());
    }

    public void g(q20.h hVar) {
        this.a = new q20.e(this.a.f(), hVar, this.a.h());
    }
}
