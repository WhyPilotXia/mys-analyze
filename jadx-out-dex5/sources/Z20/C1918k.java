package z20;

/* renamed from: z20.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1918k extends z20.AbstractC1914g {
    public C1918k() {
        super(org.tukaani.xz.LZMA2Options.class, java.lang.Number.class);
    }

    @Override // z20.AbstractC1914g
    public java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException {
        try {
            int iH = h(c1913f);
            int memoryUsage = org.tukaani.xz.LZMA2InputStream.getMemoryUsage(iH);
            if (memoryUsage <= i) {
                return new org.tukaani.xz.LZMA2InputStream(inputStream, iH);
            }
            throw new s20.C1542a(memoryUsage, i);
        } catch (java.lang.IllegalArgumentException e) {
            throw new java.io.IOException(e.getMessage());
        }
    }

    @Override // z20.AbstractC1914g
    public java.io.OutputStream c(java.io.OutputStream outputStream, java.lang.Object obj) throws java.io.IOException {
        return i(obj).getOutputStream(new org.tukaani.xz.FinishableWrapperOutputStream(outputStream));
    }

    @Override // z20.AbstractC1914g
    public byte[] d(java.lang.Object obj) {
        return new byte[]{(byte) (((19 - java.lang.Integer.numberOfLeadingZeros(g(obj))) * 2) + ((r3 >>> (30 - r0)) - 2))};
    }

    @Override // z20.AbstractC1914g
    public java.lang.Object e(z20.C1913f c1913f, java.io.InputStream inputStream) throws java.io.IOException {
        return java.lang.Integer.valueOf(h(c1913f));
    }

    public final int g(java.lang.Object obj) {
        return obj instanceof org.tukaani.xz.LZMA2Options ? ((org.tukaani.xz.LZMA2Options) obj).getDictSize() : j(obj);
    }

    public final int h(z20.C1913f c1913f) throws java.io.IOException {
        byte[] bArr = c1913f.d;
        if (bArr == null) {
            throw new java.io.IOException("Missing LZMA2 properties");
        }
        if (bArr.length < 1) {
            throw new java.io.IOException("LZMA2 properties too short");
        }
        byte b = bArr[0];
        int i = b & v60.C1740a.b;
        if ((b & 192) != 0) {
            throw new java.io.IOException("Unsupported LZMA2 property bits");
        }
        if (i > 40) {
            throw new java.io.IOException("Dictionary larger than 4GiB maximum size");
        }
        if (i == 40) {
            return -1;
        }
        return ((b & 1) | 2) << ((i / 2) + 11);
    }

    public final org.tukaani.xz.LZMA2Options i(java.lang.Object obj) throws java.io.IOException {
        if (obj instanceof org.tukaani.xz.LZMA2Options) {
            return (org.tukaani.xz.LZMA2Options) obj;
        }
        org.tukaani.xz.LZMA2Options lZMA2Options = new org.tukaani.xz.LZMA2Options();
        lZMA2Options.setDictSize(j(obj));
        return lZMA2Options;
    }

    public final int j(java.lang.Object obj) {
        return z20.AbstractC1914g.f(obj, 8388608);
    }
}
