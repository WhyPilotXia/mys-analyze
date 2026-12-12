package m60;

/* renamed from: m60.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1159s {
    public static final m60.C1159s c = new m60.C1159s("Signed-off-by");
    public static final m60.C1159s d = new m60.C1159s("Acked-by");
    public static final m60.C1159s e = new m60.C1159s("CC");
    public final java.lang.String a;
    public final byte[] b;

    public C1159s(java.lang.String str) {
        this.a = str;
        this.b = e60.C0805v.b(str.toLowerCase(java.util.Locale.ROOT));
    }

    public java.lang.String a() {
        return this.a;
    }

    public java.lang.String toString() {
        return "FooterKey[" + this.a + "]";
    }
}
