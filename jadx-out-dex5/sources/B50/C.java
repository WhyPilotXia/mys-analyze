package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class C<T> implements java.util.concurrent.Callable<T> {
    public final e60.n0 a;
    public java.util.concurrent.atomic.AtomicBoolean b = new java.util.concurrent.atomic.AtomicBoolean(true);

    public C(e60.n0 n0Var) {
        this.a = n0Var;
    }

    public void a() {
        if (!this.b.get()) {
            throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().u1, getClass().getName()));
        }
    }

    public e60.n0 b() {
        return this.a;
    }

    public void c(boolean z) {
        this.b.set(z);
    }

    @Override // java.util.concurrent.Callable
    public abstract T call() throws C50.AbstractC0228i;
}
