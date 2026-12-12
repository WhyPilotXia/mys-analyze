package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends z30.e {
    public final java.nio.ByteOrder d;
    public final int e;
    public final long f;

    public g(java.nio.ByteOrder byteOrder, int i, long j) {
        super(0L, 8);
        this.d = byteOrder;
        this.e = i;
        this.f = j;
    }

    @Override // z30.e
    public java.lang.String b() {
        return "TIFF Header";
    }
}
