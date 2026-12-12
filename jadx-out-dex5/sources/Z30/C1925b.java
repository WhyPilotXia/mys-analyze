package z30;

/* renamed from: z30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1925b {
    public final z30.g a;
    public final java.util.List<z30.C1926c> b;
    public final java.util.List<z30.f> c;

    public C1925b(z30.g gVar, java.util.List<z30.C1926c> list, java.util.List<z30.f> list2) {
        this.a = gVar;
        this.b = java.util.Collections.unmodifiableList(list);
        this.c = java.util.Collections.unmodifiableList(list2);
    }

    public void a() throws Z20.h {
        java.util.List<z30.e> listC = c();
        listC.sort(z30.e.c);
        long j = 0;
        for (z30.e eVar : listC) {
            if (eVar.a > j) {
                L30.a.c("\tgap: " + (eVar.a - j));
            }
            if (eVar.a < j) {
                L30.a.c("\toverlap");
            }
            L30.a.c("element, start: " + eVar.a + ", length: " + eVar.b + ", end: " + (eVar.a + eVar.b) + ": " + eVar.b());
            java.lang.String strB = eVar.b();
            if (strB != null) {
                L30.a.c(strB);
            }
            j = eVar.a + eVar.b;
        }
        L30.a.c("end: " + j);
        L30.a.b();
    }

    public z30.f b(F30.C0229a c0229a) throws Z20.h {
        java.util.Iterator<z30.C1926c> it = this.b.iterator();
        while (it.hasNext()) {
            z30.f fVarG = it.next().g(c0229a);
            if (fVarG != null) {
                return fVarG;
            }
        }
        return null;
    }

    public java.util.List<z30.e> c() throws Z20.h {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(this.a);
        for (z30.C1926c c1926c : this.b) {
            arrayList.add(c1926c);
            java.util.Iterator<z30.f> it = c1926c.e.iterator();
            while (it.hasNext()) {
                z30.e eVarR = it.next().r();
                if (eVarR != null) {
                    arrayList.add(eVarR);
                }
            }
            if (c1926c.X()) {
                arrayList.addAll(c1926c.U());
            }
            if (c1926c.V()) {
                arrayList.add(c1926c.K());
            }
        }
        return arrayList;
    }
}
