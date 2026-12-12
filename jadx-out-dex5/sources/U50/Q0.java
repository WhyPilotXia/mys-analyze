package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Q0 {
    public static final int b = 5;
    public static final int c = 11;
    public volatile U50.Q0.a a = new U50.Q0.a(5);

    public static class a {
        public static final int d = 8;
        public final java.util.concurrent.atomic.AtomicReferenceArray<e60.M> a;
        public final int b;
        public final int c;

        public a(int i) {
            this.a = new java.util.concurrent.atomic.AtomicReferenceArray<>(1 << i);
            this.b = 32 - i;
            this.c = i;
        }

        public boolean a(e60.AbstractC0782b abstractC0782b) {
            int iC = c(abstractC0782b);
            int i = 0;
            while (i < 8) {
                e60.M m = this.a.get(iC);
                if (m == null) {
                    if (com.google.common.util.concurrent.F.a(this.a, iC, (java.lang.Object) null, abstractC0782b.e())) {
                        return true;
                    }
                } else {
                    if (e60.AbstractC0782b.C(m, abstractC0782b)) {
                        return true;
                    }
                    iC++;
                    if (iC == this.a.length()) {
                        iC = 0;
                    }
                    i++;
                }
            }
            return false;
        }

        public boolean b(e60.AbstractC0782b abstractC0782b) {
            e60.M m;
            int iC = c(abstractC0782b);
            for (int i = 0; i < 8 && (m = this.a.get(iC)) != null; i++) {
                if (e60.AbstractC0782b.C(m, abstractC0782b)) {
                    return true;
                }
                iC++;
                if (iC == this.a.length()) {
                    iC = 0;
                }
            }
            return false;
        }

        public final int c(e60.AbstractC0782b abstractC0782b) {
            return abstractC0782b.hashCode() >>> this.b;
        }
    }

    public void a(e60.AbstractC0782b abstractC0782b) {
        U50.Q0.a aVar = this.a;
        if (aVar.a(abstractC0782b)) {
            return;
        }
        U50.Q0.a aVar2 = new U50.Q0.a(java.lang.Math.min(aVar.c + 1, 11));
        aVar2.a(abstractC0782b);
        this.a = aVar2;
    }

    public void b() {
        this.a = new U50.Q0.a(5);
    }

    public boolean c(e60.AbstractC0782b abstractC0782b) {
        return this.a.b(abstractC0782b);
    }

    public void d(e60.AbstractC0782b abstractC0782b) {
        if (c(abstractC0782b)) {
            b();
        }
    }
}
