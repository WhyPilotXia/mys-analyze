package v40;

@Q30.c
/* renamed from: v40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1655d implements P30.InterfaceC0308h {
    public final P30.InterfaceC0309i a;
    public final v40.InterfaceC1672u b;
    public P30.InterfaceC0307g c;
    public z40.C1928b d;
    public v40.C1675x e;

    public C1655d(P30.InterfaceC0309i interfaceC0309i, v40.InterfaceC1672u interfaceC1672u) {
        this.c = null;
        this.d = null;
        this.e = null;
        if (interfaceC0309i == null) {
            throw new java.lang.IllegalArgumentException("Header iterator may not be null");
        }
        if (interfaceC1672u == null) {
            throw new java.lang.IllegalArgumentException("Parser may not be null");
        }
        this.a = interfaceC0309i;
        this.b = interfaceC1672u;
    }

    public final void a() {
        this.e = null;
        this.d = null;
        while (this.a.hasNext()) {
            P30.InterfaceC0306f interfaceC0306fA0 = this.a.a0();
            if (interfaceC0306fA0 instanceof P30.InterfaceC0305e) {
                P30.InterfaceC0305e interfaceC0305e = (P30.InterfaceC0305e) interfaceC0306fA0;
                z40.C1928b buffer = interfaceC0305e.getBuffer();
                this.d = buffer;
                v40.C1675x c1675x = new v40.C1675x(0, buffer.s());
                this.e = c1675x;
                c1675x.e(interfaceC0305e.b());
                return;
            }
            java.lang.String value = interfaceC0306fA0.getValue();
            if (value != null) {
                z40.C1928b c1928b = new z40.C1928b(value.length());
                this.d = c1928b;
                c1928b.c(value);
                this.e = new v40.C1675x(0, this.d.s());
                return;
            }
        }
    }

    public final void b() throws P30.G {
        P30.InterfaceC0307g interfaceC0307gD;
        loop0: while (true) {
            if (!this.a.hasNext() && this.e == null) {
                return;
            }
            v40.C1675x c1675x = this.e;
            if (c1675x == null || c1675x.a()) {
                a();
            }
            if (this.e != null) {
                while (!this.e.a()) {
                    interfaceC0307gD = this.b.d(this.d, this.e);
                    if (interfaceC0307gD.getName().length() != 0 || interfaceC0307gD.getValue() != null) {
                        break loop0;
                    }
                }
                if (this.e.a()) {
                    this.e = null;
                    this.d = null;
                }
            }
        }
        this.c = interfaceC0307gD;
    }

    @Override // P30.InterfaceC0308h, java.util.Iterator
    public boolean hasNext() throws P30.G {
        if (this.c == null) {
            b();
        }
        return this.c != null;
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() throws java.util.NoSuchElementException {
        return nextElement();
    }

    @Override // P30.InterfaceC0308h
    public P30.InterfaceC0307g nextElement() throws P30.G, java.util.NoSuchElementException {
        if (this.c == null) {
            b();
        }
        P30.InterfaceC0307g interfaceC0307g = this.c;
        if (interfaceC0307g == null) {
            throw new java.util.NoSuchElementException("No more header elements available");
        }
        this.c = null;
        return interfaceC0307g;
    }

    @Override // java.util.Iterator
    public void remove() throws java.lang.UnsupportedOperationException {
        throw new java.lang.UnsupportedOperationException("Remove not supported");
    }

    public C1655d(P30.InterfaceC0309i interfaceC0309i) {
        this(interfaceC0309i, v40.C1658g.a);
    }
}
