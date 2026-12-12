package cs;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i implements cs.k {
    public static final int d = 0;
    public final int a;

    @D60.l
    public final java.lang.String b;
    public final int c;

    public i(@i.J int i, @D60.l java.lang.String str, int i2) {
        kotlin.jvm.internal.K.p(str, "key");
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public static /* synthetic */ cs.i f(cs.i iVar, int i, java.lang.String str, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            i = iVar.a;
        }
        if ((i3 & 2) != 0) {
            str = iVar.b;
        }
        if ((i3 & 4) != 0) {
            i2 = iVar.c;
        }
        return iVar.e(i, str, i2);
    }

    @Override // cs.k
    public int a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    @D60.l
    public final java.lang.String c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    @D60.l
    public final cs.i e(@i.J int i, @D60.l java.lang.String str, int i2) {
        kotlin.jvm.internal.K.p(str, "key");
        return new cs.i(i, str, i2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cs.i)) {
            return false;
        }
        cs.i iVar = (cs.i) obj;
        return this.a == iVar.a && kotlin.jvm.internal.K.g(this.b, iVar.b) && this.c == iVar.c;
    }

    public final int g() {
        return this.a;
    }

    @Override // cs.k
    @D60.l
    public java.lang.String getKey() {
        return this.b;
    }

    public int hashCode() {
        return (((java.lang.Integer.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + java.lang.Integer.hashCode(this.c);
    }

    @D60.l
    public java.lang.String toString() {
        return "ResourceLayoutPreloadConfig(res=" + this.a + ", key=" + this.b + ", preloadCount=" + this.c + ")";
    }
}
