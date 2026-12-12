package z20;

/* renamed from: z20.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1919l extends z20.AbstractC1914g {
    public C1919l() {
        super(org.tukaani.xz.LZMA2Options.class, java.lang.Number.class);
    }

    private int g(z20.C1913f c1913f) throws java.lang.IllegalArgumentException {
        return (int) Y20.f.f(c1913f.d, 1, 4);
    }

    private org.tukaani.xz.LZMA2Options h(java.lang.Object obj) throws java.io.IOException {
        if (obj instanceof org.tukaani.xz.LZMA2Options) {
            return (org.tukaani.xz.LZMA2Options) obj;
        }
        org.tukaani.xz.LZMA2Options lZMA2Options = new org.tukaani.xz.LZMA2Options();
        lZMA2Options.setDictSize(i(obj));
        return lZMA2Options;
    }

    private int i(java.lang.Object obj) {
        return z20.AbstractC1914g.f(obj, 8388608);
    }

    @Override // z20.AbstractC1914g
    public java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException, java.lang.IllegalArgumentException {
        byte[] bArr2 = c1913f.d;
        if (bArr2 == null) {
            throw new java.io.IOException("Missing LZMA properties");
        }
        if (bArr2.length < 1) {
            throw new java.io.IOException("LZMA properties too short");
        }
        byte b = bArr2[0];
        int iG = g(c1913f);
        if (iG <= 2147483632) {
            int memoryUsage = org.tukaani.xz.LZMAInputStream.getMemoryUsage(iG, b);
            if (memoryUsage <= i) {
                return new org.tukaani.xz.LZMAInputStream(inputStream, j, b, iG);
            }
            throw new s20.C1542a(memoryUsage, i);
        }
        throw new java.io.IOException("Dictionary larger than 4GiB maximum size used in " + str);
    }

    @Override // z20.AbstractC1914g
    public java.io.OutputStream c(java.io.OutputStream outputStream, java.lang.Object obj) throws java.io.IOException {
        return new Y20.q(new org.tukaani.xz.LZMAOutputStream(outputStream, h(obj), false));
    }

    @Override // z20.AbstractC1914g
    public byte[] d(java.lang.Object obj) throws java.io.IOException {
        org.tukaani.xz.LZMA2Options lZMA2OptionsH = h(obj);
        byte pb = (byte) ((((lZMA2OptionsH.getPb() * 5) + lZMA2OptionsH.getLp()) * 9) + lZMA2OptionsH.getLc());
        int dictSize = lZMA2OptionsH.getDictSize();
        byte[] bArr = new byte[5];
        bArr[0] = pb;
        Y20.f.j(bArr, dictSize, 1, 4);
        return bArr;
    }

    @Override // z20.AbstractC1914g
    public java.lang.Object e(z20.C1913f c1913f, java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArr = c1913f.d;
        if (bArr == null) {
            throw new java.io.IOException("Missing LZMA properties");
        }
        if (bArr.length < 1) {
            throw new java.io.IOException("LZMA properties too short");
        }
        int i = bArr[0] & v60.C1740a.b;
        int i2 = i / 45;
        int i3 = i - (i2 * 45);
        int i4 = i3 / 9;
        org.tukaani.xz.LZMA2Options lZMA2Options = new org.tukaani.xz.LZMA2Options();
        lZMA2Options.setPb(i2);
        lZMA2Options.setLcLp(i3 - (i4 * 9), i4);
        lZMA2Options.setDictSize(g(c1913f));
        return lZMA2Options;
    }
}
