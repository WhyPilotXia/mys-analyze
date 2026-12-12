package U50;

/* renamed from: U50.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0395j extends e60.L {

    /* renamed from: U50.j$a */
    public enum a {
        INSERTED,
        EXISTS_PACKED,
        EXISTS_LOOSE,
        FAILURE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static U50.AbstractC0395j.a[] valuesCustom() {
            U50.AbstractC0395j.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            U50.AbstractC0395j.a[] aVarArr = new U50.AbstractC0395j.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    @Override // e60.L
    public e60.V g() {
        return new U50.X0(this);
    }

    public abstract java.io.File j(e60.AbstractC0782b abstractC0782b);

    public abstract e60.r k();

    public abstract java.io.File l();

    public abstract v60.AbstractC1745f m();

    public abstract long n(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException;

    public abstract java.util.Collection<U50.C0408p0> o();

    public abstract java.util.Set<e60.M> p() throws java.io.IOException;

    public abstract U50.AbstractC0395j.a q(java.io.File file, e60.M m, boolean z) throws java.io.IOException;

    @Override // e60.L
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public U50.C0390g0 f() {
        return new U50.C0390g0(this, k());
    }

    public abstract e60.U s(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException;

    public abstract e60.U t(U50.X0 x0, e60.AbstractC0782b abstractC0782b) throws java.io.IOException;

    public abstract U50.C0408p0 u(java.io.File file) throws java.io.IOException;

    public abstract void v(java.util.Set<e60.M> set, e60.C0780a c0780a) throws java.io.IOException;

    public abstract void w(W50.v vVar, W50.p pVar, U50.X0 x0) throws java.io.IOException;
}
