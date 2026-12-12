package ys;

/* renamed from: ys.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC1907a {

    @D60.l
    public static final ys.InterfaceC1907a.C0190a a = ys.InterfaceC1907a.C0190a.a;

    /* renamed from: ys.a$a, reason: collision with other inner class name */
    public static final class C0190a {
        public static final /* synthetic */ ys.InterfaceC1907a.C0190a a = new ys.InterfaceC1907a.C0190a();

        @D60.l
        public final ys.f a(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l ys.InterfaceC1907a.b bVar) {
            kotlin.jvm.internal.K.p(str, "url");
            kotlin.jvm.internal.K.p(str2, "clearUrl");
            kotlin.jvm.internal.K.p(bVar, "action");
            return new ys.f(str, str2, bVar);
        }
    }

    /* renamed from: ys.a$b */
    public interface b {
        @D60.m
        ys.InterfaceC1907a.c a(@D60.l ys.InterfaceC1907a interfaceC1907a);

        void b(@D60.l ys.InterfaceC1907a interfaceC1907a);
    }

    @x0.v(parameters = 1)
    /* renamed from: ys.a$c */
    public static final class c {
        public static final int c = 0;
        public final int a;

        @D60.l
        public final java.lang.String b;

        public c(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "fromUrl");
            this.a = i;
            this.b = str;
        }

        public static /* synthetic */ ys.InterfaceC1907a.c d(ys.InterfaceC1907a.c cVar, int i, java.lang.String str, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = cVar.a;
            }
            if ((i2 & 2) != 0) {
                str = cVar.b;
            }
            return cVar.c(i, str);
        }

        public final int a() {
            return this.a;
        }

        @D60.l
        public final java.lang.String b() {
            return this.b;
        }

        @D60.l
        public final ys.InterfaceC1907a.c c(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "fromUrl");
            return new ys.InterfaceC1907a.c(i, str);
        }

        public final int e() {
            return this.a;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ys.InterfaceC1907a.c)) {
                return false;
            }
            ys.InterfaceC1907a.c cVar = (ys.InterfaceC1907a.c) obj;
            return this.a == cVar.a && kotlin.jvm.internal.K.g(this.b, cVar.b);
        }

        @D60.l
        public final java.lang.String f() {
            return this.b;
        }

        public int hashCode() {
            return (java.lang.Integer.hashCode(this.a) * 31) + this.b.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "JumpInfo(count=" + this.a + ", fromUrl=" + this.b + ")";
        }
    }

    void A(boolean z);

    void l();

    void m(boolean z);

    void n(double d);

    @D60.l
    ys.InterfaceC1907a.b o();

    void p(boolean z);

    void q();

    void r(@D60.l java.lang.String str, @D60.l java.lang.String str2);

    void s(long j, boolean z);

    void t(@D60.l java.util.Map<java.lang.String, java.lang.Double> map, double d);

    @D60.l
    java.lang.String u();

    boolean v();

    void w(boolean z);

    void x();

    void y(@D60.l Hu.t tVar);

    void z();
}
