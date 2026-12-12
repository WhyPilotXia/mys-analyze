package I20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends C20.c {
    public static final int g = 4;
    public static final int h = 12;
    public final J20.c a;
    public final java.io.OutputStream b;
    public final byte[] c;
    public boolean d;
    public final java.util.Deque<I20.c.b> e;
    public final java.util.Deque<byte[]> f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[J20.c.b.a.values().length];
            a = iArr;
            try {
                iArr[J20.c.b.a.LITERAL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[J20.c.b.a.BACK_REFERENCE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[J20.c.b.a.EOD.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    public static final class b {
        public final java.util.Deque<byte[]> a = new java.util.LinkedList();
        public int b;
        public int c;
        public boolean d;

        public static int l(int i, int i2) {
            int i3 = 15;
            if (i >= 15) {
                i = 15;
            }
            if (i2 < 4) {
                i3 = 0;
            } else if (i2 < 19) {
                i3 = i2 - 4;
            }
            return (i << 4) | i3;
        }

        public static void r(int i, java.io.OutputStream outputStream) throws java.io.IOException {
            while (i >= 255) {
                outputStream.write(255);
                i -= 255;
            }
            outputStream.write(i);
        }

        public byte[] f(J20.c.e eVar) {
            byte[] bArrCopyOfRange = java.util.Arrays.copyOfRange(eVar.b(), eVar.d(), eVar.d() + eVar.c());
            this.a.add(bArrCopyOfRange);
            return bArrCopyOfRange;
        }

        public final int g() {
            return this.c;
        }

        public boolean h(int i) {
            return i() && i >= 16;
        }

        public boolean i() {
            return this.b > 0;
        }

        public final boolean j() {
            return this.d;
        }

        public int k() {
            return m() + this.c;
        }

        public final int m() {
            java.util.Iterator<byte[]> it = this.a.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += it.next().length;
            }
            return length;
        }

        public final void n(byte[] bArr) {
            this.a.addFirst(bArr);
        }

        public final void o(I20.c.b bVar) {
            java.util.Iterator<byte[]> itDescendingIterator = this.a.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                bVar.n(itDescendingIterator.next());
            }
        }

        public void p(J20.c.a aVar) {
            if (i()) {
                throw new java.lang.IllegalStateException();
            }
            this.b = aVar.c();
            this.c = aVar.b();
        }

        public final I20.c.b q(int i) {
            I20.c.b bVar = new I20.c.b();
            bVar.a.addAll(this.a);
            bVar.b = this.b;
            bVar.c = i;
            return bVar;
        }

        public void s(java.io.OutputStream outputStream) throws java.io.IOException {
            int iM = m();
            outputStream.write(l(iM, this.c));
            if (iM >= 15) {
                r(iM - 15, outputStream);
            }
            java.util.Iterator<byte[]> it = this.a.iterator();
            while (it.hasNext()) {
                outputStream.write(it.next());
            }
            if (i()) {
                Y20.f.i(outputStream, this.b, 2);
                int i = this.c;
                if (i - 4 >= 15) {
                    r(i - 19, outputStream);
                }
            }
            this.d = true;
        }
    }

    public c(java.io.OutputStream outputStream) throws java.io.IOException {
        this(outputStream, g().a());
    }

    public static J20.d.b g() {
        return J20.d.b(65536).j(4).f(65535).i(65535).g(65535);
    }

    public final void B() {
        java.util.LinkedList linkedList = new java.util.LinkedList();
        java.util.LinkedList linkedList2 = new java.util.LinkedList();
        java.util.Iterator<I20.c.b> itDescendingIterator = this.e.descendingIterator();
        int i = 0;
        while (itDescendingIterator.hasNext()) {
            I20.c.b next = itDescendingIterator.next();
            if (next.j()) {
                break;
            }
            int iK = next.k();
            linkedList2.addFirst(java.lang.Integer.valueOf(iK));
            linkedList.addFirst(next);
            i += iK;
            if (i >= 12) {
                break;
            }
        }
        java.util.Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            this.e.remove((I20.c.b) it.next());
        }
        int size = linkedList.size();
        int iIntValue = 0;
        for (int i2 = 1; i2 < size; i2++) {
            iIntValue += ((java.lang.Integer) linkedList2.get(i2)).intValue();
        }
        I20.c.b bVar = new I20.c.b();
        if (iIntValue > 0) {
            bVar.n(j(iIntValue, iIntValue));
        }
        I20.c.b bVar2 = (I20.c.b) linkedList.get(0);
        int i3 = 12 - iIntValue;
        int iG = bVar2.i() ? bVar2.g() : 0;
        if (!bVar2.i() || iG < 16 - iIntValue) {
            if (bVar2.i()) {
                bVar.n(j(iIntValue + iG, iG));
            }
            bVar2.o(bVar);
        } else {
            bVar.n(j(iIntValue + i3, i3));
            this.e.add(bVar2.q(iG - i3));
        }
        this.e.add(bVar);
    }

    public final I20.c.b P(int i) throws java.io.IOException {
        R(i);
        I20.c.b bVarPeekLast = this.e.peekLast();
        if (bVarPeekLast != null && !bVarPeekLast.i()) {
            return bVarPeekLast;
        }
        I20.c.b bVar = new I20.c.b();
        this.e.addLast(bVar);
        return bVar;
    }

    public final void Q() throws java.io.IOException {
        B();
        for (I20.c.b bVar : this.e) {
            if (!bVar.j()) {
                bVar.s(this.b);
            }
        }
        this.e.clear();
    }

    public final void R(int i) throws java.io.IOException {
        java.util.Iterator<I20.c.b> itDescendingIterator = this.e.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            I20.c.b next = itDescendingIterator.next();
            if (next.j()) {
                break;
            } else {
                i += next.k();
            }
        }
        for (I20.c.b bVar : this.e) {
            if (!bVar.j()) {
                i -= bVar.k();
                if (!bVar.h(i)) {
                    return;
                } else {
                    bVar.s(this.b);
                }
            }
        }
    }

    public final void b(J20.c.a aVar) throws java.io.IOException {
        P(aVar.b()).p(aVar);
        x(aVar);
        e();
    }

    public final void c(J20.c.e eVar) throws java.io.IOException {
        z(P(eVar.c()).f(eVar));
        e();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            r();
        } finally {
            this.b.close();
        }
    }

    public final void d() {
        java.util.Iterator<byte[]> it = this.f.iterator();
        int i = 0;
        int length = 0;
        while (it.hasNext()) {
            i++;
            length += it.next().length;
            if (length >= 65536) {
                break;
            }
        }
        int size = this.f.size();
        while (i < size) {
            this.f.removeLast();
            i++;
        }
    }

    public final void e() {
        d();
        f();
    }

    public final void f() {
        java.util.Iterator<I20.c.b> itDescendingIterator = this.e.descendingIterator();
        int i = 0;
        int iK = 0;
        while (itDescendingIterator.hasNext()) {
            i++;
            iK += itDescendingIterator.next().k();
            if (iK >= 65536) {
                break;
            }
        }
        int size = this.e.size();
        while (i < size && this.e.peekFirst().j()) {
            this.e.removeFirst();
            i++;
        }
    }

    public final byte[] j(int i, int i2) {
        byte[] bArr = new byte[i2];
        if (i == 1) {
            byte[] bArrPeekFirst = this.f.peekFirst();
            byte b2 = bArrPeekFirst[bArrPeekFirst.length - 1];
            if (b2 != 0) {
                java.util.Arrays.fill(bArr, b2);
            }
        } else {
            o(bArr, i, i2);
        }
        return bArr;
    }

    public final void o(byte[] bArr, int i, int i2) {
        int length;
        int iMin;
        byte[] next;
        int i3 = i;
        int i4 = 0;
        while (i2 > 0) {
            if (i3 > 0) {
                java.util.Iterator<byte[]> it = this.f.iterator();
                int length2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.length + length2 >= i3) {
                        break;
                    } else {
                        length2 += next.length;
                    }
                }
                if (next == null) {
                    throw new java.lang.IllegalStateException("Failed to find a block containing offset " + i);
                }
                length = (length2 + next.length) - i3;
                iMin = java.lang.Math.min(i2, next.length - length);
            } else {
                length = -i3;
                iMin = java.lang.Math.min(i2, i4 + i3);
                next = bArr;
            }
            java.lang.System.arraycopy(next, length, bArr, i4, iMin);
            i3 -= iMin;
            i2 -= iMin;
            i4 += iMin;
        }
    }

    public void r() throws java.io.IOException {
        if (this.d) {
            return;
        }
        this.a.f();
        this.d = true;
    }

    public final /* synthetic */ void s(J20.c.b bVar) throws java.io.IOException {
        int i = I20.c.a.a[bVar.a().ordinal()];
        if (i == 1) {
            c((J20.c.e) bVar);
        } else if (i == 2) {
            b((J20.c.a) bVar);
        } else {
            if (i != 3) {
                return;
            }
            Q();
        }
    }

    public void w(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            byte[] bArrCopyOfRange = java.util.Arrays.copyOfRange(bArr, i, i2 + i);
            this.a.o(bArrCopyOfRange);
            z(bArrCopyOfRange);
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        byte[] bArr = this.c;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    public final void x(J20.c.a aVar) {
        this.f.addFirst(j(aVar.c(), aVar.b()));
    }

    public final void z(byte[] bArr) {
        this.f.addFirst(bArr);
    }

    public c(java.io.OutputStream outputStream, J20.d dVar) throws java.io.IOException {
        this.c = new byte[1];
        this.e = new java.util.LinkedList();
        this.f = new java.util.LinkedList();
        this.b = outputStream;
        this.a = new J20.c(dVar, new J20.c.InterfaceC0036c() { // from class: I20.b
            @Override // J20.c.InterfaceC0036c
            public final void a(J20.c.b bVar) throws java.io.IOException {
                this.a.s(bVar);
            }
        });
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.a.d(bArr, i, i2);
    }
}
