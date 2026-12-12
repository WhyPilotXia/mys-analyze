package p40;

@java.lang.Deprecated
/* renamed from: p40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1430g {
    public final N30.a a;
    public final c40.C0547b b;
    public final int c;
    public final b40.f d;
    public final java.util.LinkedList<p40.C1425b> e;
    public final java.util.Queue<p40.i> f;
    public int g;

    /* renamed from: p40.g$a */
    public class a implements b40.f {
        public a() {
        }

        @Override // b40.f
        public int a(c40.C0547b c0547b) {
            return p40.C1430g.this.c;
        }
    }

    public C1430g(c40.C0547b c0547b, int i) {
        this.a = N30.i.q(getClass());
        this.b = c0547b;
        this.c = i;
        this.d = new p40.C1430g.a();
        this.e = new java.util.LinkedList<>();
        this.f = new java.util.LinkedList();
        this.g = 0;
    }

    public p40.C1425b a(java.lang.Object obj) {
        if (!this.e.isEmpty()) {
            java.util.LinkedList<p40.C1425b> linkedList = this.e;
            java.util.ListIterator<p40.C1425b> listIterator = linkedList.listIterator(linkedList.size());
            while (listIterator.hasPrevious()) {
                p40.C1425b c1425bPrevious = listIterator.previous();
                if (c1425bPrevious.a() == null || z40.f.a(obj, c1425bPrevious.a())) {
                    listIterator.remove();
                    return c1425bPrevious;
                }
            }
        }
        if (f() != 0 || this.e.isEmpty()) {
            return null;
        }
        p40.C1425b c1425bRemove = this.e.remove();
        c1425bRemove.e();
        try {
            c1425bRemove.h().close();
        } catch (java.io.IOException e) {
            this.a.k("I/O error closing connection", e);
        }
        return c1425bRemove;
    }

    public void b(p40.C1425b c1425b) {
        if (this.b.equals(c1425b.k())) {
            this.g++;
            return;
        }
        throw new java.lang.IllegalArgumentException("Entry not planned for this pool.\npool: " + this.b + "\nplan: " + c1425b.k());
    }

    public boolean c(p40.C1425b c1425b) {
        boolean zRemove = this.e.remove(c1425b);
        if (zRemove) {
            this.g--;
        }
        return zRemove;
    }

    public void d() {
        int i = this.g;
        if (i < 1) {
            throw new java.lang.IllegalStateException("There is no entry that could be dropped.");
        }
        this.g = i - 1;
    }

    public void e(p40.C1425b c1425b) {
        int i = this.g;
        if (i < 1) {
            throw new java.lang.IllegalStateException("No entry created for this pool. " + this.b);
        }
        if (i > this.e.size()) {
            this.e.add(c1425b);
            return;
        }
        throw new java.lang.IllegalStateException("No entry allocated from this pool. " + this.b);
    }

    public int f() {
        return this.d.a(this.b) - this.g;
    }

    public final int g() {
        return this.g;
    }

    public final int h() {
        return this.c;
    }

    public final c40.C0547b i() {
        return this.b;
    }

    public boolean j() {
        return !this.f.isEmpty();
    }

    public boolean k() {
        return this.g < 1 && this.f.isEmpty();
    }

    public p40.i l() {
        return this.f.peek();
    }

    public void m(p40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Waiting thread must not be null.");
        }
        this.f.add(iVar);
    }

    public void n(p40.i iVar) {
        if (iVar == null) {
            return;
        }
        this.f.remove(iVar);
    }

    public C1430g(c40.C0547b c0547b, b40.f fVar) {
        this.a = N30.i.q(getClass());
        this.b = c0547b;
        this.d = fVar;
        this.c = fVar.a(c0547b);
        this.e = new java.util.LinkedList<>();
        this.f = new java.util.LinkedList();
        this.g = 0;
    }
}
