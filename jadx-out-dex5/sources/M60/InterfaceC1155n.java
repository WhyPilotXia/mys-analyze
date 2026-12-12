package m60;

/* renamed from: m60.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC1155n {

    /* renamed from: m60.n$a */
    public static class a extends m60.F {
        public int u;
        public boolean v;
        public boolean w;

        public a(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
            this.u = -1;
        }

        public int H1() {
            return this.u;
        }

        public boolean I1() {
            return this.v;
        }
    }

    default java.util.List<e60.M> c() {
        return java.util.Collections.emptyList();
    }

    m60.H d();

    default int g() {
        return 0;
    }

    int getDepth();

    m60.H r();

    m60.H w();

    /* renamed from: m60.n$b */
    public static class b extends m60.y implements m60.InterfaceC1155n {
        public final int U;
        public int V;
        public java.util.List<e60.M> W;
        public final m60.H X;
        public final m60.H Y;
        public final m60.H Z;

        public b(e60.n0 n0Var, int i) {
            super(n0Var);
            this.U = i;
            this.W = java.util.Collections.emptyList();
            this.X = x2("UNSHALLOW");
            this.Y = x2("REINTERESTING");
            this.Z = x2("DEEPEN_NOT");
        }

        @Override // m60.InterfaceC1155n
        public java.util.List<e60.M> c() {
            return this.W;
        }

        @Override // m60.InterfaceC1155n
        public m60.H d() {
            return this.X;
        }

        @Override // m60.InterfaceC1155n
        public int g() {
            return this.V;
        }

        @Override // m60.InterfaceC1155n
        public int getDepth() {
            return this.U;
        }

        @Override // m60.O
        public m60.F p0(e60.AbstractC0782b abstractC0782b) {
            return new m60.InterfaceC1155n.a(abstractC0782b);
        }

        @Override // m60.InterfaceC1155n
        public m60.H r() {
            return this.Y;
        }

        public void v3(m60.J j) throws java.io.IOException {
            m60.J jF1 = j;
            while (jF1 instanceof m60.M) {
                jF1 = ((m60.M) jF1).f1();
                E2(jF1);
            }
            if (jF1 instanceof m60.InterfaceC1155n.a) {
                ((m60.InterfaceC1155n.a) jF1).u = 0;
            }
            super.i3(j);
        }

        @Override // m60.InterfaceC1155n
        public m60.H w() {
            return this.Z;
        }

        public void w3(m60.J j) throws java.io.IOException {
            if (j instanceof m60.F) {
                j.Q0(this.X);
            }
            super.i3(j);
        }

        public b(e60.V v, int i) {
            super(v);
            this.U = i;
            this.W = java.util.Collections.emptyList();
            this.X = x2("UNSHALLOW");
            this.Y = x2("REINTERESTING");
            this.Z = x2("DEEPEN_NOT");
        }
    }

    /* renamed from: m60.n$c */
    public static class c extends m60.O implements m60.InterfaceC1155n {
        public final int C;
        public int D;
        public java.util.List<e60.M> E;
        public final m60.H F;
        public final m60.H G;
        public final m60.H H;

        public c(e60.n0 n0Var, int i) {
            super(n0Var);
            this.C = i;
            this.E = java.util.Collections.emptyList();
            this.F = x2("UNSHALLOW");
            this.G = x2("REINTERESTING");
            this.H = x2("DEEPEN_NOT");
        }

        public void X2(m60.F f) throws java.io.IOException {
            if (f instanceof m60.InterfaceC1155n.a) {
                ((m60.InterfaceC1155n.a) f).u = 0;
            }
            super.v2(f);
        }

        public void Y2(java.util.List<e60.M> list) {
            java.util.Objects.requireNonNull(list);
            this.E = list;
        }

        public void Z2(int i) {
            this.D = i;
        }

        @Override // m60.O
        /* renamed from: a3, reason: merged with bridge method [inline-methods] */
        public m60.InterfaceC1155n.b W2() {
            m60.InterfaceC1155n.b bVar = new m60.InterfaceC1155n.b(this.a, this.C);
            bVar.V = this.D;
            bVar.W = this.E;
            bVar.d = this.d;
            bVar.e = this.e;
            return bVar;
        }

        @Override // m60.InterfaceC1155n
        public java.util.List<e60.M> c() {
            return this.E;
        }

        @Override // m60.InterfaceC1155n
        public m60.H d() {
            return this.F;
        }

        @Override // m60.InterfaceC1155n
        public int g() {
            return this.D;
        }

        @Override // m60.InterfaceC1155n
        public int getDepth() {
            return this.C;
        }

        @Override // m60.O
        public m60.F p0(e60.AbstractC0782b abstractC0782b) {
            return new m60.InterfaceC1155n.a(abstractC0782b);
        }

        @Override // m60.InterfaceC1155n
        public m60.H r() {
            return this.G;
        }

        @Override // m60.InterfaceC1155n
        public m60.H w() {
            return this.H;
        }

        public c(e60.V v, int i) {
            super(v);
            this.C = i;
            this.E = java.util.Collections.emptyList();
            this.F = x2("UNSHALLOW");
            this.G = x2("REINTERESTING");
            this.H = x2("DEEPEN_NOT");
        }
    }
}
