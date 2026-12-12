package r30;

/* renamed from: r30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1516c extends r30.C1514a {
    public static final java.util.logging.Logger p = java.util.logging.Logger.getLogger(r30.C1516c.class.getName());
    public final java.lang.String l;
    public final int m;
    public final byte[] n;
    public final byte[] o;

    public C1516c(int i, int i2, int i3, byte[] bArr) throws Z20.h, java.io.IOException {
        super(i, i2, i3, bArr);
        int iD = b30.C0522d.d(bArr);
        if (iD < 0) {
            throw new Z20.h("PngChunkIccp: No Profile Name");
        }
        byte[] bArr2 = new byte[iD];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, iD);
        java.lang.String str = new java.lang.String(bArr2, java.nio.charset.StandardCharsets.ISO_8859_1);
        this.l = str;
        byte b = bArr[iD + 1];
        this.m = b;
        int i4 = iD + 2;
        int length = bArr.length - i4;
        byte[] bArr3 = new byte[length];
        this.n = bArr3;
        java.lang.System.arraycopy(bArr, i4, bArr3, 0, length);
        java.util.logging.Logger logger = p;
        java.util.logging.Level level = java.util.logging.Level.FINEST;
        if (logger.isLoggable(level)) {
            logger.finest("ProfileName: " + str);
            logger.finest("ProfileName.length(): " + str.length());
            logger.finest("CompressionMethod: " + ((int) b));
            logger.finest("CompressedProfileLength: " + length);
            logger.finest("bytes.length: " + bArr.length);
        }
        this.o = b30.C0522d.g(new java.util.zip.InflaterInputStream(new java.io.ByteArrayInputStream(bArr3)));
        if (logger.isLoggable(level)) {
            logger.finest("UncompressedProfile: " + bArr.length);
        }
    }

    public byte[] r() {
        return (byte[]) this.o.clone();
    }
}
