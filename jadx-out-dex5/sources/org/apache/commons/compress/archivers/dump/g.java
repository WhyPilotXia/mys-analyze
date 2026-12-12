package org.apache.commons.compress.archivers.dump;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public long a;
    public long b;
    public int c;
    public java.lang.String d;
    public int e;
    public java.lang.String f;
    public java.lang.String g;
    public java.lang.String h;
    public int i;
    public int j;
    public int k;

    public g(byte[] bArr, org.apache.commons.compress.archivers.zip.Y y) throws java.io.IOException {
        this.a = org.apache.commons.compress.archivers.dump.h.c(bArr, 4) * 1000;
        this.b = org.apache.commons.compress.archivers.dump.h.c(bArr, 8) * 1000;
        this.c = org.apache.commons.compress.archivers.dump.h.c(bArr, 12);
        this.d = org.apache.commons.compress.archivers.dump.h.e(y, bArr, 676, 16).trim();
        this.e = org.apache.commons.compress.archivers.dump.h.c(bArr, 692);
        this.f = org.apache.commons.compress.archivers.dump.h.e(y, bArr, 696, 64).trim();
        this.g = org.apache.commons.compress.archivers.dump.h.e(y, bArr, 760, 64).trim();
        this.h = org.apache.commons.compress.archivers.dump.h.e(y, bArr, 824, 64).trim();
        this.i = org.apache.commons.compress.archivers.dump.h.c(bArr, 888);
        this.j = org.apache.commons.compress.archivers.dump.h.c(bArr, 892);
        this.k = org.apache.commons.compress.archivers.dump.h.c(bArr, 896);
    }

    public void A(int i) {
        this.c = i;
    }

    public java.lang.String a() {
        return this.g;
    }

    public java.util.Date b() {
        return new java.util.Date(this.a);
    }

    public java.lang.String c() {
        return this.f;
    }

    public int d() {
        return this.j;
    }

    public int e() {
        return this.i;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            org.apache.commons.compress.archivers.dump.g gVar = (org.apache.commons.compress.archivers.dump.g) obj;
            if (this.a == gVar.a && f() != null && f().equals(gVar.f())) {
                return a() != null && a().equals(gVar.a());
            }
        }
        return false;
    }

    public java.lang.String f() {
        return this.h;
    }

    public java.lang.String g() {
        return this.d;
    }

    public int h() {
        return this.e;
    }

    public int hashCode() {
        int iHashCode = (int) ((this.d != null ? r0.hashCode() : 17) + (this.a * 31));
        java.lang.String str = this.h;
        if (str != null) {
            iHashCode = (str.hashCode() * 31) + 17;
        }
        java.lang.String str2 = this.g;
        return str2 != null ? (str2.hashCode() * 31) + 17 : iHashCode;
    }

    public int i() {
        return this.k;
    }

    public java.util.Date j() {
        return new java.util.Date(this.b);
    }

    public int k() {
        return this.c;
    }

    public boolean l() {
        return (this.i & 128) == 128;
    }

    public boolean m() {
        return (this.i & 32768) == 32768;
    }

    public boolean n() {
        return (this.i & 256) == 256;
    }

    public boolean o() {
        return (this.i & 1) == 1;
    }

    public boolean p() {
        return (this.i & 2) == 2;
    }

    public void q(java.lang.String str) {
        this.g = str;
    }

    public void r(java.util.Date date) {
        this.a = date.getTime();
    }

    public void s(java.lang.String str) {
        this.f = str;
    }

    public void t(int i) {
        this.j = i;
    }

    public void u(int i) {
        this.i = i;
    }

    public void v(java.lang.String str) {
        this.h = str;
    }

    public void w(java.lang.String str) {
        this.d = str;
    }

    public void x(int i) {
        this.e = i;
    }

    public void y(int i) {
        this.k = i;
    }

    public void z(java.util.Date date) {
        this.b = date.getTime();
    }
}
