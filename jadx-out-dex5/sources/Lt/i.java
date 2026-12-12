package Lt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i implements Rt.a {
    @Override // Rt.a
    public void a(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        Lt.e.c(str);
    }

    @Override // Rt.a
    public void b(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        Lt.e.d(str);
    }

    @Override // Rt.a
    public void c(@D60.l java.lang.String str, @D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(str, "content");
        kotlin.jvm.internal.K.p(th, "throwable");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("content:");
        sb.append(str);
        sb.append(", throwable:");
        java.lang.String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        sb.append(message);
        Lt.e.b(sb.toString());
    }

    @Override // Rt.a
    public void d(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        Lt.e.a(str);
    }

    @Override // Rt.a
    public void e(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        Lt.e.b(str);
    }

    @Override // Rt.a
    public void f(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        Lt.e.e(str);
    }
}
