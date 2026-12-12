package ht;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class n {

    @D60.l
    public final java.lang.String a;

    @D60.l
    public final android.os.Bundle b;

    public n(@D60.l java.lang.String str, @D60.l android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(str, "action");
        kotlin.jvm.internal.K.p(bundle, "data");
        this.a = str;
        this.b = bundle;
    }

    public static /* synthetic */ ht.n d(ht.n nVar, java.lang.String str, android.os.Bundle bundle, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = nVar.a;
        }
        if ((i & 2) != 0) {
            bundle = nVar.b;
        }
        return nVar.c(str, bundle);
    }

    @D60.l
    public final java.lang.String a() {
        return this.a;
    }

    @D60.l
    public final android.os.Bundle b() {
        return this.b;
    }

    @D60.l
    public final ht.n c(@D60.l java.lang.String str, @D60.l android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(str, "action");
        kotlin.jvm.internal.K.p(bundle, "data");
        return new ht.n(str, bundle);
    }

    @D60.l
    public final java.lang.String e() {
        return this.a;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ht.n)) {
            return false;
        }
        ht.n nVar = (ht.n) obj;
        return kotlin.jvm.internal.K.g(this.a, nVar.a) && kotlin.jvm.internal.K.g(this.b, nVar.b);
    }

    @D60.l
    public final android.os.Bundle f() {
        return this.b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "ReactEvent(action=" + this.a + ", data=" + this.b + ")";
    }
}
