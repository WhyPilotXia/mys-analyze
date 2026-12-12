package K30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class g implements K30.f {
    private static final /* synthetic */ K30.g[] $VALUES;
    public static final K30.g DATA_TYPE;
    public static final K30.g DESC_TYPE;
    private static final java.util.logging.Logger LOGGER;
    public static final K30.g MULTI_LOCALIZED_UNICODE_TYPE;
    public static final K30.g SIGNATURE_TYPE;
    public static final K30.g TEXT_TYPE;
    public final java.lang.String name;
    public final int signature;

    public enum a extends K30.g {
        public a(java.lang.String str, int i, java.lang.String str2, int i2) {
            super(str, i, str2, i2, null);
        }

        @Override // K30.f
        public void dump(java.lang.String str, byte[] bArr) throws Z20.h, java.io.IOException {
            java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
            try {
                java.nio.ByteOrder byteOrder = java.nio.ByteOrder.BIG_ENDIAN;
                b30.C0522d.o("type_signature", byteArrayInputStream, "ICC: corrupt tag data", byteOrder);
                b30.C0522d.o(e60.C0802s.p0, byteArrayInputStream, "ICC: corrupt tag data", byteOrder);
                java.lang.String str2 = new java.lang.String(bArr, 12, b30.C0522d.o("stringLength", byteArrayInputStream, "ICC: corrupt tag data", byteOrder) - 1, java.nio.charset.StandardCharsets.US_ASCII);
                K30.g.LOGGER.fine(str + "s: '" + str2 + "'");
                byteArrayInputStream.close();
            } catch (java.lang.Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    static {
        K30.g.a aVar = new K30.g.a("DESC_TYPE", 0, "descType", 1684370275);
        DESC_TYPE = aVar;
        K30.g gVar = new K30.g("DATA_TYPE", 1, "dataType", 1684108385) { // from class: K30.g.b
            {
                K30.g.a aVar2 = null;
            }

            @Override // K30.f
            public void dump(java.lang.String str, byte[] bArr) throws Z20.h, java.io.IOException {
                java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
                try {
                    b30.C0522d.o("type_signature", byteArrayInputStream, "ICC: corrupt tag data", java.nio.ByteOrder.BIG_ENDIAN);
                    byteArrayInputStream.close();
                } catch (java.lang.Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        };
        DATA_TYPE = gVar;
        K30.g gVar2 = new K30.g("MULTI_LOCALIZED_UNICODE_TYPE", 2, "multiLocalizedUnicodeType", 1835824483) { // from class: K30.g.c
            {
                K30.g.a aVar2 = null;
            }

            @Override // K30.f
            public void dump(java.lang.String str, byte[] bArr) throws Z20.h, java.io.IOException {
                java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
                try {
                    b30.C0522d.o("type_signature", byteArrayInputStream, "ICC: corrupt tag data", java.nio.ByteOrder.BIG_ENDIAN);
                    byteArrayInputStream.close();
                } catch (java.lang.Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        };
        MULTI_LOCALIZED_UNICODE_TYPE = gVar2;
        K30.g gVar3 = new K30.g("SIGNATURE_TYPE", 3, "signatureType", 1936287520) { // from class: K30.g.d
            {
                K30.g.a aVar2 = null;
            }

            @Override // K30.f
            public void dump(java.lang.String str, byte[] bArr) throws Z20.h, java.io.IOException {
                java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
                try {
                    java.nio.ByteOrder byteOrder = java.nio.ByteOrder.BIG_ENDIAN;
                    b30.C0522d.o("type_signature", byteArrayInputStream, "ICC: corrupt tag data", byteOrder);
                    b30.C0522d.o(e60.C0802s.p0, byteArrayInputStream, "ICC: corrupt tag data", byteOrder);
                    int iO = b30.C0522d.o("theSignature ", byteArrayInputStream, "ICC: corrupt tag data", byteOrder);
                    K30.g.LOGGER.fine(str + "theSignature: " + java.lang.Integer.toHexString(iO) + " (" + new java.lang.String(new byte[]{(byte) ((iO >> 24) & 255), (byte) ((iO >> 16) & 255), (byte) ((iO >> 8) & 255), (byte) (iO & 255)}, java.nio.charset.StandardCharsets.US_ASCII) + ")");
                    byteArrayInputStream.close();
                } catch (java.lang.Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        };
        SIGNATURE_TYPE = gVar3;
        K30.g gVar4 = new K30.g("TEXT_TYPE", 4, "textType", 1952807028) { // from class: K30.g.e
            {
                K30.g.a aVar2 = null;
            }

            @Override // K30.f
            public void dump(java.lang.String str, byte[] bArr) throws Z20.h, java.io.IOException {
                java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
                try {
                    java.nio.ByteOrder byteOrder = java.nio.ByteOrder.BIG_ENDIAN;
                    b30.C0522d.o("type_signature", byteArrayInputStream, "ICC: corrupt tag data", byteOrder);
                    b30.C0522d.o(e60.C0802s.p0, byteArrayInputStream, "ICC: corrupt tag data", byteOrder);
                    java.lang.String str2 = new java.lang.String(bArr, 8, bArr.length - 8, java.nio.charset.StandardCharsets.US_ASCII);
                    K30.g.LOGGER.fine(str + "s: '" + str2 + "'");
                    byteArrayInputStream.close();
                } catch (java.lang.Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        };
        TEXT_TYPE = gVar4;
        $VALUES = new K30.g[]{aVar, gVar, gVar2, gVar3, gVar4};
        LOGGER = java.util.logging.Logger.getLogger(K30.g.class.getName());
    }

    public /* synthetic */ g(java.lang.String str, int i, java.lang.String str2, int i2, K30.g.a aVar) {
        this(str, i, str2, i2);
    }

    public static K30.g valueOf(java.lang.String str) {
        return (K30.g) java.lang.Enum.valueOf(K30.g.class, str);
    }

    public static K30.g[] values() {
        return (K30.g[]) $VALUES.clone();
    }

    @Override // K30.f
    public java.lang.String getName() {
        return this.name;
    }

    @Override // K30.f
    public int getSignature() {
        return this.signature;
    }

    private g(java.lang.String str, int i, java.lang.String str2, int i2) {
        this.name = str2;
        this.signature = i2;
    }
}
