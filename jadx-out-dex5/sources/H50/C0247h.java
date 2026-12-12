package H50;

/* renamed from: H50.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0247h extends java.io.IOException {
    public static final long b = 1;
    public e60.K.a a;

    public C0247h(e60.K.a aVar, e60.AbstractC0782b abstractC0782b, java.lang.String str) {
        super(java.text.MessageFormat.format(P50.a.d().m8, aVar.getMessageId(), abstractC0782b.Q(), str));
        this.a = aVar;
    }

    @A50.b
    public e60.K.a a() {
        return this.a;
    }

    public C0247h(e60.AbstractC0782b abstractC0782b, java.lang.String str) {
        super(java.text.MessageFormat.format(P50.a.d().l8, abstractC0782b.Q(), str));
    }

    public C0247h(e60.M m, java.lang.String str) {
        super(java.text.MessageFormat.format(P50.a.d().l8, m.Q(), str));
    }

    public C0247h(java.lang.String str) {
        super(str);
    }

    public C0247h(java.lang.String str, java.lang.Throwable th) {
        super(str);
        initCause(th);
    }
}
