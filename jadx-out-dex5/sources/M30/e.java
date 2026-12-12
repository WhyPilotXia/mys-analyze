package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public final M30.d a;
    public final M30.d b;
    public final M30.a c;
    public final int d;

    public e(M30.d dVar, M30.d dVar2, M30.a aVar, int i) {
        this.a = dVar;
        this.b = dVar2;
        this.c = aVar;
        this.d = i;
    }

    public M30.d a(int i) {
        return this.c.argbComponent(i) <= this.d ? this.a : this.b;
    }
}
