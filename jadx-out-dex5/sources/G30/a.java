package G30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public final int[] a;
    public final G30.j b;
    public final G30.k[] c;

    public a(z30.e.a[] aVarArr, int[] iArr, G30.j jVar) {
        this.a = iArr;
        this.b = jVar;
        this.c = new G30.k[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            this.c[i] = new G30.k.a("TIFF image data", aVarArr[i].d());
        }
    }
}
