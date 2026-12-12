package s40;

@Q30.c
/* renamed from: s40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1548b<T extends P30.s> implements u40.d<T> {
    public final u40.g a;
    public final z40.C1928b b;
    public final v40.InterfaceC1673v c;

    public AbstractC1548b(u40.g gVar, v40.InterfaceC1673v interfaceC1673v, w40.i iVar) {
        if (gVar == null) {
            throw new java.lang.IllegalArgumentException("Session input buffer may not be null");
        }
        this.a = gVar;
        this.b = new z40.C1928b(128);
        this.c = interfaceC1673v == null ? v40.C1662k.a : interfaceC1673v;
    }

    @Override // u40.d
    public void a(T t) throws P30.C0315o, java.io.IOException {
        if (t == null) {
            throw new java.lang.IllegalArgumentException("HTTP message may not be null");
        }
        b(t);
        P30.InterfaceC0309i interfaceC0309iP = t.p();
        while (interfaceC0309iP.hasNext()) {
            this.a.a(this.c.a(this.b, interfaceC0309iP.a0()));
        }
        this.b.l();
        this.a.a(this.b);
    }

    public abstract void b(T t) throws java.io.IOException;
}
