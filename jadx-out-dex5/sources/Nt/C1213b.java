package nt;

/* renamed from: nt.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1213b {

    @D60.l
    public final java.util.List<yt.l> a;

    @D60.l
    public final W00.N b;

    @D60.l
    public final pt.c c;
    public final boolean d;

    @D60.m
    public final wt.h e;

    /* renamed from: nt.b$a */
    public static final class a {

        @D60.l
        public final java.util.List<yt.l> a = new java.util.ArrayList();

        @D60.l
        public W00.N b = W00.m0.c();

        @D60.l
        public pt.c c = pt.C1435a.a;
        public boolean d;

        @D60.m
        public wt.h e;

        @D60.l
        public final nt.C1213b a() {
            return new nt.C1213b(this.a, this.b, this.c, this.d, this.e, null);
        }

        @D60.l
        public final nt.C1213b.a b(boolean z) {
            this.d = z;
            return this;
        }

        @D60.l
        public final nt.C1213b.a c(@D60.l java.util.List<? extends yt.l> list) {
            kotlin.jvm.internal.K.p(list, "interceptors");
            this.a.addAll(list);
            return this;
        }

        @D60.l
        public final nt.C1213b.a d(@D60.l wt.h hVar) {
            kotlin.jvm.internal.K.p(hVar, "listener");
            this.e = hVar;
            return this;
        }

        @D60.l
        public final nt.C1213b.a e(@D60.l pt.c cVar) {
            kotlin.jvm.internal.K.p(cVar, "strategy");
            this.c = cVar;
            return this;
        }

        @D60.l
        public final nt.C1213b.a f(@D60.l W00.N n) {
            kotlin.jvm.internal.K.p(n, "dispatcher");
            this.b = n;
            return this;
        }
    }

    public /* synthetic */ C1213b(java.util.List list, W00.N n, pt.c cVar, boolean z, wt.h hVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(list, n, cVar, z, hVar);
    }

    @D60.l
    public final pt.c a() {
        return this.c;
    }

    public final boolean b() {
        return this.d;
    }

    @D60.l
    public final java.util.List<yt.l> c() {
        return this.a;
    }

    @D60.m
    public final wt.h d() {
        return this.e;
    }

    @D60.l
    public final W00.N e() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1213b(java.util.List<? extends yt.l> list, W00.N n, pt.c cVar, boolean z, wt.h hVar) {
        this.a = list;
        this.b = n;
        this.c = cVar;
        this.d = z;
        this.e = hVar;
    }
}
