package h60;

/* renamed from: h60.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0993e {
    @java.lang.Deprecated
    public void a(java.io.OutputStream outputStream, h60.C0996h c0996h, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) throws java.io.IOException {
        b(outputStream, c0996h, str, str2, str3, java.nio.charset.Charset.forName(str4));
    }

    public void b(java.io.OutputStream outputStream, h60.C0996h c0996h, java.lang.String str, java.lang.String str2, java.lang.String str3, java.nio.charset.Charset charset) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList(3);
        arrayList.add(str);
        arrayList.add(str2);
        arrayList.add(str3);
        d(outputStream, c0996h, arrayList, charset);
    }

    @java.lang.Deprecated
    public void c(java.io.OutputStream outputStream, h60.C0996h<F50.q> c0996h, java.util.List<java.lang.String> list, java.lang.String str) throws java.io.IOException {
        d(outputStream, c0996h, list, java.nio.charset.Charset.forName(str));
    }

    public void d(java.io.OutputStream outputStream, h60.C0996h<F50.q> c0996h, java.util.List<java.lang.String> list, java.nio.charset.Charset charset) throws java.io.IOException {
        new h60.C0994f(outputStream, c0996h, list, charset).a();
    }
}
