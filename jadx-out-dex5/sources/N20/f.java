package N20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends J20.b {
    public static final int p = 3;
    public static final int q = 32768;
    public final int l;
    public int m;
    public N20.f.b n;
    public boolean o;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[N20.f.b.values().length];
            a = iArr;
            try {
                iArr[N20.f.b.NO_BLOCK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[N20.f.b.IN_LITERAL.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[N20.f.b.IN_BACK_REFERENCE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    public enum b {
        NO_BLOCK,
        IN_LITERAL,
        IN_BACK_REFERENCE
    }

    public f(java.io.InputStream inputStream) throws java.io.IOException {
        this(inputStream, 32768);
    }

    private void V() throws java.io.IOException {
        if (this.m == 0) {
            this.o = true;
            return;
        }
        int iX = x();
        if (iX == -1) {
            throw new java.io.IOException("Premature end of stream reading block start");
        }
        int i = iX & 3;
        if (i == 0) {
            int iX2 = X(iX);
            if (iX2 < 0) {
                throw new java.io.IOException("Illegal block with a negative literal size found");
            }
            this.m -= iX2;
            P(iX2);
            this.n = N20.f.b.IN_LITERAL;
            return;
        }
        if (i == 1) {
            int i2 = ((iX >> 2) & 7) + 4;
            if (i2 < 0) {
                throw new java.io.IOException("Illegal block with a negative match length found");
            }
            this.m -= i2;
            int i3 = (iX & 224) << 3;
            int iX3 = x();
            if (iX3 == -1) {
                throw new java.io.IOException("Premature end of stream reading back-reference length");
            }
            try {
                B(i3 | iX3, i2);
                this.n = N20.f.b.IN_BACK_REFERENCE;
                return;
            } catch (java.lang.IllegalArgumentException e) {
                throw new java.io.IOException("Illegal block with bad offset found", e);
            }
        }
        if (i == 2) {
            int i4 = (iX >> 2) + 1;
            if (i4 < 0) {
                throw new java.io.IOException("Illegal block with a negative match length found");
            }
            this.m -= i4;
            try {
                B((int) Y20.f.b(this.k, 2), i4);
                this.n = N20.f.b.IN_BACK_REFERENCE;
                return;
            } catch (java.lang.IllegalArgumentException e2) {
                throw new java.io.IOException("Illegal block with bad offset found", e2);
            }
        }
        if (i != 3) {
            return;
        }
        int i5 = (iX >> 2) + 1;
        if (i5 < 0) {
            throw new java.io.IOException("Illegal block with a negative match length found");
        }
        this.m -= i5;
        try {
            B(((int) Y20.f.b(this.k, 4)) & Integer.MAX_VALUE, i5);
            this.n = N20.f.b.IN_BACK_REFERENCE;
        } catch (java.lang.IllegalArgumentException e3) {
            throw new java.io.IOException("Illegal block with bad offset found", e3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int X(int i) throws java.io.IOException {
        long jB;
        int iX = i >> 2;
        switch (iX) {
            case 60:
                iX = x();
                if (iX == -1) {
                    throw new java.io.IOException("Premature end of stream reading literal length");
                }
                return iX + 1;
            case 61:
                jB = Y20.f.b(this.k, 2);
                break;
            case 62:
                jB = Y20.f.b(this.k, 3);
                break;
            case 63:
                jB = Y20.f.b(this.k, 4);
                break;
            default:
                return iX + 1;
        }
        iX = (int) jB;
        return iX + 1;
    }

    public final long a0() throws java.io.IOException {
        int i = 0;
        long j = 0;
        while (true) {
            int iX = x();
            if (iX == -1) {
                throw new java.io.IOException("Premature end of stream reading size");
            }
            int i2 = i + 1;
            j |= (iX & 127) << (i * 7);
            if ((iX & 128) == 0) {
                return j;
            }
            i = i2;
        }
    }

    @Override // J20.b
    public int g() {
        return this.l;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.o) {
            return -1;
        }
        int i3 = N20.f.a.a[this.n.ordinal()];
        if (i3 == 1) {
            V();
            return read(bArr, i, i2);
        }
        if (i3 == 2) {
            int iW = w(bArr, i, i2);
            if (!j()) {
                this.n = N20.f.b.NO_BLOCK;
            }
            return iW > 0 ? iW : read(bArr, i, i2);
        }
        if (i3 == 3) {
            int iR = r(bArr, i, i2);
            if (!j()) {
                this.n = N20.f.b.NO_BLOCK;
            }
            return iR > 0 ? iR : read(bArr, i, i2);
        }
        throw new java.io.IOException("Unknown stream state " + this.n);
    }

    public f(java.io.InputStream inputStream, int i) throws java.io.IOException {
        super(inputStream, i);
        this.n = N20.f.b.NO_BLOCK;
        int iA0 = (int) a0();
        this.l = iA0;
        this.m = iA0;
    }
}
