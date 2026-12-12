package o50;

/* renamed from: o50.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1250f<T> extends o50.AbstractC1249e {
    public static final java.lang.String e = "Content-Length";
    public static final int f = 2147483639;
    public java.io.ByteArrayOutputStream b;
    public java.nio.channels.WritableByteChannel c;
    public final java.util.Set<o50.InterfaceC1247c<? super T>> d = new java.util.LinkedHashSet();

    public static long h(org.chromium.net.E0 info) {
        java.util.List<java.lang.String> list = info.a().get("Content-Length");
        if (list == null || list.size() != 1) {
            return -1L;
        }
        try {
            return java.lang.Long.parseLong(list.get(0));
        } catch (java.lang.NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // o50.AbstractC1249e
    public final void a(org.chromium.net.E0 info, java.nio.ByteBuffer bodyChunk) throws java.lang.Exception {
        this.c.write(bodyChunk);
    }

    @Override // o50.AbstractC1249e
    public final void b(@i.Q org.chromium.net.E0 info) {
        java.util.Iterator<o50.InterfaceC1247c<? super T>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().b(info);
        }
    }

    @Override // o50.AbstractC1249e
    public final void c(@i.Q org.chromium.net.E0 info, org.chromium.net.AbstractC1306t exception) {
        java.util.Iterator<o50.InterfaceC1247c<? super T>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().c(info, exception);
        }
    }

    @Override // o50.AbstractC1249e
    public final void d(org.chromium.net.E0 info) {
        long jH = h(info);
        if (jH > 2147483639) {
            throw new java.lang.IllegalArgumentException("The body is too large and wouldn't fit in a byte array!");
        }
        if (jH >= 0) {
            this.b = new java.io.ByteArrayOutputStream((int) jH);
        } else {
            this.b = new java.io.ByteArrayOutputStream();
        }
        this.c = java.nio.channels.Channels.newChannel(this.b);
    }

    @Override // o50.AbstractC1249e
    public final void e(org.chromium.net.E0 info) {
        T tI = i(info, this.b.toByteArray());
        java.util.Iterator<o50.InterfaceC1247c<? super T>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().a(info, tI);
        }
    }

    public o50.AbstractC1249e g(o50.InterfaceC1247c<? super T> listener) {
        this.d.add(listener);
        return this;
    }

    public abstract T i(org.chromium.net.E0 info, byte[] bodyBytes);
}
