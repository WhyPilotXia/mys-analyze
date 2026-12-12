package gt;

/* renamed from: gt.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0981e {
    public final boolean a;

    public C0981e() {
        this(false, 1, null);
    }

    public static /* synthetic */ gt.C0981e c(gt.C0981e c0981e, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = c0981e.a;
        }
        return c0981e.b(z);
    }

    public final boolean a() {
        return this.a;
    }

    @D60.l
    public final gt.C0981e b(boolean z) {
        return new gt.C0981e(z);
    }

    public final boolean d() {
        return this.a;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gt.C0981e) && this.a == ((gt.C0981e) obj).a;
    }

    public int hashCode() {
        return java.lang.Boolean.hashCode(this.a);
    }

    @D60.l
    public java.lang.String toString() {
        return "MHYInitFlags(isDebug=" + this.a + ")";
    }

    public C0981e(boolean z) {
        this.a = z;
    }

    public /* synthetic */ C0981e(boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
