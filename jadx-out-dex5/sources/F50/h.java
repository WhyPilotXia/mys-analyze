package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends java.util.ArrayList<F50.g> {
    public static final long a = 1;

    public h() {
        super(16);
    }

    public static F50.h c(F50.g gVar) {
        F50.h hVar = new F50.h(1);
        hVar.add(gVar);
        return hVar;
    }

    @Override // java.util.AbstractCollection
    public java.lang.String toString() {
        return "EditList" + super.toString();
    }

    public h(int i) {
        super(i);
    }
}
