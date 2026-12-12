package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class x<S extends F50.t> extends F50.t {
    public final S a;
    public final int b;
    public final int c;

    public x(S s, int i, int i2) {
        this.a = s;
        this.b = i;
        this.c = i2 - i;
    }

    public static <S extends F50.t> F50.x<S> b(S s, F50.g gVar) {
        return new F50.x<>(s, gVar.a, gVar.b);
    }

    public static <S extends F50.t> F50.x<S> c(S s, F50.g gVar) {
        return new F50.x<>(s, gVar.c, gVar.d);
    }

    public static <S extends F50.t> F50.h d(F50.h hVar, F50.x<S> xVar, F50.x<S> xVar2) {
        java.util.Iterator<F50.g> it = hVar.iterator();
        while (it.hasNext()) {
            e(it.next(), xVar, xVar2);
        }
        return hVar;
    }

    public static <S extends F50.t> void e(F50.g gVar, F50.x<S> xVar, F50.x<S> xVar2) {
        int i = gVar.a;
        int i2 = xVar.b;
        gVar.a = i + i2;
        gVar.b += i2;
        int i3 = gVar.c;
        int i4 = xVar2.b;
        gVar.c = i3 + i4;
        gVar.d += i4;
    }

    @Override // F50.t
    public int a() {
        return this.c;
    }
}
