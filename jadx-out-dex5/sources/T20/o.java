package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o extends T20.e {
    public final T20.c c;
    public int d;
    public java.util.List e;

    public interface b {
        void a(java.io.InputStream inputStream, int i) throws S20.G, java.io.IOException;

        void b(int i, U20.N n);
    }

    public class c extends T20.o.f {
        public final int b;
        public T20.o.d c;

        public c(int i) {
            super();
            this.b = i;
        }

        @Override // T20.o.b
        public void a(java.io.InputStream inputStream, int i) {
            if (this.b > 0) {
                this.c.d(i);
            }
        }

        @Override // T20.o.b
        public void b(int i, U20.N n) {
            this.c.e(n);
        }

        public T20.o.d e() {
            return this.c;
        }

        public int f() {
            return this.b;
        }

        public void g(T20.o.d dVar) {
            this.c = dVar;
            if (this.b < 1) {
                dVar.h();
            }
        }
    }

    public static class d implements T20.o.b {
        public final java.util.List a;
        public boolean b;
        public boolean c;
        public int d;
        public int e;

        public d(java.util.List list) throws java.io.IOException {
            this.a = list;
        }

        @Override // T20.o.b
        public void a(java.io.InputStream inputStream, int i) throws S20.G, java.io.IOException {
            int i2 = this.c ? i + this.d : this.d;
            for (int i3 = 0; i3 < this.a.size(); i3++) {
                ((T20.o.f) this.a.get(i3)).a(inputStream, i2);
            }
        }

        @Override // T20.o.b
        public void b(int i, U20.N n) {
            if (this.c) {
                for (int i2 = 0; i2 < this.a.size(); i2++) {
                    ((T20.o.f) this.a.get(i2)).b(this.e, n);
                }
                this.e++;
            }
        }

        public void d(int i) {
            this.d += i;
        }

        public void e(U20.N n) {
            for (int i = 0; i < this.a.size(); i++) {
                ((T20.o.f) this.a.get(i)).b(this.e, n);
            }
            this.e++;
        }

        public java.util.List f() {
            return this.a;
        }

        public boolean g() {
            return this.b;
        }

        public void h() {
            this.b = true;
        }

        public void i(boolean z) {
            this.c = z;
        }
    }

    public class e extends T20.o.f {
        public final java.lang.String b;
        public int[] c;

        public e(java.lang.String str) {
            super();
            this.b = str;
        }

        @Override // T20.o.b
        public void a(java.io.InputStream inputStream, int i) throws S20.G, java.io.IOException {
            this.c = T20.o.this.a(T20.o.this.c.f() + "_" + this.b, inputStream, T20.o.this.E(this.b), i);
        }

        @Override // T20.o.b
        public void b(int i, U20.N n) {
            int i2;
            long j = this.c[i];
            if (this.b.equals("B") || this.b.equals("FB")) {
                n.q(1, j);
                return;
            }
            if (this.b.equals("SB")) {
                n.q(1, (byte) j);
                return;
            }
            if (this.b.equals("H") || this.b.equals("FH")) {
                n.q(2, j);
                return;
            }
            if (this.b.equals("SH")) {
                n.q(2, (short) j);
                return;
            }
            if (this.b.equals("I") || this.b.equals("FI")) {
                n.q(4, j);
                return;
            }
            if (this.b.equals("SI")) {
                n.q(4, (int) j);
                return;
            }
            if (this.b.equals(A30.i.s) || this.b.equals("FV") || this.b.equals("SV")) {
                return;
            }
            if (this.b.startsWith("PO")) {
                n.p(c(this.b.substring(2).toCharArray()[0]), (int) j);
                return;
            }
            if (this.b.startsWith("P")) {
                n.n(c(this.b.substring(1).toCharArray()[0]), (int) j);
                return;
            }
            if (!this.b.startsWith("OS")) {
                if (this.b.startsWith("O")) {
                    n.o(c(this.b.substring(1).toCharArray()[0]), (int) j);
                    return;
                }
                return;
            }
            int iC = c(this.b.substring(2).toCharArray()[0]);
            if (iC == 1) {
                i2 = (byte) j;
            } else {
                if (iC != 2) {
                    if (iC == 4) {
                        i2 = (int) j;
                    }
                    n.o(iC, (int) j);
                }
                i2 = (short) j;
            }
            j = i2;
            n.o(iC, (int) j);
        }

        public java.lang.String e() {
            return this.b;
        }

        public long f(int i) {
            return this.c[i];
        }
    }

    public abstract class f implements T20.o.b {
        public f() {
        }

        public int c(char c) {
            if (c == 'B') {
                return 1;
            }
            if (c == 'V') {
                return 0;
            }
            if (c != 'H') {
                return c != 'I' ? 0 : 4;
            }
            return 2;
        }
    }

    public class g extends T20.o.f {
        public final java.lang.String b;
        public java.lang.Object c;
        public final int d;

        public g(java.lang.String str) {
            super();
            this.b = str;
            this.d = c(str.charAt(str.length() - 1));
        }

        @Override // T20.o.b
        public void a(java.io.InputStream inputStream, int i) throws S20.G, java.io.IOException {
            if (this.b.startsWith("KI")) {
                T20.o oVar = T20.o.this;
                this.c = oVar.j(oVar.c.f(), inputStream, S20.u.j, i);
                return;
            }
            if (this.b.startsWith("KJ")) {
                T20.o oVar2 = T20.o.this;
                this.c = oVar2.l(oVar2.c.f(), inputStream, S20.u.j, i);
                return;
            }
            if (this.b.startsWith("KF")) {
                T20.o oVar3 = T20.o.this;
                this.c = oVar3.i(oVar3.c.f(), inputStream, S20.u.j, i);
                return;
            }
            if (this.b.startsWith("KD")) {
                T20.o oVar4 = T20.o.this;
                this.c = oVar4.g(oVar4.c.f(), inputStream, S20.u.j, i);
                return;
            }
            if (this.b.startsWith("KS")) {
                T20.o oVar5 = T20.o.this;
                this.c = oVar5.p(oVar5.c.f(), inputStream, S20.u.j, i);
                return;
            }
            if (this.b.startsWith("RC")) {
                T20.o oVar6 = T20.o.this;
                this.c = oVar6.e(oVar6.c.f(), inputStream, S20.u.j, i);
                return;
            }
            if (this.b.startsWith("RS")) {
                T20.o oVar7 = T20.o.this;
                this.c = oVar7.n(oVar7.c.f(), inputStream, S20.u.j, i);
                return;
            }
            if (this.b.startsWith("RD")) {
                T20.o oVar8 = T20.o.this;
                this.c = oVar8.f(oVar8.c.f(), inputStream, S20.u.j, i);
                return;
            }
            if (this.b.startsWith("RF")) {
                T20.o oVar9 = T20.o.this;
                this.c = oVar9.h(oVar9.c.f(), inputStream, S20.u.j, i);
                return;
            }
            if (this.b.startsWith("RM")) {
                T20.o oVar10 = T20.o.this;
                this.c = oVar10.m(oVar10.c.f(), inputStream, S20.u.j, i);
            } else if (this.b.startsWith("RI")) {
                T20.o oVar11 = T20.o.this;
                this.c = oVar11.k(oVar11.c.f(), inputStream, S20.u.j, i);
            } else if (this.b.startsWith("RU")) {
                T20.o oVar12 = T20.o.this;
                this.c = oVar12.q(oVar12.c.f(), inputStream, S20.u.j, i);
            }
        }

        @Override // T20.o.b
        public void b(int i, U20.N n) {
            if (this.b.startsWith("KI")) {
                n.r(this.d, ((U20.C0370m[]) this.c)[i]);
                return;
            }
            if (this.b.startsWith("KJ")) {
                n.r(this.d, ((U20.C0372o[]) this.c)[i]);
                return;
            }
            if (this.b.startsWith("KF")) {
                n.r(this.d, ((U20.C0369l[]) this.c)[i]);
                return;
            }
            if (this.b.startsWith("KD")) {
                n.r(this.d, ((U20.C0366i[]) this.c)[i]);
                return;
            }
            if (this.b.startsWith("KS")) {
                n.r(this.d, ((U20.u[]) this.c)[i]);
                return;
            }
            if (this.b.startsWith("RC")) {
                n.r(this.d, ((U20.C0363f[]) this.c)[i]);
                return;
            }
            if (this.b.startsWith("RS")) {
                n.r(this.d, ((U20.v[]) this.c)[i]);
                return;
            }
            if (this.b.startsWith("RD")) {
                n.r(this.d, ((U20.C0375s[]) this.c)[i]);
                return;
            }
            if (this.b.startsWith("RF")) {
                n.r(this.d, ((U20.C0368k[]) this.c)[i]);
                return;
            }
            if (this.b.startsWith("RM")) {
                n.r(this.d, ((U20.r[]) this.c)[i]);
            } else if (this.b.startsWith("RI")) {
                n.r(this.d, ((U20.C0371n[]) this.c)[i]);
            } else if (this.b.startsWith("RU")) {
                n.r(this.d, ((U20.v[]) this.c)[i]);
            }
        }

        public java.lang.String d() {
            return this.b;
        }
    }

    public class h extends T20.o.f {
        public final T20.o.e b;
        public final java.util.List c;

        public h(java.lang.String str, java.lang.String str2) throws java.io.IOException {
            super();
            this.c = new java.util.ArrayList();
            this.b = T20.o.this.new e(str);
            java.io.StringReader stringReader = new java.io.StringReader(str2);
            while (true) {
                T20.o.f fVarL = T20.o.this.L(stringReader);
                if (fVarL == null) {
                    return;
                } else {
                    this.c.add(fVarL);
                }
            }
        }

        @Override // T20.o.b
        public void a(java.io.InputStream inputStream, int i) throws S20.G, java.io.IOException {
            this.b.a(inputStream, i);
            int iF = 0;
            for (int i2 = 0; i2 < i; i2++) {
                iF = (int) (iF + this.b.f(i2));
            }
            for (int i3 = 0; i3 < this.c.size(); i3++) {
                ((T20.o.f) this.c.get(i3)).a(inputStream, iF);
            }
        }

        @Override // T20.o.b
        public void b(int i, U20.N n) {
            this.b.b(i, n);
            int iF = 0;
            for (int i2 = 0; i2 < i; i2++) {
                iF = (int) (iF + this.b.f(i2));
            }
            long jF = this.b.f(i);
            for (int i3 = iF; i3 < iF + jF; i3++) {
                for (int i4 = 0; i4 < this.c.size(); i4++) {
                    ((T20.o.f) this.c.get(i4)).b(i3, n);
                }
            }
        }

        public T20.o.e e() {
            return this.b;
        }

        public java.util.List f() {
            return this.c;
        }
    }

    public class i extends T20.o.f {
        public final T20.o.e b;
        public final java.util.List c;
        public final java.util.List d;
        public int[] e;
        public int f;

        public i(java.lang.String str, java.util.List list, java.util.List list2) {
            super();
            this.b = T20.o.this.new e(str);
            this.c = list;
            this.d = list2;
        }

        @Override // T20.o.b
        public void a(java.io.InputStream inputStream, int i) throws S20.G, java.io.IOException {
            this.b.a(inputStream, i);
            int[] iArr = this.b.c;
            this.e = new int[this.c.size()];
            for (int i2 = 0; i2 < this.e.length; i2++) {
                T20.o.j jVar = (T20.o.j) this.c.get(i2);
                for (int i3 : iArr) {
                    if (jVar.e(i3)) {
                        int[] iArr2 = this.e;
                        iArr2[i2] = iArr2[i2] + 1;
                    }
                }
                jVar.a(inputStream, this.e[i2]);
            }
            for (int i4 : iArr) {
                boolean z = false;
                for (int i5 = 0; i5 < this.c.size(); i5++) {
                    if (((T20.o.j) this.c.get(i5)).e(i4)) {
                        z = true;
                    }
                }
                if (!z) {
                    this.f++;
                }
            }
            if (this.d != null) {
                for (int i6 = 0; i6 < this.d.size(); i6++) {
                    ((T20.o.f) this.d.get(i6)).a(inputStream, this.f);
                }
            }
        }

        @Override // T20.o.b
        public void b(int i, U20.N n) {
            this.b.b(i, n);
            int[] iArr = this.b.c;
            long jF = this.b.f(i);
            int i2 = 0;
            boolean z = true;
            for (int i3 = 0; i3 < this.c.size(); i3++) {
                T20.o.j jVar = (T20.o.j) this.c.get(i3);
                if (jVar.e(jF)) {
                    for (int i4 = 0; i4 < i; i4++) {
                        if (jVar.e(iArr[i4])) {
                            i2++;
                        }
                    }
                    jVar.b(i2, n);
                    z = false;
                }
            }
            if (z) {
                int i5 = 0;
                for (int i6 = 0; i6 < i; i6++) {
                    boolean z2 = false;
                    for (int i7 = 0; i7 < this.c.size(); i7++) {
                        if (((T20.o.j) this.c.get(i7)).e(iArr[i6])) {
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        i5++;
                    }
                }
                if (this.d != null) {
                    for (int i8 = 0; i8 < this.d.size(); i8++) {
                        ((T20.o.f) this.d.get(i8)).b(i5, n);
                    }
                }
            }
        }

        public java.util.List d() {
            return this.d;
        }

        public java.util.List e() {
            return this.c;
        }

        public T20.o.e f() {
            return this.b;
        }
    }

    public o(T20.q qVar, T20.c cVar) throws java.io.IOException {
        super(qVar);
        this.c = cVar;
        I();
        cVar.l(this.d);
    }

    public int D() {
        return this.d;
    }

    public S20.C0320c E(java.lang.String str) {
        return str.indexOf(79) >= 0 ? S20.u.c : str.indexOf(80) >= 0 ? S20.u.b : (str.indexOf(83) < 0 || str.indexOf("KS") >= 0 || str.indexOf("RS") >= 0) ? str.indexOf(66) >= 0 ? S20.u.d : S20.u.j : S20.u.h;
    }

    public final U20.AbstractC0360c F(int i2, java.util.List list) {
        U20.N n = new U20.N(this.a.f().P(this.c.f()), this.c.d());
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((T20.o.b) list.get(i3)).b(i2, n);
        }
        return n;
    }

    public final java.io.StringReader G(java.io.StringReader stringReader) throws java.io.IOException {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        int i2 = -1;
        while (i2 != 0) {
            char c2 = (char) stringReader.read();
            if (c2 == ']') {
                i2++;
            }
            if (c2 == '[') {
                i2--;
            }
            if (i2 != 0) {
                stringBuffer.append(c2);
            }
        }
        return new java.io.StringReader(stringBuffer.toString());
    }

    public java.util.List H(java.io.InputStream inputStream, int i2) throws S20.G, java.io.IOException {
        for (int i3 = 0; i3 < this.e.size(); i3++) {
            ((T20.o.b) this.e.get(i3)).a(inputStream, i2);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(i2);
        for (int i4 = 0; i4 < i2; i4++) {
            arrayList.add(F(i4, this.e));
        }
        return arrayList;
    }

    public final void I() throws java.io.IOException {
        if (this.e != null) {
            return;
        }
        this.e = new java.util.ArrayList();
        java.io.StringReader stringReader = new java.io.StringReader(this.c.e());
        while (true) {
            T20.o.b bVarK = K(stringReader);
            if (bVarK == null) {
                P();
                return;
            }
            this.e.add(bVarK);
        }
    }

    public final java.util.List J(java.io.StringReader stringReader) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (true) {
            T20.o.f fVarL = L(stringReader);
            if (fVarL == null) {
                return arrayList;
            }
            arrayList.add(fVarL);
        }
    }

    public final T20.o.b K(java.io.StringReader stringReader) throws java.io.IOException {
        stringReader.mark(1);
        int i2 = stringReader.read();
        if (i2 == -1) {
            return null;
        }
        if (i2 == 91) {
            return new T20.o.d(J(G(stringReader)));
        }
        stringReader.reset();
        return L(stringReader);
    }

    public final T20.o.f L(java.io.StringReader stringReader) throws java.io.IOException {
        int i2 = stringReader.read();
        java.util.List listJ = null;
        if (i2 == -1) {
            return null;
        }
        if (i2 == 40) {
            int iIntValue = N(stringReader).intValue();
            stringReader.read();
            return new T20.o.c(iIntValue);
        }
        if (i2 != 66) {
            if (i2 != 70) {
                if (i2 != 75) {
                    if (i2 != 86 && i2 != 72 && i2 != 73) {
                        switch (i2) {
                            case 78:
                                char c2 = (char) stringReader.read();
                                stringReader.read();
                                break;
                            case A30.f.v1 /* 79 */:
                                stringReader.mark(1);
                                if (stringReader.read() == 83) {
                                    break;
                                } else {
                                    stringReader.reset();
                                    break;
                                }
                            case A30.f.w1 /* 80 */:
                                stringReader.mark(1);
                                if (stringReader.read() == 79) {
                                    break;
                                } else {
                                    stringReader.reset();
                                    break;
                                }
                            default:
                                switch (i2) {
                                    case 84:
                                        java.lang.String str = "" + ((char) stringReader.read());
                                        if (str.equals("S")) {
                                            str = str + ((char) stringReader.read());
                                        }
                                        java.util.ArrayList arrayList = new java.util.ArrayList();
                                        while (true) {
                                            T20.o.j jVarM = M(stringReader);
                                            if (jVarM == null) {
                                                stringReader.read();
                                                stringReader.read();
                                                stringReader.read();
                                                stringReader.mark(1);
                                                if (((char) stringReader.read()) != ']') {
                                                    stringReader.reset();
                                                    listJ = J(G(stringReader));
                                                }
                                                break;
                                            } else {
                                                arrayList.add(jVarM);
                                            }
                                        }
                                }
                                break;
                        }
                        return null;
                    }
                }
                java.lang.StringBuilder sb = new java.lang.StringBuilder("");
                sb.append((char) i2);
                sb.append((char) stringReader.read());
                char c3 = (char) stringReader.read();
                sb.append(c3);
                if (c3 == 'N') {
                    sb.append((char) stringReader.read());
                }
                return new T20.o.g(sb.toString());
            }
            return new T20.o.e(new java.lang.String(new char[]{(char) i2, (char) stringReader.read()}));
        }
        return new T20.o.e(new java.lang.String(new char[]{(char) i2}));
    }

    public final T20.o.j M(java.io.StringReader stringReader) throws java.io.IOException {
        java.lang.Integer numN;
        stringReader.mark(2);
        stringReader.read();
        if (((char) stringReader.read()) == ')') {
            stringReader.reset();
            return null;
        }
        stringReader.reset();
        stringReader.read();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        do {
            numN = N(stringReader);
            if (numN != null) {
                arrayList.add(numN);
                stringReader.read();
            }
        } while (numN != null);
        stringReader.read();
        stringReader.mark(1);
        if (((char) stringReader.read()) == ']') {
            return new T20.o.j(arrayList);
        }
        stringReader.reset();
        return new T20.o.j(arrayList, J(G(stringReader)));
    }

    public final java.lang.Integer N(java.io.StringReader stringReader) throws java.io.IOException {
        stringReader.mark(1);
        int i2 = 0;
        boolean z = ((char) stringReader.read()) == '-';
        if (!z) {
            stringReader.reset();
        }
        stringReader.mark(100);
        while (true) {
            int i3 = stringReader.read();
            if (i3 == -1 || !java.lang.Character.isDigit((char) i3)) {
                break;
            }
            i2++;
        }
        stringReader.reset();
        if (i2 == 0) {
            return null;
        }
        char[] cArr = new char[i2];
        if (stringReader.read(cArr) != i2) {
            throw new java.io.IOException("Error reading from the input stream");
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(z ? "-" : "");
        sb.append(new java.lang.String(cArr));
        return java.lang.Integer.valueOf(java.lang.Integer.parseInt(sb.toString()));
    }

    public final java.lang.String O(java.io.StringReader stringReader) throws java.io.IOException {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        int i2 = -1;
        while (i2 != 0) {
            char c2 = (char) stringReader.read();
            if (c2 == ']') {
                i2++;
            }
            if (c2 == '[') {
                i2--;
            }
            if (i2 != 0) {
                stringBuffer.append(c2);
            }
        }
        return stringBuffer.toString();
    }

    public final void P() {
        int iQ = 0;
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            T20.o.b bVar = (T20.o.b) this.e.get(i2);
            if (bVar instanceof T20.o.d) {
                T20.o.d dVar = (T20.o.d) bVar;
                if (i2 == 0) {
                    dVar.i(true);
                }
                java.util.List list = dVar.a;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    iQ += Q(i2, dVar, (T20.o.f) list.get(i3));
                }
            }
        }
        this.d = iQ;
    }

    public final int Q(int i2, T20.o.d dVar, T20.o.f fVar) {
        int iQ = 0;
        if (!(fVar instanceof T20.o.c)) {
            if (!(fVar instanceof T20.o.h)) {
                return 0;
            }
            java.util.Iterator it = ((T20.o.h) fVar).c.iterator();
            while (it.hasNext()) {
                iQ += Q(i2, dVar, (T20.o.f) it.next());
            }
            return iQ;
        }
        T20.o.c cVar = (T20.o.c) fVar;
        int i3 = cVar.b;
        if (i3 == 0) {
            cVar.g(dVar);
        } else {
            if (i3 > 0) {
                for (int i4 = i2 + 1; i4 < this.e.size(); i4++) {
                    T20.o.b bVar = (T20.o.b) this.e.get(i4);
                    if ((bVar instanceof T20.o.d) && i3 - 1 == 0) {
                        cVar.g((T20.o.d) bVar);
                        return 0;
                    }
                }
                return 0;
            }
            int i5 = i2 - 1;
            while (true) {
                if (i5 < 0) {
                    break;
                }
                T20.o.b bVar2 = (T20.o.b) this.e.get(i5);
                if ((bVar2 instanceof T20.o.d) && (i3 = i3 + 1) == 0) {
                    cVar.g((T20.o.d) bVar2);
                    break;
                }
                i5--;
            }
        }
        return 1;
    }

    public void R(int[] iArr) throws java.io.IOException {
        I();
        int i2 = 0;
        for (int i3 = 0; i3 < this.e.size(); i3++) {
            T20.o.b bVar = (T20.o.b) this.e.get(i3);
            if (bVar instanceof T20.o.d) {
                T20.o.d dVar = (T20.o.d) bVar;
                if (dVar.g()) {
                    dVar.d(iArr[i2]);
                    i2++;
                }
            }
        }
    }

    @Override // T20.e
    public void y(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
    }

    @Override // T20.e
    public void z() throws S20.G, java.io.IOException {
    }

    public class j extends T20.o.f {
        public java.util.List b;
        public final java.util.List c;

        public j(java.util.List list) {
            super();
            this.c = list;
        }

        @Override // T20.o.b
        public void a(java.io.InputStream inputStream, int i) throws S20.G, java.io.IOException {
            if (this.b != null) {
                for (int i2 = 0; i2 < this.b.size(); i2++) {
                    ((T20.o.f) this.b.get(i2)).a(inputStream, i);
                }
            }
        }

        @Override // T20.o.b
        public void b(int i, U20.N n) {
            if (this.b != null) {
                for (int i2 = 0; i2 < this.b.size(); i2++) {
                    ((T20.o.f) this.b.get(i2)).b(i, n);
                }
            }
        }

        public java.util.List d() {
            java.util.List list = this.b;
            return list == null ? java.util.Collections.EMPTY_LIST : list;
        }

        public boolean e(long j) {
            return this.c.contains(java.lang.Integer.valueOf((int) j));
        }

        public j(java.util.List list, java.util.List list2) throws java.io.IOException {
            super();
            this.c = list;
            this.b = list2;
        }
    }
}
