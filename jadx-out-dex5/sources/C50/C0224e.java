package C50;

/* renamed from: C50.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0224e extends C50.AbstractC0228i {
    public static final long d = 1;
    public e60.i0.c b;
    public e60.InterfaceC0783b0 c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0224e(java.lang.String str, e60.InterfaceC0783b0 interfaceC0783b0, e60.i0.c cVar, java.lang.Throwable th) {
        if (cVar != null) {
            str = java.lang.String.valueOf(str) + ". " + java.text.MessageFormat.format(P50.a.d().R9, cVar);
        }
        super(str, th);
        this.b = cVar;
        this.c = interfaceC0783b0;
    }

    public e60.InterfaceC0783b0 a() {
        return this.c;
    }

    public e60.i0.c b() {
        return this.b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0224e(java.lang.String str, e60.InterfaceC0783b0 interfaceC0783b0, e60.i0.c cVar) {
        if (cVar != null) {
            str = java.lang.String.valueOf(str) + ". " + java.text.MessageFormat.format(P50.a.d().R9, cVar);
        }
        super(str);
        this.b = cVar;
        this.c = interfaceC0783b0;
    }
}
