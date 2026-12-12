package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D extends S20.AbstractC0322e {
    public java.util.List f;
    public int[] g;
    public final S20.x h;
    public final S20.C0319b.a i;
    public boolean j;
    public S20.D.d k;

    public interface a {
        void a(java.io.OutputStream outputStream) throws S20.G, java.io.IOException;

        void b(S20.C c, java.io.InputStream inputStream);

        void c(S20.A a, java.util.Map map);
    }

    public class b extends S20.D.e {
        public final int b;
        public S20.D.c c;

        public b(int i) {
            super();
            this.b = i;
        }

        @Override // S20.D.a
        public void a(java.io.OutputStream outputStream) {
        }

        @Override // S20.D.a
        public void b(S20.C c, java.io.InputStream inputStream) {
            this.c.b(c, inputStream);
            if (this.b < 1) {
                this.c.f();
            }
        }

        @Override // S20.D.a
        public void c(S20.A a, java.util.Map map) {
        }

        public S20.D.c f() {
            return this.c;
        }

        public int g() {
            return this.b;
        }

        public void h(S20.D.c cVar) {
            this.c = cVar;
            if (this.b < 1) {
                cVar.i();
            }
        }
    }

    public class c implements S20.D.a {
        public final java.util.List a;
        public boolean b;
        public int c;

        public c(java.util.List list) throws java.io.IOException {
            this.a = list;
        }

        @Override // S20.D.a
        public void a(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
            java.util.Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((S20.D.a) it.next()).a(outputStream);
            }
        }

        @Override // S20.D.a
        public void b(S20.C c, java.io.InputStream inputStream) {
            java.util.Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((S20.D.a) it.next()).b(c, inputStream);
            }
        }

        @Override // S20.D.a
        public void c(S20.A a, java.util.Map map) {
            java.util.Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((S20.D.a) it.next()).c(a, map);
            }
        }

        public void f() {
            int[] iArr = S20.D.this.g;
            int i = this.c;
            iArr[i] = iArr[i] + 1;
        }

        public java.util.List g() {
            return this.a;
        }

        public boolean h() {
            return this.b;
        }

        public void i() {
            this.b = true;
        }

        public void j(int i) {
            this.c = i;
        }
    }

    public abstract class e implements S20.D.a {
        public e() {
        }

        public int d(char c) {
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

    public class f extends S20.D.e {
        public final java.lang.String b;
        public java.util.List c;
        public boolean d;

        public f(java.lang.String str) {
            super();
            this.d = false;
            this.b = str;
            this.d = str.indexOf(78) != -1;
        }

        @Override // S20.D.a
        public void a(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
            int[] iArrD = this.d ? S20.D.this.d(this.c) : S20.D.this.c(this.c);
            byte[] bArrE = S20.D.this.e(this.b, iArrD, S20.u.j);
            outputStream.write(bArrE);
            S20.K.h("Wrote " + bArrE.length + " bytes from " + this.b + "[" + iArrD.length + "]");
        }

        @Override // S20.D.a
        public void b(S20.C c, java.io.InputStream inputStream) {
            int iF = S20.D.this.F(4, inputStream);
            if (this.b.startsWith("RC")) {
                this.c.add(S20.D.this.h.x(c.m(iF)));
                return;
            }
            if (this.b.startsWith("RU")) {
                this.c.add(S20.D.this.h.G(c.o(iF)));
            } else if (this.b.startsWith("RS")) {
                this.c.add(S20.D.this.h.F(c.o(iF)));
            } else {
                this.c.add(S20.D.this.h.H(c.n(iF)));
            }
        }

        @Override // S20.D.a
        public void c(S20.A a, java.util.Map map) {
        }

        public java.lang.String e() {
            return this.b;
        }
    }

    public class g extends S20.D.e {
        public final S20.D.d b;
        public final java.util.List c;

        public g(java.lang.String str, java.lang.String str2) throws java.io.IOException {
            super();
            this.c = new java.util.ArrayList();
            this.b = S20.D.this.new d(str);
            java.io.StringReader stringReader = new java.io.StringReader(str2);
            while (true) {
                S20.D.e eVarH = S20.D.this.H(stringReader);
                if (eVarH == null) {
                    return;
                } else {
                    this.c.add(eVarH);
                }
            }
        }

        @Override // S20.D.a
        public void a(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
            this.b.a(outputStream);
            java.util.Iterator it = this.c.iterator();
            while (it.hasNext()) {
                ((S20.D.a) it.next()).a(outputStream);
            }
        }

        @Override // S20.D.a
        public void b(S20.C c, java.io.InputStream inputStream) {
            this.b.b(c, inputStream);
            int iF = this.b.f();
            for (int i = 0; i < iF; i++) {
                java.util.Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((S20.D.a) it.next()).b(c, inputStream);
                }
            }
        }

        @Override // S20.D.a
        public void c(S20.A a, java.util.Map map) {
            java.util.Iterator it = this.c.iterator();
            while (it.hasNext()) {
                ((S20.D.a) it.next()).c(a, map);
            }
        }

        public S20.D.d f() {
            return this.b;
        }

        public java.util.List g() {
            return this.c;
        }
    }

    public class h extends S20.D.e {
        public final S20.D.d b;
        public final java.util.List c;
        public final java.util.List d;

        public h(java.lang.String str, java.util.List list, java.util.List list2) {
            super();
            this.b = S20.D.this.new d(str);
            this.c = list;
            this.d = list2;
        }

        @Override // S20.D.a
        public void a(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
            this.b.a(outputStream);
            java.util.Iterator it = this.c.iterator();
            while (it.hasNext()) {
                ((S20.D.i) it.next()).a(outputStream);
            }
            java.util.Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                ((S20.D.a) it2.next()).a(outputStream);
            }
        }

        @Override // S20.D.a
        public void b(S20.C c, java.io.InputStream inputStream) {
            this.b.b(c, inputStream);
            long jF = this.b.f();
            boolean z = true;
            for (int i = 0; i < this.c.size(); i++) {
                S20.D.i iVar = (S20.D.i) this.c.get(i);
                if (iVar.f(jF)) {
                    iVar.b(c, inputStream);
                    z = false;
                }
            }
            if (z) {
                for (int i2 = 0; i2 < this.d.size(); i2++) {
                    ((S20.D.e) this.d.get(i2)).b(c, inputStream);
                }
            }
        }

        @Override // S20.D.a
        public void c(S20.A a, java.util.Map map) {
            java.util.Iterator it = this.c.iterator();
            while (it.hasNext()) {
                ((S20.D.i) it.next()).c(a, map);
            }
            java.util.Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                ((S20.D.a) it2.next()).c(a, map);
            }
        }

        public java.util.List e() {
            return this.d;
        }

        public java.util.List f() {
            return this.c;
        }

        public S20.D.d g() {
            return this.b;
        }
    }

    public D(int i2, S20.x xVar, S20.O o, S20.C0319b.a aVar) throws java.io.IOException {
        super(i2, o);
        this.i = aVar;
        this.h = xVar;
        D();
    }

    public final java.io.StringReader A(java.io.StringReader stringReader) throws java.io.IOException {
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

    public boolean B() {
        return this.j;
    }

    public int[] C() {
        return this.g;
    }

    public final void D() throws java.io.IOException {
        java.lang.String strC = this.i.d.c();
        if (this.f != null) {
            return;
        }
        this.f = new java.util.ArrayList();
        java.io.StringReader stringReader = new java.io.StringReader(strC);
        while (true) {
            S20.D.a aVarG = G(stringReader);
            if (aVarG == null) {
                M();
                return;
            }
            this.f.add(aVarG);
        }
    }

    public final java.util.List E(java.io.StringReader stringReader) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (true) {
            S20.D.e eVarH = H(stringReader);
            if (eVarH == null) {
                return arrayList;
            }
            arrayList.add(eVarH);
        }
    }

    public final int F(int i2, java.io.InputStream inputStream) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            try {
                i3 = (i3 << 8) | inputStream.read();
            } catch (java.io.IOException unused) {
                throw new java.lang.RuntimeException("Error reading unknown attribute");
            }
        }
        if (i2 == 1) {
            i3 = (byte) i3;
        }
        return i2 == 2 ? (short) i3 : i3;
    }

    public final S20.D.a G(java.io.StringReader stringReader) throws java.io.IOException {
        stringReader.mark(1);
        int i2 = stringReader.read();
        if (i2 == -1) {
            return null;
        }
        if (i2 == 91) {
            return new S20.D.c(E(A(stringReader)));
        }
        stringReader.reset();
        return H(stringReader);
    }

    public final S20.D.e H(java.io.StringReader stringReader) throws java.io.IOException {
        int i2 = stringReader.read();
        java.util.List listE = null;
        if (i2 == -1) {
            return null;
        }
        if (i2 == 40) {
            int iIntValue = J(stringReader).intValue();
            stringReader.read();
            return new S20.D.b(iIntValue);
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
                                    S20.D.d dVar = new S20.D.d("PO" + ((char) stringReader.read()), this.k);
                                    this.k = dVar;
                                    break;
                                } else {
                                    stringReader.reset();
                                    S20.D.d dVar2 = new S20.D.d("P" + ((char) stringReader.read()));
                                    this.k = dVar2;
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
                                            S20.D.i iVarI = I(stringReader);
                                            if (iVarI == null) {
                                                stringReader.read();
                                                stringReader.read();
                                                stringReader.read();
                                                stringReader.mark(1);
                                                if (((char) stringReader.read()) != ']') {
                                                    stringReader.reset();
                                                    listE = E(A(stringReader));
                                                }
                                                break;
                                            } else {
                                                arrayList.add(iVarI);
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
                return new S20.D.f(sb.toString());
            }
            return new S20.D.d(new java.lang.String(new char[]{(char) i2, (char) stringReader.read()}));
        }
        return new S20.D.d(new java.lang.String(new char[]{(char) i2}));
    }

    public final S20.D.i I(java.io.StringReader stringReader) throws java.io.IOException {
        java.lang.Integer numJ;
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
            numJ = J(stringReader);
            if (numJ != null) {
                arrayList.add(numJ);
                stringReader.read();
            }
        } while (numJ != null);
        stringReader.read();
        stringReader.mark(1);
        if (((char) stringReader.read()) == ']') {
            return new S20.D.i(arrayList);
        }
        stringReader.reset();
        return new S20.D.i(arrayList, E(A(stringReader)));
    }

    public final java.lang.Integer J(java.io.StringReader stringReader) throws java.io.IOException {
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

    public final java.lang.String K(java.io.StringReader stringReader) throws java.io.IOException {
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

    public void L(S20.A a2, java.util.Map map) {
        java.util.Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((S20.D.a) it.next()).c(a2, map);
        }
    }

    public final void M() {
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            S20.D.a aVar = (S20.D.a) this.f.get(i2);
            if (aVar instanceof S20.D.c) {
                S20.D.c cVar = (S20.D.c) aVar;
                java.util.List list = cVar.a;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    N(i2, cVar, (S20.D.e) list.get(i3));
                }
            }
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f.size(); i5++) {
            S20.D.a aVar2 = (S20.D.a) this.f.get(i5);
            if (aVar2 instanceof S20.D.c) {
                S20.D.c cVar2 = (S20.D.c) aVar2;
                if (cVar2.b) {
                    cVar2.j(i4);
                    i4++;
                }
            }
        }
        this.g = new int[i4];
    }

    public final void N(int i2, S20.D.c cVar, S20.D.e eVar) {
        if (!(eVar instanceof S20.D.b)) {
            if (eVar instanceof S20.D.g) {
                java.util.Iterator it = ((S20.D.g) eVar).c.iterator();
                while (it.hasNext()) {
                    N(i2, cVar, (S20.D.e) it.next());
                }
                return;
            }
            return;
        }
        S20.D.b bVar = (S20.D.b) eVar;
        int i3 = bVar.b;
        if (i3 == 0) {
            bVar.h(cVar);
            return;
        }
        if (i3 <= 0) {
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                S20.D.a aVar = (S20.D.a) this.f.get(i4);
                if ((aVar instanceof S20.D.c) && (i3 = i3 + 1) == 0) {
                    bVar.h((S20.D.c) aVar);
                    return;
                }
            }
            return;
        }
        while (true) {
            i2++;
            if (i2 >= this.f.size()) {
                return;
            }
            S20.D.a aVar2 = (S20.D.a) this.f.get(i2);
            if ((aVar2 instanceof S20.D.c) && i3 - 1 == 0) {
                bVar.h((S20.D.c) aVar2);
                return;
            }
        }
    }

    @Override // S20.AbstractC0322e
    public void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        java.util.Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((S20.D.a) it.next()).a(outputStream);
        }
    }

    public void w(S20.C c2) {
        this.j = true;
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(c2.b());
        java.util.Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((S20.D.a) it.next()).b(c2, byteArrayInputStream);
        }
    }

    public java.lang.String x() {
        return this.i.c.c();
    }

    public final S20.C0320c y(java.lang.String str) {
        return str.indexOf(79) >= 0 ? S20.u.c : str.indexOf(80) >= 0 ? S20.u.b : (str.indexOf(83) < 0 || str.indexOf("KS") >= 0 || str.indexOf("RS") >= 0) ? str.indexOf(66) >= 0 ? S20.u.d : S20.u.j : S20.u.h;
    }

    public int z() {
        return this.i.a;
    }

    public class i extends S20.D.e {
        public final java.util.List b;
        public final java.util.List c;

        public i(java.util.List list) {
            super();
            this.c = list;
            this.b = java.util.Collections.EMPTY_LIST;
        }

        @Override // S20.D.a
        public void a(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
            for (int i = 0; i < this.b.size(); i++) {
                ((S20.D.e) this.b.get(i)).a(outputStream);
            }
        }

        @Override // S20.D.a
        public void b(S20.C c, java.io.InputStream inputStream) {
            for (int i = 0; i < this.b.size(); i++) {
                ((S20.D.e) this.b.get(i)).b(c, inputStream);
            }
        }

        @Override // S20.D.a
        public void c(S20.A a, java.util.Map map) {
            for (int i = 0; i < this.b.size(); i++) {
                ((S20.D.e) this.b.get(i)).c(a, map);
            }
        }

        public java.util.List e() {
            return this.b;
        }

        public boolean f(long j) {
            return this.c.contains(java.lang.Integer.valueOf((int) j));
        }

        public i(java.util.List list, java.util.List list2) throws java.io.IOException {
            super();
            this.c = list;
            this.b = list2;
        }
    }

    public class d extends S20.D.e {
        public final java.lang.String b;
        public final java.util.List c;
        public final S20.C0320c d;
        public S20.D.d e;
        public int f;

        public d(java.lang.String str) {
            super();
            this.c = new java.util.ArrayList();
            this.b = str;
            this.d = S20.D.this.y(str);
        }

        @Override // S20.D.a
        public void a(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
            S20.K.h("Writing new attribute bands...");
            S20.D d = S20.D.this;
            byte[] bArrE = d.e(this.b, d.l(this.c), this.d);
            outputStream.write(bArrE);
            S20.K.h("Wrote " + bArrE.length + " bytes from " + this.b + "[" + this.c.size() + "]");
        }

        @Override // S20.D.a
        public void b(S20.C c, java.io.InputStream inputStream) {
            int iF;
            int iF2;
            org.objectweb.asm.Label labelValueOf = null;
            if (this.b.equals("B") || this.b.equals("FB")) {
                iF = S20.D.this.F(1, inputStream) & 255;
            } else if (this.b.equals("SB")) {
                iF = S20.D.this.F(1, inputStream);
            } else if (this.b.equals("H") || this.b.equals("FH")) {
                iF = S20.D.this.F(2, inputStream) & 65535;
            } else if (this.b.equals("SH")) {
                iF = S20.D.this.F(2, inputStream);
            } else if (this.b.equals("I") || this.b.equals("FI") || this.b.equals("SI")) {
                iF = S20.D.this.F(4, inputStream);
            } else if (this.b.equals(A30.i.s) || this.b.equals("FV") || this.b.equals("SV")) {
                iF = 0;
            } else {
                if (this.b.startsWith("PO") || this.b.startsWith("OS")) {
                    iF2 = S20.D.this.F(d(this.b.substring(2).toCharArray()[0]), inputStream) + this.e.f;
                    labelValueOf = c.c(iF2);
                    this.f = iF2;
                } else if (this.b.startsWith("P")) {
                    iF2 = S20.D.this.F(d(this.b.substring(1).toCharArray()[0]), inputStream);
                    labelValueOf = c.c(iF2);
                    this.f = iF2;
                } else {
                    if (this.b.startsWith("O")) {
                        iF2 = S20.D.this.F(d(this.b.substring(1).toCharArray()[0]), inputStream) + this.e.f;
                        labelValueOf = c.c(iF2);
                        this.f = iF2;
                    }
                    iF = 0;
                }
                iF = iF2;
            }
            if (labelValueOf == null) {
                labelValueOf = java.lang.Integer.valueOf(iF);
            }
            this.c.add(labelValueOf);
        }

        @Override // S20.D.a
        public void c(S20.A a, java.util.Map map) {
            if (this.b.startsWith("O") || this.b.startsWith("PO")) {
                g(this.e.c, a, map);
                return;
            }
            if (this.b.startsWith("P")) {
                for (int size = this.c.size() - 1; size >= 0; size--) {
                    java.lang.Object obj = this.c.get(size);
                    if (obj instanceof java.lang.Integer) {
                        return;
                    }
                    if (obj instanceof org.objectweb.asm.Label) {
                        this.c.remove(size);
                        this.c.add(size, java.lang.Integer.valueOf(a.e(((java.lang.Integer) map.get(obj)).intValue())));
                    }
                }
            }
        }

        public java.lang.String e() {
            return this.b;
        }

        public int f() {
            return ((java.lang.Integer) this.c.get(r0.size() - 1)).intValue();
        }

        public final void g(java.util.List list, S20.A a, java.util.Map map) {
            for (int size = this.c.size() - 1; size >= 0; size--) {
                java.lang.Object obj = this.c.get(size);
                if (obj instanceof java.lang.Integer) {
                    return;
                }
                if (obj instanceof org.objectweb.asm.Label) {
                    this.c.remove(size);
                    this.c.add(size, java.lang.Integer.valueOf(a.e(((java.lang.Integer) map.get(obj)).intValue()) - ((java.lang.Integer) list.get(size)).intValue()));
                }
            }
        }

        public d(java.lang.String str, S20.D.d dVar) {
            super();
            this.c = new java.util.ArrayList();
            this.b = str;
            this.d = S20.D.this.y(str);
            this.e = dVar;
        }
    }
}
