package Jr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l {
    public static final int b = 0;

    @com.google.gson.annotations.SerializedName("uid")
    @D60.l
    public final java.lang.String a;

    public l(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "uid");
        this.a = str;
    }

    public static /* synthetic */ Jr.l c(Jr.l lVar, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = lVar.a;
        }
        return lVar.b(str);
    }

    @D60.l
    public final java.lang.String a() {
        return this.a;
    }

    @D60.l
    public final Jr.l b(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "uid");
        return new Jr.l(str);
    }

    @D60.l
    public final java.lang.String d() {
        return this.a;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Jr.l) && kotlin.jvm.internal.K.g(this.a, ((Jr.l) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "UploadParams(uid=" + this.a + ")";
    }
}
