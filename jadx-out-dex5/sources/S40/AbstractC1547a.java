package s40;

@Q30.c
/* renamed from: s40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1547a<T extends P30.s> implements u40.InterfaceC1618c<T> {
    public static final int h = 0;
    public static final int i = 1;
    public final u40.f a;
    public final int b;
    public final int c;
    public final java.util.List<z40.C1928b> d;
    public final v40.InterfaceC1674w e;
    public int f;
    public T g;

    public AbstractC1547a(u40.f fVar, v40.InterfaceC1674w interfaceC1674w, w40.i iVar) {
        if (fVar == null) {
            throw new java.lang.IllegalArgumentException("Session input buffer may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        this.a = fVar;
        this.b = iVar.k(w40.InterfaceC1778c.F, -1);
        this.c = iVar.k(w40.InterfaceC1778c.E, -1);
        this.e = interfaceC1674w == null ? v40.C1663l.b : interfaceC1674w;
        this.d = new java.util.ArrayList();
        this.f = 0;
    }

    public static P30.InterfaceC0306f[] b(u40.f fVar, int i2, int i3, v40.InterfaceC1674w interfaceC1674w) throws P30.C0315o, java.io.IOException {
        if (interfaceC1674w == null) {
            interfaceC1674w = v40.C1663l.b;
        }
        return c(fVar, i2, i3, interfaceC1674w, new java.util.ArrayList());
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
    
        r8 = new P30.InterfaceC0306f[r12.size()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008e, code lost:
    
        if (r5 >= r12.size()) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
    
        r8[r5] = r11.b(r12.get(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009c, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009f, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a9, code lost:
    
        throw new P30.H(r8.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00aa, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static P30.InterfaceC0306f[] c(u40.f fVar, int i2, int i3, v40.InterfaceC1674w interfaceC1674w, java.util.List<z40.C1928b> list) throws P30.C0315o, java.io.IOException {
        char cK;
        if (fVar == null) {
            throw new java.lang.IllegalArgumentException("Session input buffer may not be null");
        }
        if (interfaceC1674w == null) {
            throw new java.lang.IllegalArgumentException("Line parser may not be null");
        }
        if (list == null) {
            throw new java.lang.IllegalArgumentException("Header line list may not be null");
        }
        z40.C1928b c1928b = null;
        z40.C1928b c1928b2 = null;
        while (true) {
            if (c1928b == null) {
                c1928b = new z40.C1928b(64);
            } else {
                c1928b.l();
            }
            int i4 = 0;
            if (fVar.a(c1928b) == -1 || c1928b.s() < 1) {
                break;
            }
            if ((c1928b.k(0) == ' ' || c1928b.k(0) == '\t') && c1928b2 != null) {
                while (i4 < c1928b.s() && ((cK = c1928b.k(i4)) == ' ' || cK == '\t')) {
                    i4++;
                }
                if (i3 > 0 && ((c1928b2.s() + 1) + c1928b.s()) - i4 > i3) {
                    throw new java.io.IOException("Maximum line length limit exceeded");
                }
                c1928b2.a(' ');
                c1928b2.f(c1928b, i4, c1928b.s() - i4);
            } else {
                list.add(c1928b);
                c1928b2 = c1928b;
                c1928b = null;
            }
            if (i2 > 0 && list.size() >= i2) {
                throw new java.io.IOException("Maximum header count exceeded");
            }
        }
    }

    public abstract T a(u40.f fVar) throws P30.C0315o, P30.G, java.io.IOException;

    @Override // u40.InterfaceC1618c
    public T m() throws P30.C0315o, java.io.IOException {
        int i2 = this.f;
        if (i2 == 0) {
            try {
                this.g = (T) a(this.a);
                this.f = 1;
            } catch (P30.G e) {
                throw new P30.H(e.getMessage(), e);
            }
        } else if (i2 != 1) {
            throw new java.lang.IllegalStateException("Inconsistent parser state");
        }
        this.g.f(c(this.a, this.b, this.c, this.e, this.d));
        T t = this.g;
        this.g = null;
        this.d.clear();
        this.f = 0;
        return t;
    }
}
