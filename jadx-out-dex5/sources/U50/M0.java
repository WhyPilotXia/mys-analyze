package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M0 {
    public static volatile /* synthetic */ int[] c;
    public final U50.H0 a;
    public final boolean b;

    public M0(U50.H0 h0) {
        this(h0, false);
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = c;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.C0807x.f.valuesCustom().length];
        try {
            iArr2[e60.C0807x.f.ALWAYS.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.C0807x.f.FALSE.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.C0807x.f.TRUE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        c = iArr2;
        return iArr2;
    }

    public static java.lang.String i(java.lang.String str) {
        return java.lang.String.valueOf(str) + e60.C0805v.L0;
    }

    public U50.M0 b() throws java.io.IOException {
        v60.C1758t.w(this.a.h);
        v60.C1758t.w(this.a.i);
        v60.C1758t.w(new java.io.File(this.a.i, "heads/"));
        return this;
    }

    public final byte[] c(e60.M m, e60.M m2, e60.X x, java.lang.String str) {
        return e60.C0805v.b(e60.M.N0(m) + ' ' + e60.M.N0(m2) + ' ' + x.h() + '\t' + str.replace(L30.a.b, org.eclipse.jgit.transport.M.c).replace(b60.C0535b.h, org.eclipse.jgit.transport.M.c) + '\n');
    }

    public final java.io.FileOutputStream d(java.io.File file) throws java.io.IOException {
        try {
            return new java.io.FileOutputStream(file, true);
        } catch (java.io.FileNotFoundException e) {
            java.io.File parentFile = file.getParentFile();
            if (parentFile.exists()) {
                throw e;
            }
            if (parentFile.mkdirs() || parentFile.isDirectory()) {
                return new java.io.FileOutputStream(file, true);
            }
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().k0, parentFile));
        }
    }

    public U50.M0 e(e60.i0 i0Var, java.lang.String str, boolean z) throws java.io.IOException {
        e60.M mK = i0Var.k();
        e60.M mJ = i0Var.j();
        e60.InterfaceC0783b0 interfaceC0783b0M = i0Var.m();
        e60.X xO = i0Var.o();
        byte[] bArrC = c(mK, mJ, xO == null ? new e60.X(this.a.S()) : new e60.X(xO), str);
        if (z && interfaceC0783b0M.i()) {
            h(interfaceC0783b0M.getName(), bArrC);
            h(interfaceC0783b0M.g().getName(), bArrC);
        } else {
            h(interfaceC0783b0M.getName(), bArrC);
        }
        return this;
    }

    public U50.M0 f(java.lang.String str, e60.M m, e60.M m2, e60.X x, java.lang.String str2) throws java.io.IOException {
        return h(str, c(m, m2, x, str2));
    }

    public U50.M0 g(java.lang.String str, e60.k0 k0Var) throws java.io.IOException {
        return f(str, k0Var.e(), k0Var.d(), k0Var.f(), k0Var.c());
    }

    public final U50.M0 h(java.lang.String str, byte[] bArr) throws java.io.IOException {
        java.io.File fileD0 = this.a.d0(str);
        if (!this.b && !j(str) && !fileD0.isFile()) {
            return this;
        }
        U50.Z0 z0 = (U50.Z0) this.a.S().z().l(U50.Z0.d);
        try {
            java.io.FileOutputStream fileOutputStreamD = d(fileD0);
            try {
                if (z0.d()) {
                    java.nio.channels.FileChannel channel = fileOutputStreamD.getChannel();
                    java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(bArr);
                    while (byteBufferWrap.remaining() > 0) {
                        channel.write(byteBufferWrap);
                    }
                    channel.force(true);
                } else {
                    fileOutputStreamD.write(bArr);
                }
                if (fileOutputStreamD != null) {
                    fileOutputStreamD.close();
                }
                return this;
            } finally {
            }
        } finally {
        }
    }

    public final boolean j(java.lang.String str) {
        e60.n0 n0VarS = this.a.S();
        e60.C0807x.f fVar = (e60.C0807x.f) n0VarS.z().q(e60.C0802s.a, null, e60.C0802s.J, n0VarS.W0() ? e60.C0807x.f.FALSE : e60.C0807x.f.TRUE);
        if (fVar != null) {
            int i = a()[fVar.ordinal()];
            if (i == 2) {
                return str.equals("HEAD") || str.startsWith(e60.C0805v.B) || str.startsWith(e60.C0805v.C) || str.startsWith(e60.C0805v.E);
            }
            if (i == 3) {
                return str.equals("HEAD") || str.startsWith(e60.C0805v.G);
            }
        }
        return false;
    }

    public M0(U50.H0 h0, boolean z) {
        this.a = h0;
        this.b = z;
    }
}
