package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class j0 {
    public final java.util.Collection<e60.InterfaceC0783b0> a;

    public j0(java.util.Collection<e60.InterfaceC0783b0> collection) {
        this.a = e60.C0785c0.d(collection);
    }

    public abstract void a(java.lang.String str, byte[] bArr) throws java.io.IOException;

    public void b() throws java.io.IOException {
        e60.M mA;
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        char[] cArr = new char[40];
        for (e60.InterfaceC0783b0 interfaceC0783b0 : this.a) {
            if (!"HEAD".equals(interfaceC0783b0.getName()) && (mA = interfaceC0783b0.a()) != null) {
                mA.u(cArr, stringWriter);
                stringWriter.write(9);
                stringWriter.write(interfaceC0783b0.getName());
                stringWriter.write(10);
                e60.M mD = interfaceC0783b0.d();
                if (mD != null) {
                    mD.u(cArr, stringWriter);
                    stringWriter.write(9);
                    stringWriter.write(interfaceC0783b0.getName());
                    stringWriter.write("^{}\n");
                }
            }
        }
        a(e60.C0805v.M, e60.C0805v.b(stringWriter.toString()));
    }

    public void c() throws java.io.IOException {
        boolean z;
        java.util.Iterator<e60.InterfaceC0783b0> it = this.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            e60.InterfaceC0783b0 next = it.next();
            if (next.c().isPacked() && next.e()) {
                z = true;
                break;
            }
        }
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        if (z) {
            stringWriter.write(U50.H0.r);
            if (z) {
                stringWriter.write(U50.H0.s);
            }
            stringWriter.write(10);
        }
        char[] cArr = new char[40];
        for (e60.InterfaceC0783b0 interfaceC0783b0 : this.a) {
            if (interfaceC0783b0.c() == e60.InterfaceC0783b0.a.PACKED) {
                e60.M mA = interfaceC0783b0.a();
                mA.getClass();
                mA.u(cArr, stringWriter);
                stringWriter.write(32);
                stringWriter.write(interfaceC0783b0.getName());
                stringWriter.write(10);
                e60.M mD = interfaceC0783b0.d();
                if (mD != null) {
                    stringWriter.write(94);
                    mD.u(cArr, stringWriter);
                    stringWriter.write(10);
                }
            }
        }
        a(e60.C0805v.P, e60.C0805v.b(stringWriter.toString()));
    }

    public j0(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) {
        if (map instanceof v60.X) {
            this.a = map.values();
        } else {
            this.a = e60.C0785c0.d(map.values());
        }
    }

    public j0(v60.V<e60.InterfaceC0783b0> v) {
        this.a = v.i();
    }
}
