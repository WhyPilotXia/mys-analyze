package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w0 implements e60.InterfaceC0783b0 {
    public final java.lang.String b;
    public final e60.InterfaceC0783b0 c;
    public final long d;

    public w0(@A50.a java.lang.String str, @A50.a e60.InterfaceC0783b0 interfaceC0783b0) {
        this.b = str;
        this.c = interfaceC0783b0;
        this.d = -1L;
    }

    @Override // e60.InterfaceC0783b0
    @A50.b
    public e60.M a() {
        return g().a();
    }

    @Override // e60.InterfaceC0783b0
    @A50.a
    public e60.InterfaceC0783b0.a c() {
        return e60.InterfaceC0783b0.a.LOOSE;
    }

    @Override // e60.InterfaceC0783b0
    @A50.b
    public e60.M d() {
        return g().d();
    }

    @Override // e60.InterfaceC0783b0
    public boolean e() {
        return g().e();
    }

    @Override // e60.InterfaceC0783b0
    @A50.a
    public e60.InterfaceC0783b0 g() {
        e60.InterfaceC0783b0 target = getTarget();
        while (target.i()) {
            target = target.getTarget();
        }
        return target;
    }

    @Override // e60.InterfaceC0783b0
    @A50.a
    public java.lang.String getName() {
        return this.b;
    }

    @Override // e60.InterfaceC0783b0
    @A50.a
    public e60.InterfaceC0783b0 getTarget() {
        return this.c;
    }

    @Override // e60.InterfaceC0783b0
    public long h() {
        long j = this.d;
        if (j != -1) {
            return j;
        }
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // e60.InterfaceC0783b0
    public boolean i() {
        return true;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("SymbolicRef[");
        e60.InterfaceC0783b0 target = this;
        while (target.i()) {
            sb.append(target.getName());
            sb.append(" -> ");
            target = target.getTarget();
        }
        sb.append(target.getName());
        sb.append('=');
        sb.append(e60.M.N0(target.a()));
        sb.append("(");
        sb.append(this.d);
        sb.append(")]");
        return sb.toString();
    }

    public w0(@A50.a java.lang.String str, @A50.a e60.InterfaceC0783b0 interfaceC0783b0, long j) {
        this.b = str;
        this.c = interfaceC0783b0;
        this.d = j;
    }
}
