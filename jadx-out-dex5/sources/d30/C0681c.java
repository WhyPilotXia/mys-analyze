package d30;

/* renamed from: d30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0681c<T> {
    public final java.util.List<d30.C0681c.b<T>> a = new java.util.ArrayList();

    /* renamed from: d30.c$b */
    public static final class b<T> {
        public boolean a;
        public T b;

        public b() {
            this.a = true;
        }
    }

    public final T a(d30.C0680b c0680b) throws d30.C0682d {
        int i = 0;
        d30.C0681c.b<T> bVar = this.a.get(0);
        do {
            T t = bVar.b;
            if (t != null) {
                return t;
            }
            try {
                i = c0680b.c(1) == 0 ? (i << 1) + 1 : (i + 1) << 1;
                if (i >= this.a.size()) {
                    throw new d30.C0682d("Invalid bit pattern");
                }
                bVar = this.a.get(i);
            } catch (java.io.IOException e) {
                throw new d30.C0682d("Error reading stream for huffman tree", e);
            }
        } while (!bVar.a);
        throw new d30.C0682d("Invalid bit pattern");
    }

    public final d30.C0681c.b<T> b(int i) {
        while (i >= this.a.size()) {
            this.a.add(new d30.C0681c.b<>());
        }
        d30.C0681c.b<T> bVar = this.a.get(i);
        bVar.a = false;
        return bVar;
    }

    public final void c(java.lang.String str, T t) throws d30.C0682d {
        d30.C0681c.b<T> bVarB = b(0);
        if (bVarB.b != null) {
            throw new d30.C0682d("Can't add child to a leaf");
        }
        d30.C0681c.b<T> bVarB2 = bVarB;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            i = str.charAt(i2) == '0' ? (i << 1) + 1 : (i + 1) << 1;
            bVarB2 = b(i);
            if (bVarB2.b != null) {
                throw new d30.C0682d("Can't add child to a leaf");
            }
        }
        bVarB2.b = t;
    }
}
