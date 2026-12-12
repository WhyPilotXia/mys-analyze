package wt;

/* renamed from: wt.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1852b {

    @D60.l
    public final yt.h a;

    @D60.l
    public final yt.a b;

    public C1852b(@D60.l yt.h hVar, @D60.l yt.a aVar) {
        kotlin.jvm.internal.K.p(hVar, "bootStrapV2");
        kotlin.jvm.internal.K.p(aVar, "meta");
        this.a = hVar;
        this.b = aVar;
    }

    public static /* synthetic */ wt.C1852b d(wt.C1852b c1852b, yt.h hVar, yt.a aVar, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            hVar = c1852b.a;
        }
        if ((i & 2) != 0) {
            aVar = c1852b.b;
        }
        return c1852b.c(hVar, aVar);
    }

    @D60.l
    public final yt.h a() {
        return this.a;
    }

    @D60.l
    public final yt.a b() {
        return this.b;
    }

    @D60.l
    public final wt.C1852b c(@D60.l yt.h hVar, @D60.l yt.a aVar) {
        kotlin.jvm.internal.K.p(hVar, "bootStrapV2");
        kotlin.jvm.internal.K.p(aVar, "meta");
        return new wt.C1852b(hVar, aVar);
    }

    @D60.l
    public final yt.h e() {
        return this.a;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt.C1852b)) {
            return false;
        }
        wt.C1852b c1852b = (wt.C1852b) obj;
        return kotlin.jvm.internal.K.g(this.a, c1852b.a) && kotlin.jvm.internal.K.g(this.b, c1852b.b);
    }

    @D60.l
    public final yt.a f() {
        return this.b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "BootStrapV2Info(bootStrapV2=" + this.a + ", meta=" + this.b + ')';
    }
}
