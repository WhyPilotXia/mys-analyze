package n30;

/* renamed from: n30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1177d extends b30.C0521c {
    public static final int g = 90;
    public static final java.util.logging.Logger c = java.util.logging.Logger.getLogger(n30.C1177d.class.getName());
    public static final java.nio.ByteOrder d = java.nio.ByteOrder.BIG_ENDIAN;
    public static final java.util.List<java.lang.Integer> e = java.util.Arrays.asList(1084, 1085, 1086, 1087);
    public static final java.nio.charset.Charset f = java.nio.charset.StandardCharsets.ISO_8859_1;
    public static final byte[] h = {27, r20.e.c, 71};

    public C1177d() {
        n(java.nio.ByteOrder.BIG_ENDIAN);
    }

    public static /* synthetic */ int r(n30.C1179f c1179f, n30.C1179f c1179f2) {
        return c1179f2.a.getType() - c1179f.a.getType();
    }

    public final java.nio.charset.Charset p(byte[] bArr) {
        java.lang.String str = new java.lang.String(bArr, java.nio.charset.StandardCharsets.ISO_8859_1);
        try {
            if (java.nio.charset.Charset.isSupported(str)) {
                return java.nio.charset.Charset.forName(str);
            }
        } catch (java.lang.IllegalArgumentException unused) {
        }
        byte[] bArr2 = new byte[bArr.length];
        int i = 0;
        for (byte b : bArr) {
            if (b != 32) {
                bArr2[i] = b;
                i++;
            }
        }
        return java.util.Objects.deepEquals(bArr2, h) ? java.nio.charset.StandardCharsets.UTF_8 : f;
    }

    public boolean q(byte[] bArr) {
        b30.C0520b c0520b = k30.C1073a.V;
        if (!b30.C0522d.A(bArr, c0520b)) {
            return false;
        }
        int iD = c0520b.d();
        return iD + 4 <= bArr.length && b30.g.C(bArr, iD, d) == k30.C1073a.W;
    }

    public java.util.List<n30.C1174a> s(byte[] bArr, boolean z) throws Z20.h, java.io.IOException {
        byte[] bArr2;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
        try {
            b30.C0520b c0520b = k30.C1073a.V;
            if (!c0520b.a(b30.C0522d.u("", byteArrayInputStream, c0520b.d(), "App13 Segment missing identification string"))) {
                throw new Z20.h("Not a Photoshop App13 Segment");
            }
            while (true) {
                try {
                    java.nio.ByteOrder byteOrder = d;
                    int iO = b30.C0522d.o("", byteArrayInputStream, "Image Resource Block missing identification string", byteOrder);
                    int i = k30.C1073a.W;
                    if (iO != i) {
                        throw new Z20.h("Invalid Image Resource Block Signature");
                    }
                    int iM = b30.C0522d.m("", byteArrayInputStream, "Image Resource Block missing type", byteOrder);
                    L30.a.c("blockType: " + iM + " (0x" + java.lang.Integer.toHexString(iM) + ")");
                    if (e.contains(java.lang.Integer.valueOf(iM))) {
                        L30.a.c("Skipping blockType: " + iM + " (0x" + java.lang.Integer.toHexString(iM) + ")");
                        b30.C0522d.w(i, byteArrayInputStream);
                    } else {
                        byte bR = b30.C0522d.r("Name length", byteArrayInputStream, "Image Resource Block missing name length");
                        if (bR > 0) {
                            L30.a.c("blockNameLength: " + ((int) bR) + " (0x" + java.lang.Integer.toHexString(bR) + ")");
                        }
                        if (bR == 0) {
                            b30.C0522d.r("Block name bytes", byteArrayInputStream, "Image Resource Block has invalid name");
                            bArr2 = Z20.m.a;
                        } else {
                            try {
                                byte[] bArrU = b30.C0522d.u("", byteArrayInputStream, bR, "Invalid Image Resource Block name");
                                if (bR % 2 == 0) {
                                    b30.C0522d.r("Padding byte", byteArrayInputStream, "Image Resource Block missing padding byte");
                                }
                                bArr2 = bArrU;
                            } catch (java.io.IOException e2) {
                                if (z) {
                                    throw e2;
                                }
                                byteArrayInputStream.close();
                                return arrayList;
                            }
                        }
                        int iO2 = b30.C0522d.o("", byteArrayInputStream, "Image Resource Block missing size", byteOrder);
                        L30.a.c("blockSize: " + iO2 + " (0x" + java.lang.Integer.toHexString(iO2) + ")");
                        if (iO2 > bArr.length) {
                            throw new Z20.h("Invalid Block Size : " + iO2 + " > " + bArr.length);
                        }
                        try {
                            arrayList.add(new n30.C1174a(iM, bArr2, b30.C0522d.u("", byteArrayInputStream, iO2, "Invalid Image Resource Block data")));
                            if (iO2 % 2 != 0) {
                                b30.C0522d.r("Padding byte", byteArrayInputStream, "Image Resource Block missing padding byte");
                            }
                        } catch (java.io.IOException e3) {
                            if (z) {
                                throw e3;
                            }
                            byteArrayInputStream.close();
                            return arrayList;
                        }
                    }
                } catch (java.io.IOException unused) {
                }
            }
        } catch (java.lang.Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public java.util.List<n30.C1179f> u(byte[] bArr) {
        java.nio.charset.Charset charsetP = f;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= bArr.length) {
                return arrayList;
            }
            int i3 = bArr[i] & v60.C1740a.b;
            L30.a.c("tagMarker: " + i3 + " (0x" + java.lang.Integer.toHexString(i3) + ")");
            if (i3 != 28) {
                java.util.logging.Logger logger = c;
                if (logger.isLoggable(java.util.logging.Level.FINE)) {
                    logger.fine("Unexpected record tag marker in IPTC data.");
                }
                return arrayList;
            }
            int i4 = bArr[i2] & v60.C1740a.b;
            L30.a.c("recordNumber: " + i4 + " (0x" + java.lang.Integer.toHexString(i4) + ")");
            int i5 = bArr[i + 2] & v60.C1740a.b;
            L30.a.c("recordType: " + i5 + " (0x" + java.lang.Integer.toHexString(i5) + ")");
            int iO = b30.g.O(bArr, i + 3, j());
            int i6 = i + 5;
            boolean z = iO > 32767;
            int i7 = iO & 32767;
            if (z) {
                L30.a.c("extendedDataset. dataFieldCountLength: " + i7);
            }
            if (z) {
                return arrayList;
            }
            byte[] bArrZ = b30.C0522d.z(bArr, i6, iO);
            i = i6 + iO;
            if (i4 == 1 && i5 == 90) {
                charsetP = p(bArrZ);
            } else if (i4 == 2) {
                if (i5 == 0) {
                    java.util.logging.Logger logger2 = c;
                    if (logger2.isLoggable(java.util.logging.Level.FINE)) {
                        logger2.fine("ignore record version record! " + arrayList.size());
                    }
                } else {
                    arrayList.add(new n30.C1179f(n30.C1181h.a(i5), new java.lang.String(bArrZ, charsetP)));
                }
            }
        }
    }

    public n30.k v(byte[] bArr, Z20.o oVar) throws Z20.h, java.io.IOException {
        return w(bArr, oVar != null && oVar.d());
    }

    public n30.k w(byte[] bArr, boolean z) throws Z20.h, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.List<n30.C1174a> listS = s(bArr, z);
        for (n30.C1174a c1174a : listS) {
            if (c1174a.d()) {
                arrayList.addAll(u(c1174a.a()));
            }
        }
        return new n30.k(arrayList, listS);
    }

    public byte[] x(java.util.List<n30.C1179f> list) throws Z20.i, java.io.IOException {
        java.nio.charset.Charset charset = f;
        java.util.Iterator<n30.C1179f> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            n30.C1179f next = it.next();
            if (!new java.lang.String(next.c().getBytes(charset), charset).equals(next.c())) {
                charset = java.nio.charset.StandardCharsets.UTF_8;
                break;
            }
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        b30.e eVar = new b30.e(byteArrayOutputStream, j());
        try {
            if (!charset.equals(f)) {
                eVar.write(28);
                eVar.write(1);
                eVar.write(90);
                byte[] bArr = h;
                eVar.d(bArr.length);
                eVar.write(bArr);
            }
            eVar.write(28);
            eVar.write(2);
            eVar.write(n30.EnumC1182i.RECORD_VERSION.type);
            eVar.d(2);
            eVar.d(2);
            java.util.ArrayList<n30.C1179f> arrayList = new java.util.ArrayList(list);
            arrayList.sort(new java.util.Comparator() { // from class: n30.c
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return n30.C1177d.r((n30.C1179f) obj, (n30.C1179f) obj2);
                }
            });
            for (n30.C1179f c1179f : arrayList) {
                if (c1179f.a != n30.EnumC1182i.RECORD_VERSION) {
                    eVar.write(28);
                    eVar.write(2);
                    if (c1179f.a.getType() < 0 || c1179f.a.getType() > 255) {
                        throw new Z20.i("Invalid record type: " + c1179f.a.getType());
                    }
                    eVar.write(c1179f.a.getType());
                    byte[] bytes = c1179f.c().getBytes(charset);
                    eVar.d(bytes.length);
                    eVar.write(bytes);
                }
            }
            eVar.close();
            return byteArrayOutputStream.toByteArray();
        } catch (java.lang.Throwable th) {
            try {
                eVar.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public byte[] y(n30.k kVar) throws Z20.i, java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        b30.e eVar = new b30.e(byteArrayOutputStream);
        k30.C1073a.V.f(eVar);
        for (n30.C1174a c1174a : kVar.b()) {
            eVar.f(k30.C1073a.W);
            if (c1174a.c() < 0 || c1174a.c() > 65535) {
                throw new Z20.i("Invalid IPTC block type.");
            }
            eVar.d(c1174a.c());
            byte[] bArrB = c1174a.b();
            if (bArrB.length > 255) {
                throw new Z20.i("IPTC block name is too long: " + bArrB.length);
            }
            eVar.write(bArrB.length);
            eVar.write(bArrB);
            if (bArrB.length % 2 == 0) {
                eVar.write(0);
            }
            byte[] bArrA = c1174a.a();
            if (bArrA.length > 32767) {
                throw new Z20.i("IPTC block data is too long: " + bArrA.length);
            }
            eVar.f(bArrA.length);
            eVar.write(bArrA);
            if (bArrA.length % 2 == 1) {
                eVar.write(0);
            }
        }
        eVar.flush();
        return byteArrayOutputStream.toByteArray();
    }
}
