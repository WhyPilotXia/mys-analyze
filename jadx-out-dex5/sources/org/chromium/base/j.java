package org.chromium.base;

@Lw.m
@javax.annotation.concurrent.NotThreadSafe
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j<E> implements java.lang.Iterable<E> {
    public static final /* synthetic */ boolean g = false;
    public int c;
    public int d;
    public boolean e;
    public final java.util.List<E> a = new java.util.ArrayList();
    public boolean f = true;
    public final org.chromium.base.ThreadUtils.a b = new org.chromium.base.ThreadUtils.a();

    public class a implements org.chromium.base.j.b<E> {
        public int a;
        public int b;
        public boolean c;

        public final void a() {
            if (this.c) {
                return;
            }
            this.c = true;
            org.chromium.base.j.this.p();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            org.chromium.base.j.this.l();
            int i = this.b;
            while (i < this.a && org.chromium.base.j.this.r(i) == null) {
                i++;
            }
            if (i < this.a) {
                return true;
            }
            a();
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            org.chromium.base.j.this.l();
            while (true) {
                int i = this.b;
                if (i >= this.a || org.chromium.base.j.this.r(i) != null) {
                    break;
                }
                this.b++;
            }
            int i2 = this.b;
            if (i2 >= this.a) {
                a();
                throw new java.util.NoSuchElementException();
            }
            org.chromium.base.j jVar = org.chromium.base.j.this;
            this.b = i2 + 1;
            return (E) jVar.r(i2);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // org.chromium.base.j.b
        public void rewind() {
            org.chromium.base.j.this.l();
            a();
            org.chromium.base.j.this.u();
            this.a = org.chromium.base.j.this.m();
            this.c = false;
            this.b = 0;
        }

        public a() {
            org.chromium.base.j.this.u();
            this.a = org.chromium.base.j.this.m();
        }
    }

    public interface b<E> extends java.util.Iterator<E> {
        void rewind();
    }

    public void clear() {
        l();
        this.d = 0;
        if (this.c == 0) {
            this.a.clear();
            return;
        }
        int size = this.a.size();
        this.e |= size != 0;
        for (int i = 0; i < size; i++) {
            this.a.set(i, null);
        }
    }

    public boolean isEmpty() {
        l();
        return this.d == 0;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<E> iterator() {
        l();
        return new org.chromium.base.j.a();
    }

    public boolean k(E obs) {
        l();
        if (obs == null || this.a.contains(obs)) {
            return false;
        }
        this.a.add(obs);
        this.d++;
        return true;
    }

    public final void l() {
        if (this.f) {
            try {
                this.b.b();
            } catch (java.lang.AssertionError e) {
                throw new java.lang.AssertionError("ObserverList is not thread-safe; Observers MUST be added, removed and will be notified on the thread that created the ObserverList.", e);
            }
        }
    }

    public final int m() {
        return this.a.size();
    }

    public final void n() {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (this.a.get(size) == null) {
                this.a.remove(size);
            }
        }
    }

    public final void p() {
        int i = this.c - 1;
        this.c = i;
        if (i <= 0 && this.e) {
            this.e = false;
            n();
        }
    }

    public void q() {
        this.f = false;
    }

    public final E r(int index) {
        return this.a.get(index);
    }

    public int size() {
        l();
        return this.d;
    }

    public boolean t(E obs) {
        l();
        return this.a.contains(obs);
    }

    public final void u() {
        this.c++;
    }

    public boolean v(E obs) {
        int iIndexOf;
        l();
        if (obs == null || (iIndexOf = this.a.indexOf(obs)) == -1) {
            return false;
        }
        if (this.c == 0) {
            this.a.remove(iIndexOf);
        } else {
            this.e = true;
            this.a.set(iIndexOf, null);
        }
        this.d--;
        return true;
    }

    public org.chromium.base.j.b<E> w() {
        l();
        return new org.chromium.base.j.a();
    }
}
