package ot;

/* renamed from: ot.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1416a {

    @D60.l
    public static final ot.C1416a.C0161a f = new ot.C1416a.C0161a(null);

    @D60.l
    public final nt.f a;

    @D60.l
    public final android.content.Context b;

    @D60.l
    public final yt.d c;

    @D60.l
    public final java.lang.String d;

    @D60.m
    public final g.a<androidx.activity.result.ActivityResult> e;

    /* renamed from: ot.a$a, reason: collision with other inner class name */
    public static final class C0161a {
        public /* synthetic */ C0161a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final ot.C1416a a(@D60.l nt.f fVar, @D60.l android.content.Context context, @D60.l yt.d dVar, @D60.l java.lang.String str, @D60.m g.a<androidx.activity.result.ActivityResult> aVar) {
            kotlin.jvm.internal.K.p(fVar, "handler");
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(dVar, "routeRequest");
            kotlin.jvm.internal.K.p(str, "moduleName");
            return new ot.C1416a(fVar, context, dVar, str, aVar, null);
        }

        public C0161a() {
        }
    }

    /* renamed from: ot.a$b */
    public static final class b<T> implements java.util.Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ry.g.l(java.lang.Integer.valueOf(((yt.l) t).getPriority()), java.lang.Integer.valueOf(((yt.l) t2).getPriority()));
        }
    }

    public /* synthetic */ C1416a(nt.f fVar, android.content.Context context, yt.d dVar, java.lang.String str, g.a aVar, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, context, dVar, str, aVar);
    }

    public final boolean a(yt.o oVar, android.os.Bundle bundle) {
        java.util.Set<pt.C1436b> setK;
        nt.C1213b c1213bA = nt.C1215d.a.a();
        java.lang.Object obj = null;
        pt.c cVarA = c1213bA != null ? c1213bA.a() : null;
        if (cVarA == null || (setK = cVarA.b()) == null) {
            setK = Ny.z0.k();
        }
        if (!setK.isEmpty()) {
            java.lang.String str = (java.lang.String) Ny.S.E2(oVar.p());
            java.util.Iterator<T> it = setK.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                java.lang.Object next = it.next();
                if (kotlin.jvm.internal.K.g(((pt.C1436b) next).f(), str)) {
                    obj = next;
                    break;
                }
            }
            pt.C1436b c1436b = (pt.C1436b) obj;
            yt.i iVarK = oVar.k();
            if (c1436b != null) {
                java.util.Map<java.lang.String, java.lang.String> mapA = iVarK.a(bundle);
                if (cVarA == null) {
                    return true;
                }
                cVarA.a(c1436b.e(), mapA);
                return true;
            }
        }
        return false;
    }

    @D60.m
    public final java.lang.Object b(@D60.l Wy.f<? super yt.e> fVar) throws yt.f {
        java.lang.String string = this.c.h().toString();
        kotlin.jvm.internal.K.o(string, "routeRequest.uri.toString()");
        yt.o oVarM = this.a.m(this.d, string);
        if (oVarM == null) {
            throw new yt.f(string + "'s route info can't be found,plz register it correctly...");
        }
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : oVarM.l().entrySet()) {
            this.c.d().putString(entry.getKey(), entry.getValue());
        }
        if (a(oVarM, this.c.d())) {
            return yt.e.c.a;
        }
        java.util.List listX5 = Ny.S.x5(oVarM.n(), new ot.C1416a.b());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        nt.C1213b c1213bA = nt.C1215d.a.a();
        if (c1213bA != null) {
            Ny.M.r0(arrayList, c1213bA.c());
        }
        Ny.M.r0(arrayList, listX5);
        arrayList.add(new rt.C1540a(this.a, this.e));
        return new rt.C1541b(arrayList, 0, this.b, this.c, oVarM).c(this.c, fVar);
    }

    public C1416a(nt.f fVar, android.content.Context context, yt.d dVar, java.lang.String str, g.a<androidx.activity.result.ActivityResult> aVar) {
        this.a = fVar;
        this.b = context;
        this.c = dVar;
        this.d = str;
        this.e = aVar;
    }
}
