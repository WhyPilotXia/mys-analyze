package F30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class n extends F30.C0229a {
    public static final F30.n.a h;
    public static final F30.n.a i;
    public static final F30.n.a j;
    public static final F30.n.a k;
    public static final F30.n.a l;
    public static final F30.n.a[] m;

    public static final class a {
        public final byte[] a;
        public final java.lang.String b;

        public a(byte[] bArr, java.lang.String str) {
            this.a = bArr;
            this.b = str;
        }
    }

    static {
        F30.n.a aVar = new F30.n.a(new byte[]{65, A20.i.c1, 67, 73, 73, 0, 0, 0}, "US-ASCII");
        h = aVar;
        F30.n.a aVar2 = new F30.n.a(new byte[]{74, 73, A20.i.c1, 0, 0, 0, 0, 0}, "JIS");
        i = aVar2;
        F30.n.a aVar3 = new F30.n.a(new byte[]{85, 78, 73, 67, 79, 68, 69, 0}, "UTF-16LE");
        j = aVar3;
        F30.n.a aVar4 = new F30.n.a(new byte[]{85, 78, 73, 67, 79, 68, 69, 0}, "UTF-16BE");
        k = aVar4;
        F30.n.a aVar5 = new F30.n.a(new byte[]{0, 0, 0, 0, 0, 0, 0, 0}, "ISO-8859-1");
        l = aVar5;
        m = new F30.n.a[]{aVar, aVar2, aVar3, aVar4, aVar5};
    }

    public n(java.lang.String str, int i2, A30.s sVar) {
        super(str, i2, C30.a.j, -1, sVar);
    }

    @Override // F30.C0229a
    public byte[] a(C30.a aVar, java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        if (!(obj instanceof java.lang.String)) {
            throw new Z20.i("GPS text value not String", obj);
        }
        java.lang.String str = (java.lang.String) obj;
        try {
            F30.n.a aVar2 = h;
            byte[] bytes = str.getBytes(aVar2.b);
            if (new java.lang.String(bytes, aVar2.b).equals(str)) {
                int length = bytes.length;
                byte[] bArr = aVar2.a;
                byte[] bArr2 = new byte[length + bArr.length];
                java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                java.lang.System.arraycopy(bytes, 0, bArr2, aVar2.a.length, bytes.length);
                return bArr2;
            }
            F30.n.a aVar3 = byteOrder == java.nio.ByteOrder.BIG_ENDIAN ? k : j;
            byte[] bytes2 = str.getBytes(aVar3.b);
            int length2 = bytes2.length;
            byte[] bArr3 = aVar3.a;
            byte[] bArr4 = new byte[length2 + bArr3.length];
            java.lang.System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            java.lang.System.arraycopy(bytes2, 0, bArr4, aVar3.a.length, bytes2.length);
            return bArr4;
        } catch (java.io.UnsupportedEncodingException e) {
            throw new Z20.i(e.getMessage(), (java.lang.Throwable) e);
        }
    }

    @Override // F30.C0229a
    public boolean e() {
        return true;
    }

    @Override // F30.C0229a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public java.lang.String c(z30.f fVar) throws Z20.h, java.io.UnsupportedEncodingException {
        C30.a aVarL = fVar.l();
        C30.b bVar = C30.a.e;
        if (aVarL == bVar) {
            java.lang.Object objE = bVar.e(fVar);
            if (objE instanceof java.lang.String) {
                return (java.lang.String) objE;
            }
            if (objE instanceof java.lang.String[]) {
                return ((java.lang.String[]) objE)[0];
            }
            throw new Z20.h("Unexpected ASCII type decoded");
        }
        if (fVar.l() != C30.a.j && fVar.l() != C30.a.d) {
            L30.a.c("entry.type: " + fVar.l());
            L30.a.c("entry.directoryType: " + fVar.i());
            L30.a.c("entry.type: " + fVar.h());
            L30.a.c("entry.type: " + fVar.l());
            throw new Z20.h("GPS text field not encoded as bytes.");
        }
        byte[] bArrD = fVar.d();
        if (bArrD.length < 8) {
            return new java.lang.String(bArrD, java.nio.charset.StandardCharsets.US_ASCII);
        }
        for (F30.n.a aVar : m) {
            byte[] bArr = aVar.a;
            if (b30.C0522d.b(bArrD, 0, bArr, 0, bArr.length)) {
                try {
                    byte[] bArr2 = aVar.a;
                    java.lang.String str = new java.lang.String(bArrD, bArr2.length, bArrD.length - bArr2.length, aVar.b);
                    byte[] bytes = str.getBytes(aVar.b);
                    if (b30.C0522d.b(bArrD, aVar.a.length, bytes, 0, bytes.length)) {
                        return str;
                    }
                } catch (java.io.UnsupportedEncodingException e) {
                    throw new Z20.h(e.getMessage(), e);
                }
            }
        }
        return new java.lang.String(bArrD, java.nio.charset.StandardCharsets.US_ASCII);
    }
}
