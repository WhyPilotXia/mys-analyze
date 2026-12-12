package o50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class l extends o50.AbstractC1250f<java.lang.String> {
    public static final java.lang.String g = "Content-Type";

    @Override // o50.AbstractC1250f
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public o50.l g(o50.InterfaceC1247c<? super java.lang.String> listener) {
        super.g(listener);
        return this;
    }

    public final java.nio.charset.Charset k(org.chromium.net.E0 info) {
        java.util.Iterator<java.lang.String> it = info.a().get("Content-Type").iterator();
        java.lang.String str = null;
        while (it.hasNext()) {
            o50.C1246b c1246b = new o50.C1246b(it.next());
            while (c1246b.f()) {
                try {
                    java.lang.String value = c1246b.c().getValue();
                    if (str != null && !value.equalsIgnoreCase(str)) {
                        throw new java.lang.IllegalArgumentException("Multiple charsets provided: " + value + " and " + str);
                    }
                    str = value;
                } catch (o50.C1246b.a unused) {
                    continue;
                }
            }
        }
        return str != null ? java.nio.charset.Charset.forName(str) : java.nio.charset.Charset.defaultCharset();
    }

    @Override // o50.AbstractC1250f
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public java.lang.String i(org.chromium.net.E0 info, byte[] bodyBytes) {
        return new java.lang.String(bodyBytes, k(info));
    }
}
