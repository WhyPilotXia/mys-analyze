package r30;

/* renamed from: r30.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1523j extends r30.AbstractC1525l {
    public static final java.util.logging.Logger n = java.util.logging.Logger.getLogger(r30.C1523j.class.getName());
    public final java.lang.String l;
    public final java.lang.String m;

    public C1523j(int i, int i2, int i3, byte[] bArr) throws Z20.h {
        super(i, i2, i3, bArr);
        int iD = b30.C0522d.d(bArr);
        if (iD < 0) {
            throw new Z20.h("PNG tEXt chunk keyword is not terminated.");
        }
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        java.lang.String str = new java.lang.String(bArr, 0, iD, charset);
        this.l = str;
        int i4 = iD + 1;
        java.lang.String str2 = new java.lang.String(bArr, i4, bArr.length - i4, charset);
        this.m = str2;
        java.util.logging.Logger logger = n;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest("Keyword: " + str);
            logger.finest("Text: " + str2);
        }
    }

    @Override // r30.AbstractC1525l
    public org.apache.commons.imaging.formats.png.m r() {
        return new org.apache.commons.imaging.formats.png.m.b(this.l, this.m);
    }

    @Override // r30.AbstractC1525l
    public java.lang.String s() {
        return this.l;
    }

    @Override // r30.AbstractC1525l
    public java.lang.String u() {
        return this.m;
    }
}
