package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class J extends e60.N.b {
    public static final int m = 1;
    public int l;

    public J(e60.AbstractC0782b abstractC0782b) {
        super(abstractC0782b);
    }

    public final void Q0(m60.H h) {
        this.l = h.c | this.l;
    }

    public final void S0(m60.I i) {
        this.l = i.a | this.l;
    }

    public void T0(java.lang.StringBuilder sb) {
        int i = this.l & 32;
        char c = Y30.f.h;
        sb.append(i != 0 ? 'o' : '-');
        sb.append((this.l & 64) != 0 ? 'q' : '-');
        sb.append((this.l & 16) != 0 ? 't' : '-');
        sb.append((this.l & 8) != 0 ? 'r' : '-');
        sb.append((this.l & 4) != 0 ? 'u' : '-');
        sb.append((this.l & 2) != 0 ? 's' : '-');
        if ((this.l & 1) != 0) {
            c = 'p';
        }
        sb.append(c);
    }

    public final e60.M U0() {
        return this;
    }

    public abstract int V0();

    public final boolean W0(m60.H h) {
        return (h.c & this.l) != 0;
    }

    public final boolean X0(m60.I i) {
        int i2 = this.l;
        int i3 = i.a;
        return (i2 & i3) == i3;
    }

    public final boolean Y0(m60.I i) {
        return (i.a & this.l) != 0;
    }

    public abstract void Z0(m60.O o) throws java.io.IOException;

    public abstract void a1(m60.O o) throws java.io.IOException;

    public final void b1(m60.H h) {
        this.l = (~h.c) & this.l;
    }

    public final void c1(m60.I i) {
        this.l = (~i.a) & this.l;
    }

    @Override // e60.AbstractC0782b
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(e60.C0805v.g(V0()));
        sb.append(' ');
        sb.append(Q());
        sb.append(' ');
        T0(sb);
        return sb.toString();
    }
}
