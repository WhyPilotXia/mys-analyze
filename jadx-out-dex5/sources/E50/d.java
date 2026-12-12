package E50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public E50.d a;
    public int b;
    public int c;
    public int d;

    public d(int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public E50.d a(int i) {
        return new E50.d(this.b, i, this.d);
    }

    public E50.d b() {
        E50.d dVar = new E50.d(this.b, this.c, this.d);
        E50.d dVar2 = this.a;
        E50.d dVar3 = dVar;
        while (dVar2 != null) {
            E50.d dVar4 = new E50.d(dVar2.b, dVar2.c, dVar2.d);
            dVar3.a = dVar4;
            dVar2 = dVar2.a;
            dVar3 = dVar4;
        }
        return dVar;
    }

    public void c(int i) {
        this.b += i;
        this.c += i;
        this.d -= i;
    }

    public E50.d d(int i, int i2) {
        return new E50.d(this.b, i, i2);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        E50.d dVar = this;
        do {
            if (dVar != this) {
                sb.append(v40.C1658g.c);
            }
            sb.append(dVar.b);
            sb.append(Y30.f.h);
            sb.append(dVar.b + dVar.d);
            dVar = dVar.a;
        } while (dVar != null);
        return sb.toString();
    }
}
