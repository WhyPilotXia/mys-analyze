package p30;

/* renamed from: p30.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1423f extends p30.C1421d {
    public void A(c30.AbstractC0542a abstractC0542a, java.io.OutputStream outputStream) throws Z20.h, java.io.IOException {
        z(outputStream, y(p(abstractC0542a).a));
    }

    public void B(java.io.File file, java.io.OutputStream outputStream) throws Z20.h, java.io.IOException {
        A(new c30.C0544c(file), outputStream);
    }

    public void C(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws Z20.h, java.io.IOException {
        A(new c30.C0545d(inputStream, null), outputStream);
    }

    public void P(byte[] bArr, java.io.OutputStream outputStream) throws Z20.h, java.io.IOException {
        A(new c30.C0543b(bArr), outputStream);
    }

    public void Q(c30.AbstractC0542a abstractC0542a, java.io.OutputStream outputStream, java.lang.String str) throws Z20.i, Z20.h, java.io.IOException {
        java.util.List listY = y(p(abstractC0542a).a);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        byte[] bytes = str.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        int i = 0;
        while (i < bytes.length) {
            int iMin = java.lang.Math.min(bytes.length, 65535);
            arrayList.add(new p30.C1421d.C0162d(k30.C1073a.j, X(bytes, i, iMin)));
            i += iMin;
        }
        z(outputStream, u(listY, arrayList));
    }

    public void R(java.io.File file, java.io.OutputStream outputStream, java.lang.String str) throws Z20.i, Z20.h, java.io.IOException {
        Q(new c30.C0544c(file), outputStream, str);
    }

    public void S(java.io.InputStream inputStream, java.io.OutputStream outputStream, java.lang.String str) throws Z20.i, Z20.h, java.io.IOException {
        Q(new c30.C0545d(inputStream, null), outputStream, str);
    }

    public void V(byte[] bArr, java.io.OutputStream outputStream, java.lang.String str) throws Z20.i, Z20.h, java.io.IOException {
        Q(new c30.C0543b(bArr), outputStream, str);
    }

    public final byte[] X(byte[] bArr, int i, int i2) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        k30.C1073a.e.f(byteArrayOutputStream);
        byteArrayOutputStream.write(bArr, i, i2);
        return byteArrayOutputStream.toByteArray();
    }
}
