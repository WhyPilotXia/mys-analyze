package F30;

/* renamed from: F30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0229a {
    public static final int g = -1;
    public final java.lang.String a;
    public final int b;
    public final java.util.List<C30.a> c;
    public final int d;
    public final A30.s e;
    public final boolean f;

    public C0229a(java.lang.String str, int i, C30.a aVar, int i2, A30.s sVar) {
        this(str, i, (java.util.List<C30.a>) java.util.Arrays.asList(aVar), i2, sVar);
    }

    public byte[] a(C30.a aVar, java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        return aVar.f(obj, byteOrder);
    }

    public java.lang.String b() {
        return this.b + " (0x" + java.lang.Integer.toHexString(this.b) + ": " + this.a + "): ";
    }

    public java.lang.Object c(z30.f fVar) throws Z20.h {
        return fVar.l().e(fVar);
    }

    public boolean d() {
        return this.f;
    }

    public boolean e() {
        return false;
    }

    public java.lang.String toString() {
        return "[TagInfo. tag: " + this.b + " (0x" + java.lang.Integer.toHexString(this.b) + ", name: " + this.a + "]";
    }

    public C0229a(java.lang.String str, int i, C30.a aVar, int i2, A30.s sVar, boolean z) {
        this(str, i, (java.util.List<C30.a>) java.util.Arrays.asList(aVar), i2, sVar, z);
    }

    public C0229a(java.lang.String str, int i, C30.a aVar, int i2) {
        this(str, i, (java.util.List<C30.a>) java.util.Arrays.asList(aVar), i2, A30.s.EXIF_DIRECTORY_UNKNOWN);
    }

    public C0229a(java.lang.String str, int i, C30.a aVar) {
        this(str, i, aVar, -1, A30.s.EXIF_DIRECTORY_UNKNOWN);
    }

    public C0229a(java.lang.String str, int i, java.util.List<C30.a> list, int i2, A30.s sVar) {
        this(str, i, list, i2, sVar, false);
    }

    public C0229a(java.lang.String str, int i, java.util.List<C30.a> list, int i2, A30.s sVar, boolean z) {
        this.a = str;
        this.b = i;
        this.c = java.util.Collections.unmodifiableList(new java.util.ArrayList(list));
        this.d = i2;
        this.e = sVar;
        this.f = z;
    }
}
