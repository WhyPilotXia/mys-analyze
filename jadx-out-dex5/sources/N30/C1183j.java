package n30;

/* renamed from: n30.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1183j extends p30.C1421d {
    public void A(c30.AbstractC0542a abstractC0542a, java.io.OutputStream outputStream) throws Z20.i, Z20.h, java.io.IOException {
        B(abstractC0542a, outputStream, false);
    }

    public void B(c30.AbstractC0542a abstractC0542a, java.io.OutputStream outputStream, boolean z) throws Z20.i, Z20.h, java.io.IOException {
        java.util.List<p30.C1421d.b> list = p(abstractC0542a).a;
        java.util.List listS = s(list);
        if (listS.size() > 1) {
            throw new Z20.h("Image contains more than one Photoshop App13 segment.");
        }
        java.util.List<? extends p30.C1421d.b> listX = x(list);
        if (!z && listS.size() == 1) {
            p30.C1421d.C0162d c0162d = (p30.C1421d.C0162d) listS.get(0);
            listX.add(list.indexOf(c0162d), new p30.C1421d.C0162d(c0162d.a, new n30.C1177d().y(new n30.k(new java.util.ArrayList(), new n30.C1177d().v(c0162d.b(), new k30.C1076d()).a()))));
        }
        z(outputStream, listX);
    }

    public void C(java.io.File file, java.io.OutputStream outputStream) throws Z20.i, Z20.h, java.io.IOException {
        P(file, outputStream, false);
    }

    public void P(java.io.File file, java.io.OutputStream outputStream, boolean z) throws Z20.i, Z20.h, java.io.IOException {
        B(new c30.C0544c(file), outputStream, z);
    }

    public void Q(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws Z20.i, Z20.h, java.io.IOException {
        R(inputStream, outputStream, false);
    }

    public void R(java.io.InputStream inputStream, java.io.OutputStream outputStream, boolean z) throws Z20.i, Z20.h, java.io.IOException {
        B(new c30.C0545d(inputStream, null), outputStream, z);
    }

    public void S(byte[] bArr, java.io.OutputStream outputStream) throws Z20.i, Z20.h, java.io.IOException {
        V(bArr, outputStream, false);
    }

    public void V(byte[] bArr, java.io.OutputStream outputStream, boolean z) throws Z20.i, Z20.h, java.io.IOException {
        B(new c30.C0543b(bArr), outputStream, z);
    }

    public void X(c30.AbstractC0542a abstractC0542a, java.io.OutputStream outputStream, n30.k kVar) throws Z20.i, Z20.h, java.io.IOException {
        java.util.List<p30.C1421d.b> list = p(abstractC0542a).a;
        if (s(list).size() > 1) {
            throw new Z20.h("Image contains more than one Photoshop App13 segment.");
        }
        java.util.List listX = x(list);
        java.util.List<n30.C1174a> listA = kVar.a();
        listA.add(new n30.C1174a(n30.C1175b.C, Z20.m.a, new n30.C1177d().x(kVar.c())));
        z(outputStream, u(listX, java.util.Arrays.asList(new p30.C1421d.C0162d(k30.C1073a.l, new n30.C1177d().y(new n30.k(kVar.c(), listA))))));
    }

    public void a0(java.io.File file, java.io.OutputStream outputStream, n30.k kVar) throws Z20.i, Z20.h, java.io.IOException {
        X(new c30.C0544c(file), outputStream, kVar);
    }

    public void k0(java.io.InputStream inputStream, java.io.OutputStream outputStream, n30.k kVar) throws Z20.i, Z20.h, java.io.IOException {
        X(new c30.C0545d(inputStream, null), outputStream, kVar);
    }

    public void l0(byte[] bArr, java.io.OutputStream outputStream, n30.k kVar) throws Z20.i, Z20.h, java.io.IOException {
        X(new c30.C0543b(bArr), outputStream, kVar);
    }
}
