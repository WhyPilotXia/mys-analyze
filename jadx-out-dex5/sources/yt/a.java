package yt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public final java.lang.String a;

    @D60.l
    public final int[] b;

    @D60.l
    public final yt.m c;

    @D60.l
    public final java.lang.String d;

    @D60.l
    public final java.lang.String[] e;

    public a() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ yt.a g(yt.a aVar, java.lang.String str, int[] iArr, yt.m mVar, java.lang.String str2, java.lang.String[] strArr, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = aVar.a;
        }
        if ((i & 2) != 0) {
            iArr = aVar.b;
        }
        int[] iArr2 = iArr;
        if ((i & 4) != 0) {
            mVar = aVar.c;
        }
        yt.m mVar2 = mVar;
        if ((i & 8) != 0) {
            str2 = aVar.d;
        }
        java.lang.String str3 = str2;
        if ((i & 16) != 0) {
            strArr = aVar.e;
        }
        return aVar.f(str, iArr2, mVar2, str3, strArr);
    }

    @D60.l
    public final java.lang.String a() {
        return this.a;
    }

    @D60.l
    public final int[] b() {
        return this.b;
    }

    @D60.l
    public final yt.m c() {
        return this.c;
    }

    @D60.l
    public final java.lang.String d() {
        return this.d;
    }

    @D60.l
    public final java.lang.String[] e() {
        return this.e;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.K.g(yt.a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new java.lang.NullPointerException("null cannot be cast to non-null type com.mihoyo.router.model.BootStrapV2Meta");
        }
        yt.a aVar = (yt.a) obj;
        return kotlin.jvm.internal.K.g(this.a, aVar.a) && java.util.Arrays.equals(this.b, aVar.b) && this.c == aVar.c && kotlin.jvm.internal.K.g(this.d, aVar.d) && java.util.Arrays.equals(this.e, aVar.e);
    }

    @D60.l
    public final yt.a f(@D60.l java.lang.String str, @D60.l int[] iArr, @D60.l yt.m mVar, @D60.l java.lang.String str2, @D60.l java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(str, "id");
        kotlin.jvm.internal.K.p(iArr, "step");
        kotlin.jvm.internal.K.p(mVar, "environment");
        kotlin.jvm.internal.K.p(str2, "description");
        kotlin.jvm.internal.K.p(strArr, "dependencies");
        return new yt.a(str, iArr, mVar, str2, strArr);
    }

    @D60.l
    public final java.lang.String[] h() {
        return this.e;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + java.util.Arrays.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + java.util.Arrays.hashCode(this.e);
    }

    @D60.l
    public final java.lang.String i() {
        return this.d;
    }

    @D60.l
    public final yt.m j() {
        return this.c;
    }

    @D60.l
    public final java.lang.String k() {
        return this.a;
    }

    @D60.l
    public final int[] l() {
        return this.b;
    }

    @D60.l
    public java.lang.String toString() {
        return "BootStrapV2Meta(id=" + this.a + ", step=" + java.util.Arrays.toString(this.b) + ", environment=" + this.c + ", description=" + this.d + ", dependencies=" + java.util.Arrays.toString(this.e) + ')';
    }

    public a(@D60.l java.lang.String str, @D60.l int[] iArr, @D60.l yt.m mVar, @D60.l java.lang.String str2, @D60.l java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(str, "id");
        kotlin.jvm.internal.K.p(iArr, "step");
        kotlin.jvm.internal.K.p(mVar, "environment");
        kotlin.jvm.internal.K.p(str2, "description");
        kotlin.jvm.internal.K.p(strArr, "dependencies");
        this.a = str;
        this.b = iArr;
        this.c = mVar;
        this.d = str2;
        this.e = strArr;
    }

    public /* synthetic */ a(java.lang.String str, int[] iArr, yt.m mVar, java.lang.String str2, java.lang.String[] strArr, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new int[0] : iArr, (i & 4) != 0 ? yt.m.BACKGROUND : mVar, (i & 8) == 0 ? str2 : "", (i & 16) != 0 ? new java.lang.String[0] : strArr);
    }
}
