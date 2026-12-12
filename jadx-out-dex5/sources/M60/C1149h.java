package m60;

/* renamed from: m60.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1149h {
    public m60.C1149h.b a = new m60.C1149h.b();
    public m60.C1149h.a b;
    public m60.C1149h.a c;

    /* renamed from: m60.h$a */
    public static final class a {
        public static final int e = 256;
        public m60.C1149h.a a;
        public final m60.J[] b = new m60.J[256];
        public int c;
        public int d;

        public void a(m60.J j) {
            m60.J[] jArr = this.b;
            int i = this.d;
            this.d = i + 1;
            jArr[i] = j;
        }

        public void b() {
            this.a = null;
            this.c = 0;
            this.d = 0;
        }

        public boolean c() {
            return this.c == this.d;
        }

        public boolean d() {
            return this.d == 256;
        }

        public m60.J e() {
            m60.J[] jArr = this.b;
            int i = this.c;
            this.c = i + 1;
            return jArr[i];
        }
    }

    /* renamed from: m60.h$b */
    public static final class b {
        public m60.C1149h.a a;

        public void a(m60.C1149h.a aVar) {
            aVar.a = this.a;
            this.a = aVar;
        }

        public m60.C1149h.a b() {
            m60.C1149h.a aVar = this.a;
            if (aVar == null) {
                return new m60.C1149h.a();
            }
            this.a = aVar.a;
            aVar.b();
            return aVar;
        }
    }

    public void a(m60.J j) {
        m60.C1149h.a aVarB = this.c;
        if (aVarB == null) {
            m60.C1149h.a aVarB2 = this.a.b();
            aVarB2.a(j);
            this.b = aVarB2;
            this.c = aVarB2;
            return;
        }
        if (aVarB.d()) {
            aVarB = this.a.b();
            this.c.a = aVarB;
            this.c = aVarB;
        }
        aVarB.a(j);
    }

    public m60.J b() {
        m60.C1149h.a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        m60.J jE = aVar.e();
        if (aVar.c()) {
            m60.C1149h.a aVar2 = aVar.a;
            this.b = aVar2;
            if (aVar2 == null) {
                this.c = null;
            }
            this.a.a(aVar);
        }
        return jE;
    }
}
