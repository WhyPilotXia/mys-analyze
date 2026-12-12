package m60;

/* renamed from: m60.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1150i extends m60.AbstractC1142a {
    public m60.AbstractC1150i.b i;

    /* renamed from: m60.i$a */
    public static final class a {
        public static final int e = 256;
        public m60.AbstractC1150i.a a;
        public final m60.F[] b = new m60.F[256];
        public int c;
        public int d;

        public void a(m60.F f) {
            m60.F[] fArr = this.b;
            int i = this.d;
            this.d = i + 1;
            fArr[i] = f;
        }

        public boolean b() {
            return this.c > 0;
        }

        public void c() {
            this.a = null;
            this.c = 0;
            this.d = 0;
        }

        public boolean d() {
            return this.c == this.d;
        }

        public boolean e() {
            return this.d == 256;
        }

        public m60.F f() {
            return this.b[this.c];
        }

        public m60.F g() {
            m60.F[] fArr = this.b;
            int i = this.c;
            this.c = i + 1;
            return fArr[i];
        }

        public void h() {
            this.d = 256;
            this.c = 256;
        }

        public void i() {
            this.d = 128;
            this.c = 128;
        }

        public void j(m60.F f) {
            m60.F[] fArr = this.b;
            int i = this.c - 1;
            this.c = i;
            fArr[i] = f;
        }
    }

    /* renamed from: m60.i$b */
    public static final class b {
        public m60.AbstractC1150i.a a;

        public void a() {
            this.a = null;
        }

        public void b(m60.AbstractC1150i.a aVar) {
            aVar.a = this.a;
            this.a = aVar;
        }

        public m60.AbstractC1150i.a c() {
            m60.AbstractC1150i.a aVar = this.a;
            if (aVar == null) {
                return new m60.AbstractC1150i.a();
            }
            this.a = aVar.a;
            aVar.c();
            return aVar;
        }
    }

    public AbstractC1150i(boolean z) {
        super(z);
        this.i = new m60.AbstractC1150i.b();
    }

    @Override // m60.AbstractC1161u
    public void c(m60.AbstractC1150i abstractC1150i) {
        this.i = abstractC1150i.i;
    }

    public AbstractC1150i(m60.AbstractC1161u abstractC1161u) throws java.io.IOException {
        super(abstractC1161u.a);
        this.i = new m60.AbstractC1150i.b();
        this.g = abstractC1161u.b();
        abstractC1161u.c(this);
        while (true) {
            m60.F fA = abstractC1161u.a();
            if (fA == null) {
                return;
            } else {
                d(fA);
            }
        }
    }
}
