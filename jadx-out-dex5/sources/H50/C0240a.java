package H50;

/* renamed from: H50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0240a extends java.io.IOException {
    public static final long c = 1;
    public final e60.C0780a a;
    public final java.util.Collection<e60.M> b;

    public C0240a(e60.C0780a c0780a, java.util.Collection<e60.M> collection) {
        super(java.text.MessageFormat.format(P50.a.d().k, c0780a.l()));
        this.a = c0780a;
        this.b = collection;
    }

    public e60.C0780a a() {
        return this.a;
    }

    public java.util.Collection<e60.M> b() {
        return this.b;
    }
}
