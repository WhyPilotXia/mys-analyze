package o40;

/* renamed from: o40.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1241k extends x40.AbstractC1861a<c40.C0547b, a40.s, o40.C1242l> {
    public static java.util.concurrent.atomic.AtomicLong n = new java.util.concurrent.atomic.AtomicLong();
    public final N30.a k;
    public final long l;
    public final java.util.concurrent.TimeUnit m;

    /* renamed from: o40.k$a */
    public static class a implements x40.InterfaceC1862b<c40.C0547b, a40.s> {
        public final a40.InterfaceC0497e a;

        public a(a40.InterfaceC0497e interfaceC0497e) {
            this.a = interfaceC0497e;
        }

        @Override // x40.InterfaceC1862b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a40.s a(c40.C0547b c0547b) throws java.io.IOException {
            return this.a.a();
        }
    }

    public C1241k(N30.a aVar, a40.InterfaceC0497e interfaceC0497e, int i, int i2, long j, java.util.concurrent.TimeUnit timeUnit) {
        super(new o40.C1241k.a(interfaceC0497e), i, i2);
        this.k = aVar;
        this.l = j;
        this.m = timeUnit;
    }

    @Override // x40.AbstractC1861a
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public o40.C1242l n(c40.C0547b c0547b, a40.s sVar) {
        return new o40.C1242l(this.k, java.lang.Long.toString(n.getAndIncrement()), c0547b, sVar, this.l, this.m);
    }
}
