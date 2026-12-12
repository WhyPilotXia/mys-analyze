package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l extends b30.q {
    public static final byte l = 8;
    public byte f = 8;
    public boolean g = false;
    public boolean h = false;
    public boolean i = false;
    public org.apache.commons.imaging.formats.png.f j = null;
    public java.util.List<? extends org.apache.commons.imaging.formats.png.m> k = null;

    public byte k() {
        return this.f;
    }

    public org.apache.commons.imaging.formats.png.f l() {
        return this.j;
    }

    public java.util.List<? extends org.apache.commons.imaging.formats.png.m> m() {
        java.util.List<? extends org.apache.commons.imaging.formats.png.m> list = this.k;
        if (list != null) {
            return java.util.Collections.unmodifiableList(list);
        }
        return null;
    }

    public boolean n() {
        return this.g;
    }

    public boolean o() {
        return this.h;
    }

    public boolean p() {
        return this.i;
    }

    public void q(byte b) {
        this.f = b;
    }

    public void r(boolean z) {
        this.g = z;
    }

    public void s(boolean z) {
        this.h = z;
    }

    public void t(org.apache.commons.imaging.formats.png.f fVar) {
        this.j = fVar;
    }

    public void u(boolean z) {
        this.i = z;
    }

    public void v(java.util.List<? extends org.apache.commons.imaging.formats.png.m> list) {
        this.k = java.util.Collections.unmodifiableList(list);
    }
}
