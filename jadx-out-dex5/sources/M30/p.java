package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p implements M30.n {
    public final int a;
    public final java.util.List<M30.f> b;
    public final M30.f[] c;

    public p(java.util.List<M30.f> list, int i) {
        this.b = list == null ? java.util.Collections.emptyList() : java.util.Collections.unmodifiableList(list);
        this.a = i;
        this.c = new M30.f[1 << (i * 3)];
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            M30.f fVar = list.get(i2);
            fVar.g(i2);
            for (int i3 = fVar.a[0]; i3 <= fVar.b[0]; i3++) {
                for (int i4 = fVar.a[1]; i4 <= fVar.b[1]; i4++) {
                    for (int i5 = fVar.a[2]; i5 <= fVar.b[2]; i5++) {
                        this.c[(i3 << (i * 2)) | (i4 << i) | i5] = fVar;
                    }
                }
            }
        }
    }

    @Override // M30.n
    public int a(int i) throws Z20.i {
        int i2 = this.a;
        int i3 = (1 << i2) - 1;
        return this.c[((i >> (8 - i2)) & i3) | ((i >> (24 - (i2 * 3))) & (i3 << (i2 << 1))) | ((i >> (16 - (i2 * 2))) & (i3 << i2))].e();
    }

    @Override // M30.n
    public int getEntry(int i) {
        return this.b.get(i).f;
    }

    @Override // M30.n
    public int length() {
        return this.b.size();
    }
}
