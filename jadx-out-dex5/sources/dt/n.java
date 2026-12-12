package Dt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class n {

    @D60.l
    public final java.lang.String a;
    public final int b;

    @D60.l
    public final java.lang.String c;
    public final int d;

    @D60.l
    public final java.util.List<java.util.List<java.lang.Integer>> e;
    public final int f;
    public final boolean g;

    /* JADX WARN: Multi-variable type inference failed */
    public n(@D60.l java.lang.String str, int i, @D60.l java.lang.String str2, int i2, @D60.l java.util.List<? extends java.util.List<java.lang.Integer>> list, int i3, boolean z) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "value");
        kotlin.jvm.internal.K.p(list, "buckets");
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
        this.e = list;
        this.f = i3;
        this.g = z;
    }

    public static /* synthetic */ Dt.n i(Dt.n nVar, java.lang.String str, int i, java.lang.String str2, int i2, java.util.List list, int i3, boolean z, int i4, java.lang.Object obj) {
        if ((i4 & 1) != 0) {
            str = nVar.a;
        }
        if ((i4 & 2) != 0) {
            i = nVar.b;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            str2 = nVar.c;
        }
        java.lang.String str3 = str2;
        if ((i4 & 8) != 0) {
            i2 = nVar.d;
        }
        int i6 = i2;
        if ((i4 & 16) != 0) {
            list = nVar.e;
        }
        java.util.List list2 = list;
        if ((i4 & 32) != 0) {
            i3 = nVar.f;
        }
        int i7 = i3;
        if ((i4 & 64) != 0) {
            z = nVar.g;
        }
        return nVar.h(str, i5, str3, i6, list2, i7, z);
    }

    @D60.l
    public final java.lang.String a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    @D60.l
    public final java.lang.String c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    @D60.l
    public final java.util.List<java.util.List<java.lang.Integer>> e() {
        return this.e;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Dt.n)) {
            return false;
        }
        Dt.n nVar = (Dt.n) obj;
        return kotlin.jvm.internal.K.g(this.a, nVar.a) && this.b == nVar.b && kotlin.jvm.internal.K.g(this.c, nVar.c) && this.d == nVar.d && kotlin.jvm.internal.K.g(this.e, nVar.e) && this.f == nVar.f && this.g == nVar.g;
    }

    public final int f() {
        return this.f;
    }

    public final boolean g() {
        return this.g;
    }

    @D60.l
    public final Dt.n h(@D60.l java.lang.String str, int i, @D60.l java.lang.String str2, int i2, @D60.l java.util.List<? extends java.util.List<java.lang.Integer>> list, int i3, boolean z) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "value");
        kotlin.jvm.internal.K.p(list, "buckets");
        return new Dt.n(str, i, str2, i2, list, i3, z);
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + java.lang.Integer.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + java.lang.Integer.hashCode(this.d)) * 31) + this.e.hashCode()) * 31) + java.lang.Integer.hashCode(this.f)) * 31) + java.lang.Boolean.hashCode(this.g);
    }

    @D60.l
    public final java.util.List<java.util.List<java.lang.Integer>> j() {
        return this.e;
    }

    public final int k() {
        return this.b;
    }

    @D60.l
    public final java.lang.String l() {
        return this.a;
    }

    public final int m() {
        return this.d;
    }

    @D60.l
    public final java.lang.String n() {
        return this.c;
    }

    public final int o() {
        return this.f;
    }

    public final boolean p() {
        return this.g;
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoFlagGroupDebugInfo(key=" + this.a + ", groupIndex=" + this.b + ", value=" + this.c + ", percentage=" + this.d + ", buckets=" + this.e + ", whitelistCount=" + this.f + ", isMatched=" + this.g + ')';
    }
}
