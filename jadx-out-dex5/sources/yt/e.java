package yt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class e {

    public static final class a extends yt.e {

        @D60.m
        public final yt.n a;

        public a(@D60.m yt.n nVar) {
            super(null);
            this.a = nVar;
        }

        public static /* synthetic */ yt.e.a c(yt.e.a aVar, yt.n nVar, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                nVar = aVar.a;
            }
            return aVar.b(nVar);
        }

        @D60.m
        public final yt.n a() {
            return this.a;
        }

        @D60.l
        public final yt.e.a b(@D60.m yt.n nVar) {
            return new yt.e.a(nVar);
        }

        @D60.m
        public final yt.n d() {
            return this.a;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof yt.e.a) && kotlin.jvm.internal.K.g(this.a, ((yt.e.a) obj).a);
        }

        public int hashCode() {
            yt.n nVar = this.a;
            if (nVar == null) {
                return 0;
            }
            return nVar.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "Abort(e=" + this.a + ')';
        }
    }

    public static final class b extends yt.e {

        @D60.l
        public static final yt.e.b a = new yt.e.b();

        public b() {
            super(null);
        }
    }

    public static final class c extends yt.e {

        @D60.l
        public static final yt.e.c a = new yt.e.c();

        public c() {
            super(null);
        }
    }

    public /* synthetic */ e(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public e() {
    }
}
