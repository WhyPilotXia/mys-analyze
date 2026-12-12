package u30;

/* renamed from: u30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1613b extends u30.AbstractC1612a {
    public final int d;
    public final int e;
    public final float f;
    public final int g;
    public final boolean h;
    public final u30.C1613b.d i;

    /* renamed from: u30.b$b, reason: collision with other inner class name */
    public class C0173b extends u30.C1613b.d {
        public C0173b() {
            super();
        }

        @Override // u30.C1613b.d
        public Z20.f.a a() {
            return Z20.f.a.RGB;
        }

        @Override // u30.C1613b.d
        public int b(java.io.InputStream inputStream) throws java.io.IOException {
            int iL = u30.AbstractC1612a.l(inputStream, u30.C1613b.this.g);
            int iL2 = u30.AbstractC1612a.l(inputStream, u30.C1613b.this.g);
            int iL3 = u30.AbstractC1612a.l(inputStream, u30.C1613b.this.g);
            return (((u30.C1613b.this.h ? u30.AbstractC1612a.m(u30.AbstractC1612a.l(inputStream, u30.C1613b.this.g), u30.C1613b.this.f, u30.C1613b.this.e) : 255) & 255) << 24) | ((u30.AbstractC1612a.m(iL, u30.C1613b.this.f, u30.C1613b.this.e) & 255) << 16) | ((u30.AbstractC1612a.m(iL2, u30.C1613b.this.f, u30.C1613b.this.e) & 255) << 8) | (u30.AbstractC1612a.m(iL3, u30.C1613b.this.f, u30.C1613b.this.e) & 255);
        }
    }

    /* renamed from: u30.b$c */
    public class c extends u30.C1613b.d {
        public final Z20.f.a b;

        public c(Z20.f.a aVar) {
            super();
            this.b = aVar;
        }

        @Override // u30.C1613b.d
        public Z20.f.a a() {
            return this.b;
        }

        @Override // u30.C1613b.d
        public int b(java.io.InputStream inputStream) throws java.io.IOException {
            int iM = u30.AbstractC1612a.m(u30.AbstractC1612a.l(inputStream, u30.C1613b.this.g), u30.C1613b.this.f, u30.C1613b.this.e) & 255;
            return (((u30.C1613b.this.h ? u30.AbstractC1612a.m(u30.AbstractC1612a.l(inputStream, u30.C1613b.this.g), u30.C1613b.this.f, u30.C1613b.this.e) : 255) & 255) << 24) | (iM << 16) | (iM << 8) | iM;
        }
    }

    /* renamed from: u30.b$d */
    public abstract class d {
        public d() {
        }

        public abstract Z20.f.a a();

        public abstract int b(java.io.InputStream inputStream) throws java.io.IOException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1613b(int i, int i2, int i3, int i4, java.lang.String str) throws Z20.h {
        super(i, i2, true);
        char c2 = 2;
        this.d = i3;
        this.e = i4;
        if (i4 <= 0) {
            throw new Z20.h("PAM maxVal " + i4 + " is out of range [1;65535]");
        }
        if (i4 <= 255) {
            this.f = 255.0f;
            this.g = 1;
        } else {
            if (i4 > 65535) {
                throw new Z20.h("PAM maxVal " + i4 + " is out of range [1;65535]");
            }
            this.f = 65535.0f;
            this.g = 2;
        }
        this.h = str.endsWith("_ALPHA");
        switch (str.hashCode()) {
            case -1769053396:
                if (!str.equals("RGB_ALPHA")) {
                    c2 = 65535;
                    break;
                } else {
                    c2 = 0;
                    break;
                }
            case -588774128:
                if (str.equals("BLACKANDWHITE_ALPHA")) {
                    c2 = 1;
                    break;
                }
                break;
            case -350021231:
                if (!str.equals("BLACKANDWHITE")) {
                }
                break;
            case 81069:
                if (str.equals("RGB")) {
                    c2 = 3;
                    break;
                }
                break;
            case 442914726:
                if (str.equals("GRAYSCALE_ALPHA")) {
                    c2 = 4;
                    break;
                }
                break;
            case 1881183399:
                if (str.equals("GRAYSCALE")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 3:
                this.i = new u30.C1613b.C0173b();
                return;
            case 1:
            case 2:
                this.i = new u30.C1613b.c(Z20.f.a.BW);
                return;
            case 4:
            case 5:
                this.i = new u30.C1613b.c(Z20.f.a.GRAYSCALE);
                return;
            default:
                throw new Z20.h("Unknown PAM tupletype '" + str + "'");
        }
    }

    @Override // u30.AbstractC1612a
    public int a() {
        return this.e;
    }

    @Override // u30.AbstractC1612a
    public Z20.f.a b() {
        return this.i.a();
    }

    @Override // u30.AbstractC1612a
    public Z20.d c() {
        return Z20.e.PAM;
    }

    @Override // u30.AbstractC1612a
    public java.lang.String d() {
        return "PAM: portable arbitrary map file format";
    }

    @Override // u30.AbstractC1612a
    public java.lang.String e() {
        return "image/x-portable-arbitrary-map";
    }

    @Override // u30.AbstractC1612a
    public int f() {
        return this.d;
    }

    @Override // u30.AbstractC1612a
    public int g(java.io.InputStream inputStream) throws java.io.IOException {
        return this.i.b(inputStream);
    }

    @Override // u30.AbstractC1612a
    public int h(u30.n nVar) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException("PAM files are only ever binary");
    }

    @Override // u30.AbstractC1612a
    public boolean i() {
        return this.h;
    }
}
