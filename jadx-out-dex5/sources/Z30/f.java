package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static final java.util.logging.Logger j = java.util.logging.Logger.getLogger(z30.f.class.getName());
    public final F30.C0229a a;
    public final int b;
    public final int c;
    public final C30.a d;
    public final long e;
    public final long f;
    public final byte[] g;
    public final java.nio.ByteOrder h;
    public final int i;

    public final class a extends z30.e {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // z30.e
        public java.lang.String b() {
            return "OversizeValueElement, tag: " + z30.f.this.v().a + ", fieldType: " + z30.f.this.l().b();
        }
    }

    public f(int i, int i2, C30.a aVar, long j2, long j3, byte[] bArr, java.nio.ByteOrder byteOrder, int i3) {
        this.b = i;
        this.c = i2;
        this.d = aVar;
        this.e = j2;
        this.f = j3;
        this.g = bArr;
        this.h = byteOrder;
        this.i = i3;
        this.a = z30.u.c(i2, i);
    }

    public boolean A() {
        return this.e * ((long) this.d.c()) <= 4;
    }

    public void a() throws java.io.IOException {
        try {
            java.io.StringWriter stringWriter = new java.io.StringWriter();
            try {
                java.io.PrintWriter printWriter = new java.io.PrintWriter(stringWriter);
                try {
                    b(printWriter);
                    printWriter.flush();
                    stringWriter.flush();
                    j.fine(stringWriter.toString());
                    printWriter.close();
                    stringWriter.close();
                } finally {
                }
            } finally {
            }
        } catch (java.io.IOException e) {
            j.log(java.util.logging.Level.SEVERE, e.getMessage(), (java.lang.Throwable) e);
        }
    }

    public void b(java.io.PrintWriter printWriter) {
        c(printWriter, null);
    }

    public void c(java.io.PrintWriter printWriter, java.lang.String str) {
        if (str != null) {
            printWriter.print(str + ": ");
        }
        printWriter.println(toString());
        printWriter.flush();
    }

    public byte[] d() {
        return b30.C0522d.h(this.g, f());
    }

    public java.nio.ByteOrder e() {
        return this.h;
    }

    public int f() {
        return ((int) this.e) * this.d.c();
    }

    public long g() {
        return this.e;
    }

    public java.lang.String h() {
        return u() + " (0x" + java.lang.Integer.toHexString(u()) + ": " + v().a + "): ";
    }

    public int i() {
        return this.c;
    }

    public double[] j() throws Z20.h {
        int i = 0;
        java.lang.Object objX = x();
        if (objX instanceof java.lang.Number) {
            return new double[]{((java.lang.Number) objX).doubleValue()};
        }
        if (objX instanceof java.lang.Number[]) {
            java.lang.Number[] numberArr = (java.lang.Number[]) objX;
            double[] dArr = new double[numberArr.length];
            while (i < numberArr.length) {
                dArr[i] = numberArr[i].doubleValue();
                i++;
            }
            return dArr;
        }
        if (objX instanceof short[]) {
            short[] sArr = (short[]) objX;
            double[] dArr2 = new double[sArr.length];
            while (i < sArr.length) {
                dArr2[i] = sArr[i];
                i++;
            }
            return dArr2;
        }
        if (objX instanceof int[]) {
            int[] iArr = (int[]) objX;
            double[] dArr3 = new double[iArr.length];
            while (i < iArr.length) {
                dArr3[i] = iArr[i];
                i++;
            }
            return dArr3;
        }
        if (objX instanceof float[]) {
            float[] fArr = (float[]) objX;
            double[] dArr4 = new double[fArr.length];
            while (i < fArr.length) {
                dArr4[i] = fArr[i];
                i++;
            }
            return dArr4;
        }
        if (objX instanceof double[]) {
            double[] dArr5 = (double[]) objX;
            double[] dArr6 = new double[dArr5.length];
            java.lang.System.arraycopy(dArr5, 0, dArr6, 0, dArr5.length);
            return dArr6;
        }
        throw new Z20.h("Unknown value: " + objX + " for: " + v().b());
    }

    public double k() throws Z20.h {
        java.lang.Object objX = x();
        if (objX != null) {
            return ((java.lang.Number) objX).doubleValue();
        }
        throw new Z20.h("Missing value: " + v().b());
    }

    public C30.a l() {
        return this.d;
    }

    public java.lang.String m() {
        return l().b();
    }

    public int[] n() throws Z20.h {
        java.lang.Object objX = x();
        if (objX instanceof java.lang.Number) {
            return new int[]{((java.lang.Number) objX).intValue()};
        }
        int i = 0;
        if (objX instanceof java.lang.Number[]) {
            java.lang.Number[] numberArr = (java.lang.Number[]) objX;
            int[] iArr = new int[numberArr.length];
            while (i < numberArr.length) {
                iArr[i] = numberArr[i].intValue();
                i++;
            }
            return iArr;
        }
        if (objX instanceof short[]) {
            short[] sArr = (short[]) objX;
            int[] iArr2 = new int[sArr.length];
            while (i < sArr.length) {
                iArr2[i] = 65535 & sArr[i];
                i++;
            }
            return iArr2;
        }
        if (objX instanceof int[]) {
            int[] iArr3 = (int[]) objX;
            int[] iArr4 = new int[iArr3.length];
            java.lang.System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            return iArr4;
        }
        throw new Z20.h("Unknown value: " + objX + " for: " + v().b());
    }

    public int o() throws Z20.h {
        java.lang.Object objX = x();
        if (objX != null) {
            return ((java.lang.Number) objX).intValue();
        }
        throw new Z20.h("Missing value: " + v().b());
    }

    public int p() throws Z20.h {
        java.lang.Object objX = x();
        if (objX instanceof java.lang.Number) {
            return ((java.lang.Number) objX).intValue();
        }
        int i = 0;
        if (objX instanceof java.lang.Number[]) {
            java.lang.Number[] numberArr = (java.lang.Number[]) objX;
            int length = numberArr.length;
            int iIntValue = 0;
            while (i < length) {
                iIntValue += numberArr[i].intValue();
                i++;
            }
            return iIntValue;
        }
        if (objX instanceof short[]) {
            short[] sArr = (short[]) objX;
            int length2 = sArr.length;
            int i2 = 0;
            while (i < length2) {
                i2 += sArr[i];
                i++;
            }
            return i2;
        }
        if (!(objX instanceof int[])) {
            throw new Z20.h("Unknown value: " + objX + " for: " + v().b());
        }
        int[] iArr = (int[]) objX;
        int length3 = iArr.length;
        int i3 = 0;
        while (i < length3) {
            i3 += iArr[i];
            i++;
        }
        return i3;
    }

    public int q() {
        return (int) this.f;
    }

    public z30.e r() {
        if (A()) {
            return null;
        }
        return new z30.f.a(q(), this.g.length);
    }

    public int s() {
        return this.i;
    }

    public java.lang.String t() throws Z20.h {
        java.lang.Object objX = x();
        if (objX == null) {
            return null;
        }
        if (objX instanceof java.lang.String) {
            return (java.lang.String) objX;
        }
        throw new Z20.h("Expected String value(" + v().b() + "): " + objX);
    }

    public java.lang.String toString() {
        return u() + " (0x" + java.lang.Integer.toHexString(u()) + ": " + v().a + "): " + y() + " (" + g() + org.eclipse.jgit.transport.M.c + l().b() + ")";
    }

    public int u() {
        return this.b;
    }

    public F30.C0229a v() {
        return this.a;
    }

    public java.lang.String w() {
        if (v() != A30.v.o2) {
            return v().a;
        }
        return v().a + " (0x" + java.lang.Integer.toHexString(u()) + ")";
    }

    public java.lang.Object x() throws Z20.h {
        return v().c(this);
    }

    public java.lang.String y() {
        try {
            return z(x());
        } catch (Z20.h e) {
            return "Invalid value: " + e.getMessage();
        }
    }

    public final java.lang.String z(java.lang.Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.lang.Number) {
            return obj.toString();
        }
        if (obj instanceof java.lang.String) {
            return "'" + obj.toString().trim() + "'";
        }
        if (obj instanceof java.util.Date) {
            return new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", java.util.Locale.ENGLISH).format((java.util.Date) obj);
        }
        int i = 0;
        if (obj instanceof java.lang.Object[]) {
            java.lang.Object[] objArr = (java.lang.Object[]) obj;
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            while (true) {
                if (i >= objArr.length) {
                    break;
                }
                java.lang.Object obj2 = objArr[i];
                if (i > 50) {
                    sb.append("... (");
                    sb.append(objArr.length);
                    sb.append(")");
                    break;
                }
                if (i > 0) {
                    sb.append(org.slf4j.helpers.c.f);
                }
                sb.append(obj2.toString());
                i++;
            }
            return sb.toString();
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
            while (true) {
                if (i >= sArr.length) {
                    break;
                }
                short s = sArr[i];
                if (i > 50) {
                    sb2.append("... (");
                    sb2.append(sArr.length);
                    sb2.append(")");
                    break;
                }
                if (i > 0) {
                    sb2.append(org.slf4j.helpers.c.f);
                }
                sb2.append((int) s);
                i++;
            }
            return sb2.toString();
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
            while (true) {
                if (i >= iArr.length) {
                    break;
                }
                int i2 = iArr[i];
                if (i > 50) {
                    sb3.append("... (");
                    sb3.append(iArr.length);
                    sb3.append(")");
                    break;
                }
                if (i > 0) {
                    sb3.append(org.slf4j.helpers.c.f);
                }
                sb3.append(i2);
                i++;
            }
            return sb3.toString();
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            java.lang.StringBuilder sb4 = new java.lang.StringBuilder();
            while (true) {
                if (i >= jArr.length) {
                    break;
                }
                long j2 = jArr[i];
                if (i > 50) {
                    sb4.append("... (");
                    sb4.append(jArr.length);
                    sb4.append(")");
                    break;
                }
                if (i > 0) {
                    sb4.append(org.slf4j.helpers.c.f);
                }
                sb4.append(j2);
                i++;
            }
            return sb4.toString();
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            java.lang.StringBuilder sb5 = new java.lang.StringBuilder();
            while (true) {
                if (i >= dArr.length) {
                    break;
                }
                double d = dArr[i];
                if (i > 50) {
                    sb5.append("... (");
                    sb5.append(dArr.length);
                    sb5.append(")");
                    break;
                }
                if (i > 0) {
                    sb5.append(org.slf4j.helpers.c.f);
                }
                sb5.append(d);
                i++;
            }
            return sb5.toString();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            java.lang.StringBuilder sb6 = new java.lang.StringBuilder();
            while (true) {
                if (i >= bArr.length) {
                    break;
                }
                byte b = bArr[i];
                if (i > 50) {
                    sb6.append("... (");
                    sb6.append(bArr.length);
                    sb6.append(")");
                    break;
                }
                if (i > 0) {
                    sb6.append(org.slf4j.helpers.c.f);
                }
                sb6.append((int) b);
                i++;
            }
            return sb6.toString();
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            java.lang.StringBuilder sb7 = new java.lang.StringBuilder();
            while (true) {
                if (i >= cArr.length) {
                    break;
                }
                char c = cArr[i];
                if (i > 50) {
                    sb7.append("... (");
                    sb7.append(cArr.length);
                    sb7.append(")");
                    break;
                }
                if (i > 0) {
                    sb7.append(org.slf4j.helpers.c.f);
                }
                sb7.append(c);
                i++;
            }
            return sb7.toString();
        }
        if (!(obj instanceof float[])) {
            return "Unknown: " + obj.getClass().getName();
        }
        float[] fArr = (float[]) obj;
        java.lang.StringBuilder sb8 = new java.lang.StringBuilder();
        while (true) {
            if (i >= fArr.length) {
                break;
            }
            float f = fArr[i];
            if (i > 50) {
                sb8.append("... (");
                sb8.append(fArr.length);
                sb8.append(")");
                break;
            }
            if (i > 0) {
                sb8.append(org.slf4j.helpers.c.f);
            }
            sb8.append(f);
            i++;
        }
        return sb8.toString();
    }
}
