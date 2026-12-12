package A40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h {
    public int a;
    public int[] b;
    public int[] c;

    public static void a(A40.h hVar, A40.a aVar) {
        int length = hVar.c.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            hVar.c[i2] = i;
            A40.e.n(hVar.a, hVar.b, i, aVar);
            i += A40.g.a;
        }
    }

    public static void b(A40.h hVar, int i, int i2) {
        hVar.a = i;
        hVar.b = new int[i2 * A40.g.a];
        hVar.c = new int[i2];
    }
}
