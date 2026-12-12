package z20;

/* renamed from: z20.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1915h {
    public static final java.util.Map<z20.r, z20.AbstractC1914g> a = new z20.C1915h.a();

    /* renamed from: z20.h$a */
    public static class a extends java.util.HashMap<z20.r, z20.AbstractC1914g> {
        public static final long a = 1664829131806520867L;

        public a() {
            put(z20.r.COPY, new z20.C1915h.d());
            put(z20.r.LZMA, new z20.C1919l());
            put(z20.r.LZMA2, new z20.C1918k());
            put(z20.r.DEFLATE, new z20.C1915h.f());
            put(z20.r.DEFLATE64, new z20.C1915h.e());
            put(z20.r.BZIP2, new z20.C1915h.c());
            put(z20.r.AES256SHA256, new z20.C1908a());
            put(z20.r.BCJ_X86_FILTER, new z20.C1915h.b(new org.tukaani.xz.X86Options()));
            put(z20.r.BCJ_PPC_FILTER, new z20.C1915h.b(new org.tukaani.xz.PowerPCOptions()));
            put(z20.r.BCJ_IA64_FILTER, new z20.C1915h.b(new org.tukaani.xz.IA64Options()));
            put(z20.r.BCJ_ARM_FILTER, new z20.C1915h.b(new org.tukaani.xz.ARMOptions()));
            put(z20.r.BCJ_ARM_THUMB_FILTER, new z20.C1915h.b(new org.tukaani.xz.ARMThumbOptions()));
            put(z20.r.BCJ_SPARC_FILTER, new z20.C1915h.b(new org.tukaani.xz.SPARCOptions()));
            put(z20.r.DELTA_FILTER, new z20.C1916i());
        }
    }

    /* renamed from: z20.h$b */
    public static class b extends z20.AbstractC1914g {
        public final org.tukaani.xz.FilterOptions b;

        public b(org.tukaani.xz.FilterOptions filterOptions) {
            super(new java.lang.Class[0]);
            this.b = filterOptions;
        }

        @Override // z20.AbstractC1914g
        public java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException {
            try {
                return this.b.getInputStream(inputStream);
            } catch (java.lang.AssertionError e) {
                throw new java.io.IOException("BCJ filter used in " + str + " needs XZ for Java > 1.4 - see https://commons.apache.org/proper/commons-compress/limitations.html#7Z", e);
            }
        }

        @Override // z20.AbstractC1914g
        public java.io.OutputStream c(java.io.OutputStream outputStream, java.lang.Object obj) {
            return new Y20.q(this.b.getOutputStream(new org.tukaani.xz.FinishableWrapperOutputStream(outputStream)));
        }
    }

    /* renamed from: z20.h$c */
    public static class c extends z20.AbstractC1914g {
        public c() {
            super(java.lang.Number.class);
        }

        @Override // z20.AbstractC1914g
        public java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException {
            return new E20.a(inputStream);
        }

        @Override // z20.AbstractC1914g
        public java.io.OutputStream c(java.io.OutputStream outputStream, java.lang.Object obj) throws java.io.IOException {
            return new E20.b(outputStream, z20.AbstractC1914g.f(obj, 9));
        }
    }

    /* renamed from: z20.h$d */
    public static class d extends z20.AbstractC1914g {
        public d() {
            super(new java.lang.Class[0]);
        }

        @Override // z20.AbstractC1914g
        public java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException {
            return inputStream;
        }

        @Override // z20.AbstractC1914g
        public java.io.OutputStream c(java.io.OutputStream outputStream, java.lang.Object obj) {
            return outputStream;
        }
    }

    /* renamed from: z20.h$e */
    public static class e extends z20.AbstractC1914g {
        public e() {
            super(java.lang.Number.class);
        }

        @Override // z20.AbstractC1914g
        public java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException {
            return new G20.a(inputStream);
        }
    }

    /* renamed from: z20.h$f */
    public static class f extends z20.AbstractC1914g {
        public static final byte[] b = new byte[1];

        /* renamed from: z20.h$f$a */
        public static class a extends java.io.InputStream {
            public final java.util.zip.InflaterInputStream a;
            public java.util.zip.Inflater b;

            public a(java.util.zip.InflaterInputStream inflaterInputStream, java.util.zip.Inflater inflater) {
                this.a = inflaterInputStream;
                this.b = inflater;
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws java.io.IOException {
                try {
                    this.a.close();
                } finally {
                    this.b.end();
                }
            }

            @Override // java.io.InputStream
            public int read() throws java.io.IOException {
                return this.a.read();
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
                return this.a.read(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr) throws java.io.IOException {
                return this.a.read(bArr);
            }
        }

        /* renamed from: z20.h$f$b */
        public static class b extends java.io.OutputStream {
            public final java.util.zip.DeflaterOutputStream a;
            public java.util.zip.Deflater b;

            public b(java.util.zip.DeflaterOutputStream deflaterOutputStream, java.util.zip.Deflater deflater) {
                this.a = deflaterOutputStream;
                this.b = deflater;
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws java.io.IOException {
                try {
                    this.a.close();
                } finally {
                    this.b.end();
                }
            }

            @Override // java.io.OutputStream
            public void write(int i) throws java.io.IOException {
                this.a.write(i);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr) throws java.io.IOException {
                this.a.write(bArr);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
                this.a.write(bArr, i, i2);
            }
        }

        public f() {
            super(java.lang.Number.class);
        }

        @Override // z20.AbstractC1914g
        public java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException {
            java.util.zip.Inflater inflater = new java.util.zip.Inflater(true);
            return new z20.C1915h.f.a(new java.util.zip.InflaterInputStream(new java.io.SequenceInputStream(inputStream, new java.io.ByteArrayInputStream(b)), inflater), inflater);
        }

        @Override // z20.AbstractC1914g
        public java.io.OutputStream c(java.io.OutputStream outputStream, java.lang.Object obj) {
            java.util.zip.Deflater deflater = new java.util.zip.Deflater(z20.AbstractC1914g.f(obj, 9), true);
            return new z20.C1915h.f.b(new java.util.zip.DeflaterOutputStream(outputStream, deflater), deflater);
        }
    }

    public static java.io.InputStream a(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException {
        z20.AbstractC1914g abstractC1914gC = c(z20.r.byId(c1913f.a));
        if (abstractC1914gC != null) {
            return abstractC1914gC.b(str, inputStream, j, c1913f, bArr, i);
        }
        throw new java.io.IOException("Unsupported compression method " + java.util.Arrays.toString(c1913f.a) + " used in " + str);
    }

    public static java.io.OutputStream b(java.io.OutputStream outputStream, z20.r rVar, java.lang.Object obj) throws java.io.IOException {
        z20.AbstractC1914g abstractC1914gC = c(rVar);
        if (abstractC1914gC != null) {
            return abstractC1914gC.c(outputStream, obj);
        }
        throw new java.io.IOException("Unsupported compression method " + rVar);
    }

    public static z20.AbstractC1914g c(z20.r rVar) {
        return a.get(rVar);
    }
}
