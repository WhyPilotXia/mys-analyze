package cs;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j implements cs.k {
    public static final int d = 0;

    @D60.l
    public final java.lang.String a;
    public final int b;

    @D60.l
    public final kotlin.jvm.functions.Function1<android.content.Context, android.view.View> c;

    /* JADX WARN: Multi-variable type inference failed */
    public j(@D60.l java.lang.String str, int i, @D60.l kotlin.jvm.functions.Function1<? super android.content.Context, ? extends android.view.View> function1) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(function1, "viewCreator");
        this.a = str;
        this.b = i;
        this.c = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ cs.j f(cs.j jVar, java.lang.String str, int i, kotlin.jvm.functions.Function1 function1, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = jVar.a;
        }
        if ((i2 & 2) != 0) {
            i = jVar.b;
        }
        if ((i2 & 4) != 0) {
            function1 = jVar.c;
        }
        return jVar.e(str, i, function1);
    }

    @Override // cs.k
    public int a() {
        return this.b;
    }

    @D60.l
    public final java.lang.String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    @D60.l
    public final kotlin.jvm.functions.Function1<android.content.Context, android.view.View> d() {
        return this.c;
    }

    @D60.l
    public final cs.j e(@D60.l java.lang.String str, int i, @D60.l kotlin.jvm.functions.Function1<? super android.content.Context, ? extends android.view.View> function1) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(function1, "viewCreator");
        return new cs.j(str, i, function1);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cs.j)) {
            return false;
        }
        cs.j jVar = (cs.j) obj;
        return kotlin.jvm.internal.K.g(this.a, jVar.a) && this.b == jVar.b && kotlin.jvm.internal.K.g(this.c, jVar.c);
    }

    @D60.l
    public final kotlin.jvm.functions.Function1<android.content.Context, android.view.View> g() {
        return this.c;
    }

    @Override // cs.k
    @D60.l
    public java.lang.String getKey() {
        return this.a;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + java.lang.Integer.hashCode(this.b)) * 31) + this.c.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "ViewPreloadConfig(key=" + this.a + ", preloadCount=" + this.b + ", viewCreator=" + this.c + ")";
    }
}
