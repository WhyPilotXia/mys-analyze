package S20;

/* renamed from: S20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0318a {
    public final java.util.jar.JarInputStream a;
    public final java.io.OutputStream b;
    public java.util.jar.JarFile c;
    public long d;
    public final S20.I e;

    /* renamed from: S20.a$b */
    public static class b {
        public final java.util.List a;
        public final java.util.List b;
        public int c = 0;
        public int d = 0;

        public b(java.util.List list, java.util.List list2) {
            this.a = list;
            this.b = list2;
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                this.c += ((S20.F) it.next()).b.length;
            }
            java.util.Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                this.c += ((S20.C0318a.C0063a) it2.next()).b.length;
            }
        }

        public void a(int i) {
            this.d += i;
        }

        public int b() {
            return this.a.size();
        }

        public int c() {
            return this.b.size();
        }

        public int d() {
            return this.c;
        }

        public java.util.List e() {
            return this.a;
        }

        public java.util.List f() {
            return this.b;
        }

        public int g() {
            return this.d;
        }
    }

    public C0318a(java.util.jar.JarInputStream jarInputStream, java.io.OutputStream outputStream, S20.I i) throws java.lang.SecurityException, java.io.IOException {
        this.a = jarInputStream;
        i = i == null ? new S20.I() : i;
        this.e = i;
        this.b = new java.io.BufferedOutputStream(i.r() ? new java.util.zip.GZIPOutputStream(outputStream) : outputStream);
        S20.K.b(i);
    }

    public final boolean a(S20.C0318a.C0063a c0063a, java.util.List list, java.util.List list2) throws S20.G, java.io.IOException {
        long jK = this.e.k();
        if (jK != -1 && jK != 0) {
            long jD = d(c0063a);
            long j = this.d;
            if (jD + j > jK && j > 0) {
                return false;
            }
            this.d = j + jD;
        }
        java.lang.String strE = c0063a.e();
        if (strE.endsWith(".class") && !this.e.u(strE)) {
            S20.F f = new S20.F(c0063a.b);
            f.g(strE);
            list.add(f);
            c0063a.b = new byte[0];
        }
        list2.add(c0063a);
        return true;
    }

    public final void b() throws S20.G, java.io.IOException {
        S20.K.h("Start to perform a normal packing");
        java.util.jar.JarInputStream jarInputStream = this.a;
        java.util.List listF = jarInputStream != null ? S20.K.f(jarInputStream, this.e.t()) : S20.K.e(this.c, this.e.t());
        java.util.List listF2 = f(listF);
        int size = listF2.size();
        int iD = 0;
        int iG = 0;
        for (int i = 0; i < size; i++) {
            S20.C0318a.b bVar = (S20.C0318a.b) listF2.get(i);
            new S20.N().o(bVar, this.b, this.e);
            iD += bVar.d();
            iG += bVar.g();
        }
        S20.K.h("Total: Packed " + iD + " input bytes of " + listF.size() + " files into " + iG + " bytes in " + size + " segments");
        this.b.close();
    }

    public final void c() throws S20.G, java.io.IOException {
        S20.K.h("Start to perform a zero-effort packing");
        java.util.jar.JarInputStream jarInputStream = this.a;
        if (jarInputStream != null) {
            S20.K.d(jarInputStream, this.b);
        } else {
            S20.K.c(this.c, this.b);
        }
    }

    public final long d(S20.C0318a.C0063a c0063a) {
        java.lang.String strE = c0063a.e();
        if (strE.startsWith("META-INF") || strE.startsWith("/META-INF")) {
            return 0L;
        }
        long length = c0063a.b.length;
        return strE.length() + (length >= 0 ? length : 0L) + 5;
    }

    public void e() throws S20.G, java.io.IOException {
        if (this.e.h() == 0) {
            c();
        } else {
            b();
        }
    }

    public final java.util.List f(java.util.List list) throws S20.G, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        long jK = this.e.k();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            S20.C0318a.C0063a c0063a = (S20.C0318a.C0063a) list.get(i);
            if (!a(c0063a, arrayList2, arrayList3)) {
                arrayList.add(new S20.C0318a.b(arrayList2, arrayList3));
                arrayList2 = new java.util.ArrayList();
                arrayList3 = new java.util.ArrayList();
                this.d = 0L;
                a(c0063a, arrayList2, arrayList3);
                this.d = 0L;
            } else if (jK == 0 && d(c0063a) > 0) {
                arrayList.add(new S20.C0318a.b(arrayList2, arrayList3));
                arrayList2 = new java.util.ArrayList();
                arrayList3 = new java.util.ArrayList();
            }
        }
        if (arrayList2.size() > 0 || arrayList3.size() > 0) {
            arrayList.add(new S20.C0318a.b(arrayList2, arrayList3));
        }
        return arrayList;
    }

    /* renamed from: S20.a$a, reason: collision with other inner class name */
    public static class C0063a {
        public final java.lang.String a;
        public byte[] b;
        public final long c;
        public final boolean d;
        public final boolean e;

        public C0063a(java.lang.String str, byte[] bArr, long j) {
            this.a = str;
            this.b = bArr;
            this.c = j;
            this.d = false;
            this.e = false;
        }

        public byte[] c() {
            return this.b;
        }

        public long d() {
            return this.c;
        }

        public java.lang.String e() {
            return this.a;
        }

        public boolean f() {
            return this.d;
        }

        public boolean g() {
            return this.e;
        }

        public void h(byte[] bArr) {
            this.b = bArr;
        }

        public java.lang.String toString() {
            return this.a;
        }

        public C0063a(byte[] bArr, java.util.jar.JarEntry jarEntry) {
            this.a = jarEntry.getName();
            this.b = bArr;
            this.c = jarEntry.getTime();
            this.d = jarEntry.getMethod() == 8;
            this.e = jarEntry.isDirectory();
        }
    }

    public C0318a(java.util.jar.JarFile jarFile, java.io.OutputStream outputStream, S20.I i) throws java.lang.SecurityException, java.io.IOException {
        i = i == null ? new S20.I() : i;
        this.e = i;
        this.b = new java.io.BufferedOutputStream(i.r() ? new java.util.zip.GZIPOutputStream(outputStream) : outputStream);
        this.c = jarFile;
        this.a = null;
        S20.K.b(i);
    }
}
