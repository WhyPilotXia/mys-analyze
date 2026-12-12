package mt;

/* renamed from: mt.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1165a {
    public static final nf.g a = new nf.h().e().x().d();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: mt.a$a, reason: collision with other inner class name */
    public static final class C0147a<T> extends com.mihoyo.gson.reflect.a<T> {
    }

    public static final nf.g a() {
        return a;
    }

    public static final /* synthetic */ <T> T b(nf.g gVar, java.io.Reader reader) {
        kotlin.jvm.internal.K.p(gVar, "<this>");
        kotlin.jvm.internal.K.p(reader, "reader");
        kotlin.jvm.internal.K.w();
        return (T) gVar.j(reader, new mt.C1165a.C0147a().getType());
    }
}
