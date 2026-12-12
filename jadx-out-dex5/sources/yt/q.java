package yt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class q {

    @D60.l
    public final yt.j a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final yt.m c;

    public q(@D60.l yt.j jVar, @D60.l java.lang.String str, @D60.l yt.m mVar) {
        kotlin.jvm.internal.K.p(jVar, "instance");
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(mVar, "environment");
        this.a = jVar;
        this.b = str;
        this.c = mVar;
    }

    public static /* synthetic */ yt.q e(yt.q qVar, yt.j jVar, java.lang.String str, yt.m mVar, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            jVar = qVar.a;
        }
        if ((i & 2) != 0) {
            str = qVar.b;
        }
        if ((i & 4) != 0) {
            mVar = qVar.c;
        }
        return qVar.d(jVar, str, mVar);
    }

    @D60.l
    public final yt.j a() {
        return this.a;
    }

    @D60.l
    public final java.lang.String b() {
        return this.b;
    }

    @D60.l
    public final yt.m c() {
        return this.c;
    }

    @D60.l
    public final yt.q d(@D60.l yt.j jVar, @D60.l java.lang.String str, @D60.l yt.m mVar) {
        kotlin.jvm.internal.K.p(jVar, "instance");
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(mVar, "environment");
        return new yt.q(jVar, str, mVar);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt.q)) {
            return false;
        }
        yt.q qVar = (yt.q) obj;
        return kotlin.jvm.internal.K.g(this.a, qVar.a) && kotlin.jvm.internal.K.g(this.b, qVar.b) && this.c == qVar.c;
    }

    @D60.l
    public final yt.m f() {
        return this.c;
    }

    @D60.l
    public final yt.j g() {
        return this.a;
    }

    @D60.l
    public final java.lang.String h() {
        return this.b;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "TaskMeta(instance=" + this.a + ", name=" + this.b + ", environment=" + this.c + ')';
    }
}
