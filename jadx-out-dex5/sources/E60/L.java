package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class L {
    public abstract void a();

    public void b() throws java.io.IOException {
    }

    public boolean c() {
        return true;
    }

    public boolean d(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        try {
            e60.V vG = g();
            try {
                boolean zB = vG.B(abstractC0782b);
                vG.close();
                return zB;
            } catch (java.lang.Throwable th) {
                if (vG != null) {
                    vG.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public e60.L e() {
        return this;
    }

    public abstract e60.T f();

    public abstract e60.V g();

    public e60.U h(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return i(abstractC0782b, -1);
    }

    public e60.U i(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
        try {
            e60.V vG = g();
            try {
                e60.U uX = vG.X(abstractC0782b, i);
                vG.close();
                return uX;
            } catch (java.lang.Throwable th) {
                if (vG != null) {
                    vG.close();
                }
                throw th;
            }
        } finally {
        }
    }
}
