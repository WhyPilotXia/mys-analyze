package K30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends b30.C0521c {
    public static final java.util.logging.Logger c = java.util.logging.Logger.getLogger(K30.d.class.getName());

    public d() {
        n(java.nio.ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public K30.c o(c30.AbstractC0542a abstractC0542a) throws java.lang.Throwable {
        java.io.InputStream inputStreamF;
        java.io.InputStream inputStream = null;
        try {
            inputStreamF = abstractC0542a.f();
            try {
                try {
                    K30.c cVarY = y(inputStreamF);
                    if (cVarY == null) {
                        if (inputStreamF != null) {
                            try {
                                inputStreamF.close();
                            } catch (java.lang.Exception e) {
                                c.log(java.util.logging.Level.SEVERE, e.getMessage(), (java.lang.Throwable) e);
                            }
                        }
                        return null;
                    }
                    inputStreamF.close();
                    for (K30.e eVar : cVarY.d()) {
                        eVar.d(abstractC0542a.b(eVar.b, eVar.c));
                    }
                    return cVarY;
                } catch (java.lang.Exception e2) {
                    e = e2;
                    c.log(java.util.logging.Level.SEVERE, e.getMessage(), (java.lang.Throwable) e);
                    if (inputStreamF != null) {
                        try {
                            inputStreamF.close();
                        } catch (java.lang.Exception e3) {
                            c.log(java.util.logging.Level.SEVERE, e3.getMessage(), (java.lang.Throwable) e3);
                        }
                    }
                    return null;
                }
            } catch (java.lang.Throwable th) {
                th = th;
                inputStream = inputStreamF;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (java.lang.Exception e4) {
                        c.log(java.util.logging.Level.SEVERE, e4.getMessage(), (java.lang.Throwable) e4);
                    }
                }
                throw th;
            }
        } catch (java.lang.Exception e5) {
            e = e5;
            inputStreamF = null;
        } catch (java.lang.Throwable th2) {
            th = th2;
            if (inputStream != null) {
            }
            throw th;
        }
    }

    public K30.c p(java.awt.color.ICC_Profile iCC_Profile) {
        if (iCC_Profile == null) {
            return null;
        }
        return o(new c30.C0543b(iCC_Profile.getData()));
    }

    public K30.c q(java.io.File file) {
        if (file == null) {
            return null;
        }
        return o(new c30.C0544c(file));
    }

    public K30.c r(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return o(new c30.C0543b(bArr));
    }

    public final K30.h s(int i) {
        for (K30.i iVar : K30.i.values()) {
            if (iVar.getSignature() == i) {
                return iVar;
            }
        }
        return null;
    }

    public boolean u(c30.AbstractC0542a abstractC0542a) throws java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            b30.C0522d.o("ProfileSize", inputStreamF, "Not a Valid ICC Profile", j());
            b30.C0522d.x(inputStreamF, 20L);
            b30.C0522d.y(inputStreamF, 12L, "Not a Valid ICC Profile");
            b30.C0522d.x(inputStreamF, 12L);
            int iO = b30.C0522d.o("ProfileFileSignature", inputStreamF, "Not a Valid ICC Profile", j());
            java.util.logging.Logger logger = c;
            java.util.logging.Level level = java.util.logging.Level.FINEST;
            if (logger.isLoggable(level)) {
                b30.C0522d.k("DeviceManufacturer", iO);
            }
            int iO2 = b30.C0522d.o("DeviceModel", inputStreamF, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("DeviceModel", iO2);
            }
            boolean z = iO == 1229275936 && iO2 == 1934772034;
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return z;
        } catch (java.lang.Throwable th) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public boolean v(java.awt.color.ICC_Profile iCC_Profile) throws java.io.IOException {
        return u(new c30.C0543b(iCC_Profile.getData()));
    }

    public boolean w(java.io.File file) throws java.io.IOException {
        return u(new c30.C0544c(file));
    }

    public boolean x(byte[] bArr) throws java.io.IOException {
        return u(new c30.C0543b(bArr));
    }

    public final K30.c y(java.io.InputStream inputStream) throws java.io.IOException {
        java.lang.String str;
        java.lang.String str2 = "Not a Valid ICC Profile";
        K30.a aVar = new K30.a(inputStream);
        try {
            int iO = b30.C0522d.o("ProfileSize", aVar, "Not a Valid ICC Profile", j());
            int iO2 = b30.C0522d.o(T20.c.L, aVar, "Not a Valid ICC Profile", j());
            java.util.logging.Logger logger = c;
            java.util.logging.Level level = java.util.logging.Level.FINEST;
            if (logger.isLoggable(level)) {
                str = "]";
                b30.C0522d.k("CMMTypeSignature", iO2);
            } else {
                str = "]";
            }
            int iO3 = b30.C0522d.o("ProfileVersion", aVar, "Not a Valid ICC Profile", j());
            int iO4 = b30.C0522d.o("ProfileDeviceClassSignature", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("ProfileDeviceClassSignature", iO4);
            }
            int iO5 = b30.C0522d.o("ColorSpace", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("ColorSpace", iO5);
            }
            int iO6 = b30.C0522d.o("ProfileConnectionSpace", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("ProfileConnectionSpace", iO6);
            }
            b30.C0522d.y(aVar, 12L, "Not a Valid ICC Profile");
            int iO7 = b30.C0522d.o("ProfileFileSignature", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("ProfileFileSignature", iO7);
            }
            int iO8 = b30.C0522d.o("PrimaryPlatformSignature", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("PrimaryPlatformSignature", iO8);
            }
            int iO9 = b30.C0522d.o("VariousFlags", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("VariousFlags", iO7);
            }
            int iO10 = b30.C0522d.o("DeviceManufacturer", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("DeviceManufacturer", iO10);
            }
            int iO11 = b30.C0522d.o("DeviceModel", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("DeviceModel", iO11);
            }
            b30.C0522d.y(aVar, 8L, "Not a Valid ICC Profile");
            int iO12 = b30.C0522d.o("RenderingIntent", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("RenderingIntent", iO12);
            }
            int i = iO12;
            b30.C0522d.y(aVar, 12L, "Not a Valid ICC Profile");
            int iO13 = b30.C0522d.o("ProfileCreatorSignature", aVar, "Not a Valid ICC Profile", j());
            if (logger.isLoggable(level)) {
                b30.C0522d.k("ProfileCreatorSignature", iO13);
            }
            int i2 = iO13;
            b30.C0522d.y(aVar, 16L, "Not a Valid ICC Profile");
            b30.C0522d.y(aVar, 28L, "Not a Valid ICC Profile");
            int iO14 = b30.C0522d.o("TagCount", aVar, "Not a Valid ICC Profile", j());
            K30.e[] eVarArr = new K30.e[iO14];
            int i3 = 0;
            while (i3 < iO14) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append("TagSignature[");
                sb.append(i3);
                java.lang.String str3 = str;
                sb.append(str3);
                int i4 = iO14;
                int iO15 = b30.C0522d.o(sb.toString(), aVar, str2, j());
                java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                int i5 = i2;
                sb2.append("OffsetToData[");
                sb2.append(i3);
                sb2.append(str3);
                eVarArr[i3] = new K30.e(iO15, b30.C0522d.o(sb2.toString(), aVar, str2, j()), b30.C0522d.o("ElementSize[" + i3 + str3, aVar, str2, j()), s(iO15));
                i3++;
                iO14 = i4;
                str2 = str2;
                i = i;
                i2 = i5;
                str = str3;
            }
            int i6 = i2;
            int i7 = i;
            while (aVar.read() >= 0) {
            }
            byte[] bArrA = aVar.a();
            if (bArrA.length < iO) {
                throw new java.io.IOException("Couldn't read ICC Profile.");
            }
            K30.c cVar = new K30.c(bArrA, iO, iO2, iO3, iO4, iO5, iO6, iO7, iO8, iO9, iO10, iO11, i7, i6, null, eVarArr);
            java.util.logging.Logger logger2 = c;
            if (logger2.isLoggable(java.util.logging.Level.FINEST)) {
                logger2.finest("issRGB: " + cVar.e());
            }
            return cVar;
        } catch (java.lang.Exception e) {
            c.log(java.util.logging.Level.SEVERE, e.getMessage(), (java.lang.Throwable) e);
            return null;
        }
    }
}
