package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class Z<B extends T50.Z, R extends T50.Y> extends e60.C0790f<B, R> {
    public T50.O k;
    public T50.a0 l;

    @Override // e60.C0790f
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public B c(java.io.File file) {
        throw new java.lang.UnsupportedOperationException(P50.a.d().id);
    }

    @Override // e60.C0790f
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public abstract R g() throws java.io.IOException;

    public T50.O O() {
        return this.k;
    }

    public T50.a0 P() {
        return this.l;
    }

    @Override // e60.C0790f
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public B D(java.io.File file) {
        if (file == null) {
            return A();
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // e60.C0790f
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public B E(java.io.File file) {
        if (file == null) {
            return A();
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // e60.C0790f
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public B G(java.io.File file) {
        if (file == null) {
            return A();
        }
        throw new java.lang.IllegalArgumentException();
    }

    public B T(T50.O o) {
        this.k = o;
        return A();
    }

    public B U(T50.a0 a0Var) {
        this.l = a0Var;
        return A();
    }

    @Override // e60.C0790f
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public B H(java.io.File file) {
        if (file == null) {
            return A();
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // e60.C0790f
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public B I() throws java.io.IOException, java.lang.IllegalArgumentException {
        super.I();
        if (O() == null) {
            T(new T50.O());
        }
        if (P() == null) {
            U(new T50.a0());
        }
        return A();
    }
}
