package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k {
    public final java.util.List<R50.x> a = new java.util.ArrayList();
    public R50.d.a b;
    public long c;
    public R50.n d;
    public R50.n e;
    public boolean f;

    public static void a(java.lang.StringBuilder sb, R50.x xVar) {
        java.lang.String strC;
        R50.g gVarD = xVar.d();
        b(sb, gVarD.o(), xVar.a(), xVar.b());
        sb.append(java.lang.String.format(" %-8s %s", gVarD.p(), xVar.f()));
        if (xVar.f() != R50.g.d.OFFLINE || (strC = xVar.c()) == null) {
            return;
        }
        sb.append(" (");
        sb.append(strC);
        sb.append(')');
    }

    public static void b(java.lang.StringBuilder sb, java.lang.String str, e60.M m, e60.M m2) {
        sb.append(java.lang.String.format("%-10s %-12s %-12s", str, i(m), i(m2)));
    }

    public static java.lang.String i(e60.M m) {
        return m instanceof R50.n ? ((R50.n) m).Q0() : m != null ? m.a(8).l() : "-";
    }

    @A50.b
    public R50.n c() {
        return this.e;
    }

    @A50.b
    public R50.n d() {
        return this.d;
    }

    public java.util.Collection<R50.x> e() {
        return java.util.Collections.unmodifiableList(this.a);
    }

    public R50.d.a f() {
        return this.b;
    }

    public long g() {
        return this.c;
    }

    public boolean h() {
        return this.f;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(h() ? "IDLE" : "RUNNING");
        sb.append(" state ");
        sb.append(f());
        if (g() > 0) {
            sb.append(" term ");
            sb.append(g());
        }
        sb.append('\n');
        sb.append(java.lang.String.format("%-10s %12s %12s\n", "Replica", "Accepted", "Committed"));
        sb.append("------------------------------------\n");
        b(sb, "(leader)", d(), c());
        sb.append('\n');
        java.util.Iterator<R50.x> it = e().iterator();
        while (it.hasNext()) {
            a(sb, it.next());
            sb.append('\n');
        }
        sb.append('\n');
        return sb.toString();
    }
}
