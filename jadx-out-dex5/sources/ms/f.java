package ms;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f implements gp.b {
    public static final int e = 8;
    public final int a;
    public final int b;

    @D60.l
    public final ms.g c;

    @D60.l
    public final gp.c d;

    public f(int i, int i2, @D60.l ms.g gVar, @D60.l gp.c cVar) {
        kotlin.jvm.internal.K.p(gVar, "identification");
        kotlin.jvm.internal.K.p(cVar, "symbol");
        this.a = i;
        this.b = i2;
        this.c = gVar;
        this.d = cVar;
    }

    @D60.l
    public gp.c a() {
        return this.d;
    }

    public boolean c(@D60.l gp.b bVar) {
        return gp.b.a.a(this, bVar);
    }

    @D60.l
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ms.g b() {
        return this.c;
    }

    public int getEndIndex() {
        return this.b;
    }

    public int getStartIndex() {
        return this.a;
    }
}
