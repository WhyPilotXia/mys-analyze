package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1262i {
    public static final int a = 4;
    public static final java.util.Map<org.apache.commons.compress.archivers.zip.h0, java.lang.Class<?>> b = new java.util.concurrent.ConcurrentHashMap();
    public static final org.apache.commons.compress.archivers.zip.a0[] c;

    /* renamed from: org.apache.commons.compress.archivers.zip.i$a */
    public static class a implements org.apache.commons.compress.archivers.zip.InterfaceC1261h {
        public final /* synthetic */ org.apache.commons.compress.archivers.zip.C1262i.b a;

        public a(org.apache.commons.compress.archivers.zip.C1262i.b bVar) {
            this.a = bVar;
        }

        @Override // org.apache.commons.compress.archivers.zip.InterfaceC1261h
        public org.apache.commons.compress.archivers.zip.a0 createExtraField(org.apache.commons.compress.archivers.zip.h0 h0Var) throws java.lang.IllegalAccessException, java.util.zip.ZipException, java.lang.InstantiationException {
            return org.apache.commons.compress.archivers.zip.C1262i.a(h0Var);
        }

        @Override // org.apache.commons.compress.archivers.zip.InterfaceC1261h
        public org.apache.commons.compress.archivers.zip.a0 fill(org.apache.commons.compress.archivers.zip.a0 a0Var, byte[] bArr, int i, int i2, boolean z) throws java.util.zip.ZipException {
            return org.apache.commons.compress.archivers.zip.C1262i.c(a0Var, bArr, i, i2, z);
        }

        @Override // org.apache.commons.compress.archivers.zip.InterfaceC1278z
        public org.apache.commons.compress.archivers.zip.a0 onUnparseableExtraField(byte[] bArr, int i, int i2, boolean z, int i3) throws java.util.zip.ZipException {
            return this.a.onUnparseableExtraField(bArr, i, i2, z, i3);
        }
    }

    /* renamed from: org.apache.commons.compress.archivers.zip.i$b */
    public static final class b implements org.apache.commons.compress.archivers.zip.InterfaceC1278z {
        public static final int b = 0;
        public static final int c = 1;
        public static final int d = 2;
        public static final org.apache.commons.compress.archivers.zip.C1262i.b e = new org.apache.commons.compress.archivers.zip.C1262i.b(0);
        public static final org.apache.commons.compress.archivers.zip.C1262i.b f = new org.apache.commons.compress.archivers.zip.C1262i.b(1);
        public static final org.apache.commons.compress.archivers.zip.C1262i.b g = new org.apache.commons.compress.archivers.zip.C1262i.b(2);
        public final int a;

        public b(int i) {
            this.a = i;
        }

        public int a() {
            return this.a;
        }

        @Override // org.apache.commons.compress.archivers.zip.InterfaceC1278z
        public org.apache.commons.compress.archivers.zip.a0 onUnparseableExtraField(byte[] bArr, int i, int i2, boolean z, int i3) throws java.util.zip.ZipException {
            int i4 = this.a;
            if (i4 == 0) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append("Bad extra field starting at ");
                sb.append(i);
                sb.append(".  Block length of ");
                sb.append(i3);
                sb.append(" bytes exceeds remaining data of ");
                sb.append(i2 - 4);
                sb.append(" bytes.");
                throw new java.util.zip.ZipException(sb.toString());
            }
            if (i4 == 1) {
                return null;
            }
            if (i4 != 2) {
                throw new java.util.zip.ZipException("Unknown UnparseableExtraField key: " + this.a);
            }
            org.apache.commons.compress.archivers.zip.A a = new org.apache.commons.compress.archivers.zip.A();
            if (z) {
                a.g(bArr, i, i2);
            } else {
                a.b(bArr, i, i2);
            }
            return a;
        }
    }

    static {
        j(org.apache.commons.compress.archivers.zip.C1255b.class);
        j(org.apache.commons.compress.archivers.zip.K.class);
        j(org.apache.commons.compress.archivers.zip.L.class);
        j(org.apache.commons.compress.archivers.zip.C1265l.class);
        j(org.apache.commons.compress.archivers.zip.C1276x.class);
        j(org.apache.commons.compress.archivers.zip.C1275w.class);
        j(org.apache.commons.compress.archivers.zip.M.class);
        j(org.apache.commons.compress.archivers.zip.E.class);
        j(org.apache.commons.compress.archivers.zip.F.class);
        j(org.apache.commons.compress.archivers.zip.G.class);
        j(org.apache.commons.compress.archivers.zip.H.class);
        j(org.apache.commons.compress.archivers.zip.I.class);
        j(org.apache.commons.compress.archivers.zip.J.class);
        j(org.apache.commons.compress.archivers.zip.C1271s.class);
        c = new org.apache.commons.compress.archivers.zip.a0[0];
    }

    public static org.apache.commons.compress.archivers.zip.a0 a(org.apache.commons.compress.archivers.zip.h0 h0Var) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        org.apache.commons.compress.archivers.zip.a0 a0VarB = b(h0Var);
        if (a0VarB != null) {
            return a0VarB;
        }
        org.apache.commons.compress.archivers.zip.B b2 = new org.apache.commons.compress.archivers.zip.B();
        b2.i(h0Var);
        return b2;
    }

    public static org.apache.commons.compress.archivers.zip.a0 b(org.apache.commons.compress.archivers.zip.h0 h0Var) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        java.lang.Class<?> cls = b.get(h0Var);
        if (cls != null) {
            return (org.apache.commons.compress.archivers.zip.a0) cls.newInstance();
        }
        return null;
    }

    public static org.apache.commons.compress.archivers.zip.a0 c(org.apache.commons.compress.archivers.zip.a0 a0Var, byte[] bArr, int i, int i2, boolean z) throws java.util.zip.ZipException {
        try {
            if (z) {
                a0Var.g(bArr, i, i2);
            } else {
                a0Var.b(bArr, i, i2);
            }
            return a0Var;
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            throw ((java.util.zip.ZipException) new java.util.zip.ZipException("Failed to parse corrupt ZIP extra field of type " + java.lang.Integer.toHexString(a0Var.d().c())).initCause(e));
        }
    }

    public static byte[] d(org.apache.commons.compress.archivers.zip.a0[] a0VarArr) {
        byte[] bArrA;
        int length = a0VarArr.length;
        boolean z = length > 0 && (a0VarArr[length + (-1)] instanceof org.apache.commons.compress.archivers.zip.A);
        int i = z ? length - 1 : length;
        int iC = i * 4;
        for (org.apache.commons.compress.archivers.zip.a0 a0Var : a0VarArr) {
            iC += a0Var.f().c();
        }
        byte[] bArr = new byte[iC];
        int length2 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            java.lang.System.arraycopy(a0VarArr[i2].d().a(), 0, bArr, length2, 2);
            java.lang.System.arraycopy(a0VarArr[i2].f().a(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] bArrA2 = a0VarArr[i2].a();
            if (bArrA2 != null) {
                java.lang.System.arraycopy(bArrA2, 0, bArr, length2, bArrA2.length);
                length2 += bArrA2.length;
            }
        }
        if (z && (bArrA = a0VarArr[length - 1].a()) != null) {
            java.lang.System.arraycopy(bArrA, 0, bArr, length2, bArrA.length);
        }
        return bArr;
    }

    public static byte[] e(org.apache.commons.compress.archivers.zip.a0[] a0VarArr) {
        byte[] bArrE;
        int length = a0VarArr.length;
        boolean z = length > 0 && (a0VarArr[length + (-1)] instanceof org.apache.commons.compress.archivers.zip.A);
        int i = z ? length - 1 : length;
        int iC = i * 4;
        for (org.apache.commons.compress.archivers.zip.a0 a0Var : a0VarArr) {
            iC += a0Var.c().c();
        }
        byte[] bArr = new byte[iC];
        int length2 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            java.lang.System.arraycopy(a0VarArr[i2].d().a(), 0, bArr, length2, 2);
            java.lang.System.arraycopy(a0VarArr[i2].c().a(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] bArrE2 = a0VarArr[i2].e();
            if (bArrE2 != null) {
                java.lang.System.arraycopy(bArrE2, 0, bArr, length2, bArrE2.length);
                length2 += bArrE2.length;
            }
        }
        if (z && (bArrE = a0VarArr[length - 1].e()) != null) {
            java.lang.System.arraycopy(bArrE, 0, bArr, length2, bArrE.length);
        }
        return bArr;
    }

    public static org.apache.commons.compress.archivers.zip.a0[] f(byte[] bArr) throws java.util.zip.ZipException {
        return i(bArr, true, org.apache.commons.compress.archivers.zip.C1262i.b.e);
    }

    public static org.apache.commons.compress.archivers.zip.a0[] g(byte[] bArr, boolean z) throws java.util.zip.ZipException {
        return i(bArr, z, org.apache.commons.compress.archivers.zip.C1262i.b.e);
    }

    public static org.apache.commons.compress.archivers.zip.a0[] h(byte[] bArr, boolean z, org.apache.commons.compress.archivers.zip.InterfaceC1261h interfaceC1261h) throws java.util.zip.ZipException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i > length - 4) {
                break;
            }
            org.apache.commons.compress.archivers.zip.h0 h0Var = new org.apache.commons.compress.archivers.zip.h0(bArr, i);
            int iC = new org.apache.commons.compress.archivers.zip.h0(bArr, i + 2).c();
            int i2 = i + 4;
            if (i2 + iC > length) {
                org.apache.commons.compress.archivers.zip.a0 a0VarOnUnparseableExtraField = interfaceC1261h.onUnparseableExtraField(bArr, i, length - i, z, iC);
                if (a0VarOnUnparseableExtraField != null) {
                    arrayList.add(a0VarOnUnparseableExtraField);
                }
            } else {
                try {
                    org.apache.commons.compress.archivers.zip.a0 a0VarCreateExtraField = interfaceC1261h.createExtraField(h0Var);
                    java.util.Objects.requireNonNull(a0VarCreateExtraField, "createExtraField must not return null");
                    org.apache.commons.compress.archivers.zip.a0 a0VarFill = interfaceC1261h.fill(a0VarCreateExtraField, bArr, i2, iC, z);
                    java.util.Objects.requireNonNull(a0VarFill, "fill must not return null");
                    arrayList.add(a0VarFill);
                    i += iC + 4;
                } catch (java.lang.IllegalAccessException | java.lang.InstantiationException e) {
                    throw ((java.util.zip.ZipException) new java.util.zip.ZipException(e.getMessage()).initCause(e));
                }
            }
        }
        return (org.apache.commons.compress.archivers.zip.a0[]) arrayList.toArray(c);
    }

    public static org.apache.commons.compress.archivers.zip.a0[] i(byte[] bArr, boolean z, org.apache.commons.compress.archivers.zip.C1262i.b bVar) throws java.util.zip.ZipException {
        return h(bArr, z, new org.apache.commons.compress.archivers.zip.C1262i.a(bVar));
    }

    public static void j(java.lang.Class<?> cls) {
        try {
            b.put(((org.apache.commons.compress.archivers.zip.a0) cls.newInstance()).d(), cls);
        } catch (java.lang.ClassCastException unused) {
            throw new java.lang.RuntimeException(cls + " doesn't implement ZipExtraField");
        } catch (java.lang.IllegalAccessException unused2) {
            throw new java.lang.RuntimeException(cls + "'s no-arg constructor is not public");
        } catch (java.lang.InstantiationException unused3) {
            throw new java.lang.RuntimeException(cls + " is not a concrete class");
        }
    }
}
