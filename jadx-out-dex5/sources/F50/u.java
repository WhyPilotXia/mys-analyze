package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class u<S extends F50.t> {
    public abstract boolean a(S s, int i, S s2, int i2);

    public abstract int b(S s, int i);

    public F50.g c(S s, S s2, F50.g gVar) {
        int i;
        while (true) {
            int i2 = gVar.a;
            if (i2 >= gVar.b || (i = gVar.c) >= gVar.d || !a(s, i2, s2, i)) {
                break;
            }
            gVar.a++;
            gVar.c++;
        }
        while (true) {
            int i3 = gVar.a;
            int i4 = gVar.b;
            if (i3 >= i4) {
                break;
            }
            int i5 = gVar.c;
            int i6 = gVar.d;
            if (i5 >= i6 || !a(s, i4 - 1, s2, i6 - 1)) {
                break;
            }
            gVar.b--;
            gVar.d--;
        }
        return gVar;
    }
}
