package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d0 extends T50.Y {
    public static final java.util.concurrent.atomic.AtomicInteger q = new java.util.concurrent.atomic.AtomicInteger();
    public final T50.d0.c n;
    public final T50.d0.e o;
    public java.lang.String p;

    public static class a extends T50.Z<T50.d0.a, T50.d0> {
        @Override // T50.Z
        /* renamed from: X, reason: merged with bridge method [inline-methods] */
        public T50.d0 g() throws java.io.IOException {
            return new T50.d0(this);
        }
    }

    public static class b implements T50.g0 {
        public final byte[] a;
        public final int b;
        public int c;
        public boolean d = true;

        public b(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }

        @Override // T50.g0
        public void G0(int i) {
        }

        @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.d = false;
        }

        @Override // java.nio.channels.Channel
        public boolean isOpen() {
            return this.d;
        }

        @Override // T50.g0
        public long position() {
            return this.c;
        }

        @Override // java.nio.channels.ReadableByteChannel
        public int read(java.nio.ByteBuffer byteBuffer) {
            int iMin = java.lang.Math.min(byteBuffer.remaining(), this.a.length - this.c);
            if (iMin == 0) {
                return -1;
            }
            byteBuffer.put(this.a, this.c, iMin);
            this.c += iMin;
            return iMin;
        }

        @Override // T50.g0
        public long size() {
            return this.a.length;
        }

        @Override // T50.g0
        public int v1() {
            return this.b;
        }

        @Override // T50.g0
        public void position(long j) {
            this.c = (int) j;
        }
    }

    public static class c extends T50.AbstractC0348p {
        public java.util.List<T50.B> f;
        public int g;

        public class a extends T50.d0.f {
            public final /* synthetic */ T50.d0.d d;
            public final /* synthetic */ W50.q e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(T50.d0.d dVar, W50.q qVar) {
                super(null);
                this.d = dVar;
                this.e = qVar;
            }

            @Override // T50.d0.f, java.io.OutputStream, java.io.Flushable
            public void flush() {
                this.d.R(this.e, b());
            }
        }

        public c(T50.Y y) {
            super(y, new T50.O());
            this.f = new java.util.ArrayList();
        }

        @Override // T50.AbstractC0348p
        public T50.g0 B(T50.B b, W50.q qVar) throws java.io.IOException {
            byte[] bArrQ = ((T50.d0.d) b).Q(qVar);
            if (bArrQ != null) {
                return new T50.d0.b(bArrQ, this.g);
            }
            throw new java.io.FileNotFoundException(b.j(qVar));
        }

        @Override // T50.AbstractC0348p
        public void F(java.util.Collection<T50.B> collection) {
        }

        @Override // T50.AbstractC0348p
        public T50.AbstractC0351t J(T50.B b, W50.q qVar) throws java.io.IOException {
            return new T50.d0.c.a((T50.d0.d) b, qVar);
        }

        public void K(int i) {
            this.g = i;
        }

        @Override // T50.AbstractC0348p
        public synchronized void n(java.util.Collection<T50.B> collection, java.util.Collection<T50.B> collection2) {
            try {
                java.util.ArrayList arrayList = new java.util.ArrayList(collection.size() + this.f.size());
                arrayList.addAll(collection);
                arrayList.addAll(this.f);
                if (collection2 != null) {
                    arrayList.removeAll(collection2);
                }
                this.f = arrayList;
                l();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }

        @Override // T50.AbstractC0348p
        public synchronized java.util.List<T50.B> x() {
            return this.f;
        }

        @Override // T50.AbstractC0348p
        public T50.B y(T50.AbstractC0348p.d dVar) {
            return new T50.d0.d("pack-" + T50.d0.q.incrementAndGet() + "-" + dVar.name(), v().Z2(), dVar);
        }
    }

    public static class d extends T50.B {
        public final byte[][] q;

        public d(java.lang.String str, T50.a0 a0Var, T50.AbstractC0348p.d dVar) {
            super(a0Var, str, dVar);
            this.q = new byte[W50.q.e().length][];
        }

        public byte[] Q(W50.q qVar) {
            return this.q[qVar.c()];
        }

        public void R(W50.q qVar, byte[] bArr) {
            this.q[qVar.c()] = bArr;
        }
    }

    public class e extends T50.W {
        public boolean j;

        public e() {
            super(T50.d0.this);
            this.j = true;
        }

        @Override // T50.W, e60.g0
        public boolean D() {
            return this.j;
        }

        @Override // T50.W
        public X50.q V() {
            X50.q qVar = new X50.q();
            qVar.h(false);
            qVar.i(false);
            qVar.a(L().z());
            return qVar;
        }
    }

    public d0(T50.a0 a0Var) {
        this(new T50.d0.a().U(a0Var));
    }

    @Override // e60.n0
    public void H2(@A50.b java.lang.String str) {
        this.p = str;
    }

    @Override // e60.n0
    @A50.b
    public java.lang.String R() {
        return this.p;
    }

    @Override // T50.Y, e60.n0
    /* renamed from: b3, reason: merged with bridge method [inline-methods] */
    public T50.d0.c l0() {
        return this.n;
    }

    public void c3(boolean z) {
        this.o.j = z;
    }

    @Override // e60.n0
    public e60.g0 m0() {
        return this.o;
    }

    public static abstract class f extends T50.AbstractC0351t {
        public final java.io.ByteArrayOutputStream a;
        public byte[] b;

        public f() {
            this.a = new java.io.ByteArrayOutputStream();
        }

        @Override // T50.AbstractC0351t
        public int a(long j, java.nio.ByteBuffer byteBuffer) {
            byte[] bArrB = b();
            int i = (int) j;
            int iMin = java.lang.Math.min(byteBuffer.remaining(), bArrB.length - i);
            if (iMin == 0) {
                return -1;
            }
            byteBuffer.put(bArrB, i, iMin);
            return iMin;
        }

        public byte[] b() {
            if (this.b == null) {
                this.b = this.a.toByteArray();
            }
            return this.b;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            flush();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public abstract void flush();

        @Override // T50.AbstractC0351t, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            this.b = null;
            this.a.write(bArr, i, i2);
        }

        public /* synthetic */ f(T50.d0.f fVar) {
            this();
        }
    }

    public d0(T50.d0.a aVar) {
        super(aVar);
        this.n = new T50.d0.c(this);
        this.o = new T50.d0.e();
    }
}
