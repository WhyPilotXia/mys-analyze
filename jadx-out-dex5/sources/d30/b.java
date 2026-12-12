package D30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends D30.a {
    public final boolean f;

    public b(int i, int[] iArr, int i2, int i3, int i4, boolean z) {
        super(i, iArr, i2, i3, i4);
        this.f = z;
    }

    @Override // D30.a
    public void b(b30.j jVar, int[] iArr, int i, int i2) throws Z20.h, java.io.IOException {
        int i3 = iArr[0];
        if (this.f) {
            i3 = 255 - i3;
        }
        jVar.j(i, i2, i3 | (i3 << 16) | (-16777216) | (i3 << 8));
    }
}
