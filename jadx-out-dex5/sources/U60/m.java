package u60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m {
    public final u60.l[] a;

    public m(u60.l[] lVarArr) {
        if (lVarArr.length > 32) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().qc, 32, java.lang.Integer.valueOf(lVarArr.length)));
        }
        u60.l[] lVarArr2 = new u60.l[lVarArr.length];
        this.a = lVarArr2;
        java.lang.System.arraycopy(lVarArr, 0, lVarArr2, 0, lVarArr.length);
    }

    public int a(t60.C1601g c1601g) throws java.io.IOException {
        int i = 0;
        int i2 = 0;
        while (true) {
            u60.l[] lVarArr = this.a;
            if (i >= lVarArr.length) {
                return i2;
            }
            u60.l lVar = lVarArr[i];
            if (lVar != null) {
                try {
                    if (lVar.b(c1601g)) {
                        i2 |= 1 << i;
                    }
                } catch (H50.K unused) {
                    this.a[i] = null;
                }
            }
            i++;
        }
    }
}
