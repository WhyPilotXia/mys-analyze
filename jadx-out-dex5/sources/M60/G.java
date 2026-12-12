package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class G<E extends m60.F> extends m60.K<E> {
    public m60.O e;

    @Override // m60.K, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        super.clear();
        this.e = null;
    }

    public void h(n60.k kVar, m60.H h) throws java.io.IOException {
        i(kVar, h, 0, size());
    }

    public void i(n60.k kVar, m60.H h, int i, int i2) throws java.io.IOException {
        int i3;
        m60.O oA = h.a();
        int iMin = java.lang.Math.min(i2, size());
        while (i < iMin) {
            m60.K.a aVar = this.a;
            int i4 = i;
            while (true) {
                int i5 = aVar.b;
                if (i5 <= 0) {
                    break;
                }
                int i6 = i4 >> i5;
                i4 -= i6 << i5;
                aVar = (m60.K.a) aVar.a[i6];
            }
            while (true) {
                i3 = i + 1;
                if (i >= iMin || i4 >= 256) {
                    break;
                }
                int i7 = i4 + 1;
                m60.F f = (m60.F) aVar.a[i4];
                if (kVar.b(oA, f)) {
                    f.Q0(h);
                } else {
                    f.b1(h);
                }
                i = i3;
                i4 = i7;
            }
            i = i3;
        }
    }

    public void k(m60.H h) {
        l(h, 0, size());
    }

    public void l(m60.H h, int i, int i2) {
        try {
            i(n60.k.b, h, i, i2);
        } catch (java.io.IOException unused) {
        }
    }

    public void m(int i, E e) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n(int i) throws java.io.IOException {
        m60.O o = this.e;
        if (o == null || this.b > i) {
            return;
        }
        m60.F fY2 = o.y2();
        if (fY2 == null) {
            this.e = null;
            return;
        }
        m(this.b, fY2);
        add(fY2);
        while (true) {
            int i2 = this.b;
            if (i2 > i) {
                return;
            }
            m60.K.a aVar = this.a;
            while (true) {
                int i3 = aVar.b;
                if ((i2 >> i3) < 256) {
                    break;
                }
                aVar = new m60.K.a(i3 + 8);
                aVar.a[0] = this.a;
                this.a = aVar;
            }
            while (true) {
                int i4 = aVar.b;
                if (i4 <= 0) {
                    break;
                }
                int i5 = i2 >> i4;
                i2 -= i5 << i4;
                java.lang.Object[] objArr = aVar.a;
                if (objArr[i5] == null) {
                    objArr[i5] = new m60.K.a(i4 - 8);
                }
                aVar = (m60.K.a) aVar.a[i5];
            }
            java.lang.Object[] objArr2 = aVar.a;
            while (this.b <= i && i2 < 256) {
                m60.F fY22 = this.e.y2();
                if (fY22 == null) {
                    this.e = null;
                    return;
                }
                int i6 = this.b;
                this.b = i6 + 1;
                m(i6, fY22);
                objArr2[i2] = fY22;
                i2++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p(m60.F f, int i) throws java.io.IOException {
        m60.O o = this.e;
        if (o == null || f == null) {
            return;
        }
        if (i > 0 && this.b > i) {
            return;
        }
        m60.F fY2 = o.y2();
        if (fY2 == null) {
            this.e = null;
            return;
        }
        m(this.b, fY2);
        add(fY2);
        while (true) {
            if ((i != 0 && this.b > i) || fY2.w(f)) {
                return;
            }
            int i2 = this.b;
            m60.K.a aVar = this.a;
            while (true) {
                int i3 = aVar.b;
                if ((i2 >> i3) < 256) {
                    break;
                }
                aVar = new m60.K.a(i3 + 8);
                aVar.a[0] = this.a;
                this.a = aVar;
            }
            while (true) {
                int i4 = aVar.b;
                if (i4 <= 0) {
                    break;
                }
                int i5 = i2 >> i4;
                i2 -= i5 << i4;
                java.lang.Object[] objArr = aVar.a;
                if (objArr[i5] == null) {
                    objArr[i5] = new m60.K.a(i4 - 8);
                }
                aVar = (m60.K.a) aVar.a[i5];
            }
            java.lang.Object[] objArr2 = aVar.a;
            while (true) {
                if ((i == 0 || this.b <= i) && i2 < 256 && !fY2.w(f)) {
                    fY2 = this.e.y2();
                    if (fY2 == null) {
                        this.e = null;
                        return;
                    }
                    int i6 = this.b;
                    this.b = i6 + 1;
                    m(i6, fY2);
                    objArr2[i2] = fY2;
                    i2++;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        r6 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int q(m60.H h, int i) {
        while (i < size()) {
            m60.K.a aVar = this.a;
            int i2 = i;
            while (true) {
                int i3 = aVar.b;
                if (i3 <= 0) {
                    break;
                }
                int i4 = i2 >> i3;
                i2 -= i4 << i3;
                aVar = (m60.K.a) aVar.a[i4];
            }
            while (true) {
                int i5 = i + 1;
                if (i >= size() || i2 >= 256) {
                    break;
                }
                int i6 = i2 + 1;
                if (((m60.F) aVar.a[i2]).W0(h)) {
                    return i5;
                }
                i = i5;
                i2 = i6;
            }
        }
        return -1;
    }

    public boolean r() {
        return this.e != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        r6 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int t(m60.H h, int i) {
        int iMin = java.lang.Math.min(i, size() - 1);
        while (iMin >= 0) {
            m60.K.a aVar = this.a;
            int i2 = iMin;
            while (true) {
                int i3 = aVar.b;
                if (i3 <= 0) {
                    break;
                }
                int i4 = i2 >> i3;
                i2 -= i4 << i3;
                aVar = (m60.K.a) aVar.a[i4];
            }
            while (true) {
                int i5 = iMin - 1;
                if (iMin < 0 || i2 < 0) {
                    break;
                }
                int i6 = i2 - 1;
                if (((m60.F) aVar.a[i2]).W0(h)) {
                    return i5;
                }
                iMin = i5;
                i2 = i6;
            }
        }
        return -1;
    }

    public void u(m60.O o) {
        this.e = o;
    }
}
