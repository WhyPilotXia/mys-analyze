package Z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public static final java.util.logging.Logger d = java.util.logging.Logger.getLogger(Z20.b.class.getName());
    public final boolean a;
    public final java.lang.String b;
    public final java.util.List<java.lang.String> c;

    public b(java.lang.String str) {
        this.c = new java.util.ArrayList();
        this.b = str;
        this.a = false;
    }

    public static Z20.b i() {
        return new Z20.b(e60.C0802s.p0, false);
    }

    public void a(java.lang.String str) throws Z20.h {
        this.c.add(str);
        if (this.a) {
            throw new Z20.h(str);
        }
    }

    public void b(java.lang.String str, int i) throws Z20.h {
        a(str + ": " + j(i));
    }

    public boolean c(java.lang.String str, int i, int i2, int i3) throws Z20.h {
        if (i3 >= i && i3 <= i2) {
            return true;
        }
        a(str + ": bounds check: " + i + " <= " + i3 + " <= " + i2 + ": false");
        return false;
    }

    public boolean d(java.lang.String str, int i, int i2) throws Z20.h {
        return e(str, new int[]{i}, i2);
    }

    public boolean e(java.lang.String str, int[] iArr, int i) throws Z20.h {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(43);
        sb.append(str);
        sb.append(": Unexpected value: (valid: ");
        if (iArr.length > 1) {
            sb.append(org.slf4j.helpers.i.a);
        }
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i3 > 0) {
                sb.append(org.slf4j.helpers.c.f);
            }
            sb.append(j(iArr[i3]));
        }
        if (iArr.length > 1) {
            sb.append(org.slf4j.helpers.i.b);
        }
        sb.append(", actual: ");
        sb.append(j(i));
        sb.append(")");
        a(sb.toString());
        return false;
    }

    public boolean f(java.lang.String str, byte[] bArr, byte[] bArr2) throws Z20.h {
        if (bArr.length != bArr2.length) {
            a(str + ": Unexpected length: (expected: " + bArr.length + ", actual: " + bArr2.length + ")");
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                a(str + ": Unexpected value: (expected: " + j(bArr[i]) + ", actual: " + j(bArr2[i]) + ")");
                return false;
            }
        }
        return true;
    }

    public void g() throws java.io.IOException {
        try {
            java.io.StringWriter stringWriter = new java.io.StringWriter();
            try {
                java.io.PrintWriter printWriter = new java.io.PrintWriter(stringWriter);
                try {
                    h(printWriter);
                    printWriter.flush();
                    stringWriter.flush();
                    d.fine(stringWriter.toString());
                    printWriter.close();
                    stringWriter.close();
                } finally {
                }
            } finally {
            }
        } catch (java.io.IOException e) {
            d.log(java.util.logging.Level.SEVERE, e.getMessage(), (java.lang.Throwable) e);
        }
    }

    public void h(java.io.PrintWriter printWriter) {
        printWriter.println("Format Compliance: " + this.b);
        if (this.c.isEmpty()) {
            printWriter.println("\tNo comments.");
        } else {
            int i = 0;
            while (i < this.c.size()) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append(b60.C0535b.g);
                int i2 = i + 1;
                sb.append(i2);
                sb.append(": ");
                sb.append(this.c.get(i));
                printWriter.println(sb.toString());
                i = i2;
            }
        }
        printWriter.println("");
        printWriter.flush();
    }

    public final java.lang.String j(int i) {
        return i + " (" + java.lang.Integer.toHexString(i) + ")";
    }

    public java.lang.String toString() {
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        h(new java.io.PrintWriter(stringWriter));
        return stringWriter.getBuffer().toString();
    }

    public b(java.lang.String str, boolean z) {
        this.c = new java.util.ArrayList();
        this.b = str;
        this.a = z;
    }
}
