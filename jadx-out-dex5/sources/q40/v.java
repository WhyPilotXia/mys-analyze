package q40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v {
    public static final q40.v a = new q40.v();

    public P30.InterfaceC0307g a(z40.C1928b c1928b, v40.C1675x c1675x) throws P30.G {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        if (c1675x == null) {
            throw new java.lang.IllegalArgumentException("Parser cursor may not be null");
        }
        P30.E eB = b(c1928b, c1675x);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (!c1675x.a()) {
            arrayList.add(b(c1928b, c1675x));
        }
        return new v40.C1654c(eB.getName(), eB.getValue(), (P30.E[]) arrayList.toArray(new P30.E[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        r5 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final P30.E b(z40.C1928b c1928b, v40.C1675x c1675x) {
        boolean z;
        boolean z2;
        java.lang.String strV;
        char cK;
        int iC = c1675x.c();
        int iC2 = c1675x.c();
        int iD = c1675x.d();
        while (true) {
            z = true;
            if (iC >= iD || (cK = c1928b.k(iC)) == '=') {
                break;
            }
            if (cK == ';') {
                z2 = true;
                break;
            }
            iC++;
        }
        if (iC == iD) {
            strV = c1928b.v(iC2, iD);
            z2 = true;
        } else {
            strV = c1928b.v(iC2, iC);
            iC++;
        }
        if (z2) {
            c1675x.e(iC);
            return new v40.C1665n(strV, null);
        }
        int i = iC;
        while (true) {
            if (i >= iD) {
                z = z2;
                break;
            }
            if (c1928b.k(i) == ';') {
                break;
            }
            i++;
        }
        while (iC < i && y40.C1889e.a(c1928b.k(iC))) {
            iC++;
        }
        int i2 = i;
        while (i2 > iC && y40.C1889e.a(c1928b.k(i2 - 1))) {
            i2--;
        }
        java.lang.String strU = c1928b.u(iC, i2);
        if (z) {
            i++;
        }
        c1675x.e(i);
        return new v40.C1665n(strV, strU);
    }
}
