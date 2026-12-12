package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class j {
    public boolean a;

    public static X50.j e(java.util.Collection<e60.InterfaceC0783b0> collection) {
        try {
            X50.q qVar = new X50.q();
            qVar.i(false);
            qVar.h(false);
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            new X50.y(byteArrayOutputStream).D(qVar).p().I(collection).u();
            return new X50.u(V50.a.d(byteArrayOutputStream.toByteArray()));
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public abstract X50.e B(java.lang.String str, long j) throws java.io.IOException;

    public abstract X50.i P(java.lang.String str) throws java.io.IOException;

    public abstract X50.i Q(java.lang.String str) throws java.io.IOException;

    public void R(boolean z) {
        this.a = z;
    }

    public abstract X50.e a() throws java.io.IOException;

    public abstract X50.i b() throws java.io.IOException;

    public abstract X50.i c(e60.AbstractC0782b abstractC0782b) throws java.io.IOException;

    @A50.b
    public e60.InterfaceC0783b0 d(java.lang.String str) throws java.io.IOException {
        try {
            X50.i iVarP = P(str);
            try {
                e60.InterfaceC0783b0 interfaceC0783b0A = iVarP.b() ? iVarP.a() : null;
                iVarP.close();
                return interfaceC0783b0A;
            } catch (java.lang.Throwable th) {
                if (iVarP != null) {
                    iVarP.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public boolean f(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        try {
            X50.i iVarC = c(abstractC0782b);
            try {
                boolean zB = iVarC.b();
                iVarC.close();
                return zB;
            } catch (java.lang.Throwable th) {
                if (iVarC != null) {
                    iVarC.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public abstract boolean g() throws java.io.IOException;

    public boolean j(java.lang.String str) throws java.io.IOException {
        try {
            X50.i iVarP = P(str);
            try {
                boolean zB = iVarP.b();
                iVarP.close();
                return zB;
            } catch (java.lang.Throwable th) {
                if (iVarP != null) {
                    iVarP.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public boolean o(java.lang.String str) throws java.io.IOException {
        try {
            X50.i iVarQ = Q(str);
            try {
                boolean zB = iVarQ.b();
                iVarQ.close();
                return zB;
            } catch (java.lang.Throwable th) {
                if (iVarQ != null) {
                    iVarQ.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public abstract long r() throws java.io.IOException;

    public abstract long s() throws java.io.IOException;

    @A50.b
    public e60.InterfaceC0783b0 w(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        return x(interfaceC0783b0, 0);
    }

    public final e60.InterfaceC0783b0 x(e60.InterfaceC0783b0 interfaceC0783b0, int i) throws java.io.IOException {
        if (!interfaceC0783b0.i()) {
            return interfaceC0783b0;
        }
        e60.InterfaceC0783b0 target = interfaceC0783b0.getTarget();
        if (5 <= i) {
            return null;
        }
        e60.InterfaceC0783b0 interfaceC0783b0D = d(target.getName());
        if (interfaceC0783b0D == null) {
            return interfaceC0783b0;
        }
        e60.InterfaceC0783b0 interfaceC0783b0X = x(interfaceC0783b0D, i + 1);
        if (interfaceC0783b0X == null) {
            return null;
        }
        return new e60.w0(interfaceC0783b0.getName(), interfaceC0783b0X, interfaceC0783b0.h());
    }

    public X50.e z(java.lang.String str) throws java.io.IOException {
        return B(str, Long.MAX_VALUE);
    }
}
