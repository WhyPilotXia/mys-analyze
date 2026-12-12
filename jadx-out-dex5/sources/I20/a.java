package I20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends J20.b {
    public static final int n = 65536;
    public static final int o = 4;
    public static final int p = 15;
    public static final int q = 240;
    public int l;
    public I20.a.b m;

    /* renamed from: I20.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0029a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[I20.a.b.values().length];
            a = iArr;
            try {
                iArr[I20.a.b.EOF.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[I20.a.b.NO_BLOCK.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[I20.a.b.IN_LITERAL.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[I20.a.b.LOOKING_FOR_BACK_REFERENCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[I20.a.b.IN_BACK_REFERENCE.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        NO_BLOCK,
        IN_LITERAL,
        LOOKING_FOR_BACK_REFERENCE,
        IN_BACK_REFERENCE,
        EOF
    }

    public a(java.io.InputStream inputStream) throws java.io.IOException {
        super(inputStream, 65536);
        this.m = I20.a.b.NO_BLOCK;
    }

    public final boolean V() throws java.io.IOException {
        try {
            int iB = (int) Y20.f.b(this.k, 2);
            int i = this.l;
            long jX = i;
            if (i == 15) {
                jX += X();
            }
            if (jX < 0) {
                throw new java.io.IOException("Illegal block with a negative match length found");
            }
            try {
                B(iB, jX + 4);
                this.m = I20.a.b.IN_BACK_REFERENCE;
                return true;
            } catch (java.lang.IllegalArgumentException e) {
                throw new java.io.IOException("Illegal block with bad offset found", e);
            }
        } catch (java.io.IOException e2) {
            if (this.l == 0) {
                return false;
            }
            throw e2;
        }
    }

    public final long X() throws java.io.IOException {
        int iX;
        long j = 0;
        do {
            iX = x();
            if (iX == -1) {
                throw new java.io.IOException("Premature end of stream while parsing length");
            }
            j += iX;
        } while (iX == 255);
        return j;
    }

    public final void a0() throws java.io.IOException {
        int iX = x();
        if (iX == -1) {
            throw new java.io.IOException("Premature end of stream while looking for next block");
        }
        this.l = iX & 15;
        long jX = (iX & 240) >> 4;
        if (jX == 15) {
            jX += X();
        }
        if (jX < 0) {
            throw new java.io.IOException("Illegal block with a negative literal size found");
        }
        P(jX);
        this.m = I20.a.b.IN_LITERAL;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = I20.a.C0029a.a[this.m.ordinal()];
        if (i3 == 1) {
            return -1;
        }
        if (i3 == 2) {
            a0();
        } else if (i3 != 3) {
            if (i3 != 4) {
                if (i3 != 5) {
                    throw new java.io.IOException("Unknown stream state " + this.m);
                }
            } else if (!V()) {
                this.m = I20.a.b.EOF;
                return -1;
            }
            int iR = r(bArr, i, i2);
            if (!j()) {
                this.m = I20.a.b.NO_BLOCK;
            }
            return iR > 0 ? iR : read(bArr, i, i2);
        }
        int iW = w(bArr, i, i2);
        if (!j()) {
            this.m = I20.a.b.LOOKING_FOR_BACK_REFERENCE;
        }
        return iW > 0 ? iW : read(bArr, i, i2);
    }
}
