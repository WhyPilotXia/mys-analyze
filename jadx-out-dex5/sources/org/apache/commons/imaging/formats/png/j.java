package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j extends Z20.f {
    public final java.util.List<org.apache.commons.imaging.formats.png.m> t;
    public final org.apache.commons.imaging.formats.png.f u;

    public j(java.lang.String str, int i, java.util.List<java.lang.String> list, Z20.d dVar, java.lang.String str2, int i2, java.lang.String str3, int i3, int i4, float f, int i5, float f2, int i6, boolean z, boolean z2, boolean z3, Z20.f.a aVar, Z20.f.b bVar, java.util.List<org.apache.commons.imaging.formats.png.m> list2, org.apache.commons.imaging.formats.png.f fVar) {
        super(str, i, list, dVar, str2, i2, str3, i3, i4, f, i5, f2, i6, z, z2, z3, aVar, bVar);
        this.t = list2;
        this.u = fVar;
    }

    public org.apache.commons.imaging.formats.png.f u() {
        return this.u;
    }

    public java.util.List<org.apache.commons.imaging.formats.png.m> v() {
        return new java.util.ArrayList(this.t);
    }
}
