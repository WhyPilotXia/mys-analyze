package q40;

@Q30.c
/* renamed from: q40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1448b implements g40.InterfaceC0966h {
    public final java.util.Map<java.lang.String, g40.InterfaceC0961c> a = new java.util.HashMap(10);

    public g40.InterfaceC0961c f(java.lang.String str) {
        return this.a.get(str);
    }

    public g40.InterfaceC0961c g(java.lang.String str) {
        g40.InterfaceC0961c interfaceC0961cF = f(str);
        if (interfaceC0961cF != null) {
            return interfaceC0961cF;
        }
        throw new java.lang.IllegalStateException("Handler not registered for " + str + " attribute.");
    }

    public java.util.Collection<g40.InterfaceC0961c> h() {
        return this.a.values();
    }

    public void i(java.lang.String str, g40.InterfaceC0961c interfaceC0961c) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Attribute name may not be null");
        }
        if (interfaceC0961c == null) {
            throw new java.lang.IllegalArgumentException("Attribute handler may not be null");
        }
        this.a.put(str, interfaceC0961c);
    }
}
