package k30;

/* renamed from: k30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1074b implements b30.k {
    public static final java.lang.String c = java.lang.System.getProperty("line.separator");
    public final k30.C1077e a;
    public final z30.i b;

    public C1074b(k30.C1077e c1077e, z30.i iVar) {
        this.a = c1077e;
        this.b = iVar;
    }

    @Override // b30.k
    public java.lang.String a(java.lang.String str) {
        if (str == null) {
            str = "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        if (this.b == null) {
            sb.append("No Exif metadata.");
        } else {
            sb.append("Exif metadata:");
            sb.append(c);
            sb.append(this.b.a(b60.C0535b.g));
        }
        java.lang.String str2 = c;
        sb.append(str2);
        sb.append(str);
        if (this.a == null) {
            sb.append("No Photoshop (IPTC) metadata.");
        } else {
            sb.append("Photoshop (IPTC) metadata:");
            sb.append(str2);
            sb.append(this.a.a(b60.C0535b.g));
        }
        return sb.toString();
    }

    public void b() {
        L30.a.c(toString());
    }

    public z30.f c(F30.C0229a c0229a) {
        try {
            z30.i iVar = this.b;
            if (iVar != null) {
                return iVar.e(c0229a);
            }
            return null;
        } catch (Z20.h unused) {
            return null;
        }
    }

    public z30.f d(F30.C0229a c0229a) {
        try {
            z30.i iVar = this.b;
            if (iVar != null) {
                return iVar.f(c0229a, true);
            }
            return null;
        } catch (Z20.h unused) {
            return null;
        }
    }

    public java.awt.image.BufferedImage e() throws Z20.h, java.io.IOException {
        java.awt.image.BufferedImage bufferedImageO;
        z30.i iVar = this.b;
        if (iVar == null) {
            return null;
        }
        java.util.Iterator<? extends b30.k.a> it = iVar.h().iterator();
        while (it.hasNext()) {
            z30.i.a aVar = (z30.i.a) it.next();
            java.awt.image.BufferedImage bufferedImageJ = aVar.j();
            if (bufferedImageJ != null) {
                return bufferedImageJ;
            }
            z30.C1924a c1924aH = aVar.h();
            if (c1924aH != null) {
                try {
                    bufferedImageO = Z20.l.o(c1924aH.d());
                } catch (Z20.n | java.io.IOException unused) {
                    bufferedImageO = javax.imageio.ImageIO.read(new java.io.ByteArrayInputStream(c1924aH.d()));
                } catch (java.lang.Throwable th) {
                    javax.imageio.ImageIO.read(new java.io.ByteArrayInputStream(c1924aH.d()));
                    throw th;
                }
                if (bufferedImageO != null) {
                    return bufferedImageO;
                }
            }
        }
        return null;
    }

    public byte[] f() {
        z30.i iVar = this.b;
        if (iVar == null) {
            return null;
        }
        java.util.Iterator<? extends b30.k.a> it = iVar.h().iterator();
        while (it.hasNext()) {
            z30.i.a aVar = (z30.i.a) it.next();
            byte[] bArrD = aVar.h() != null ? aVar.h().d() : null;
            if (bArrD != null) {
                return bArrD;
            }
        }
        return null;
    }

    public java.awt.Dimension g() throws Z20.h, java.io.IOException {
        byte[] bArrF = f();
        if (bArrF != null) {
            return Z20.l.H(bArrF);
        }
        return null;
    }

    @Override // b30.k
    public java.util.List<b30.k.a> getItems() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        z30.i iVar = this.b;
        if (iVar != null) {
            arrayList.addAll(iVar.getItems());
        }
        k30.C1077e c1077e = this.a;
        if (c1077e != null) {
            arrayList.addAll(c1077e.getItems());
        }
        return arrayList;
    }

    public z30.i h() {
        return this.b;
    }

    public k30.C1077e i() {
        return this.a;
    }

    public z30.h j() {
        z30.i iVar = this.b;
        if (iVar == null) {
            return null;
        }
        java.util.Iterator<? extends b30.k.a> it = iVar.h().iterator();
        while (it.hasNext()) {
            z30.h hVarK = ((z30.i.a) it.next()).k();
            if (hVarK != null) {
                return hVarK;
            }
        }
        return null;
    }

    public java.lang.String toString() {
        return a(null);
    }
}
