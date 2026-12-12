package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n implements java.util.Enumeration {
    public final /* synthetic */ java.util.Enumeration a;
    public final /* synthetic */ O30.o b;

    public n(O30.o oVar, java.util.Enumeration enumeration) {
        this.b = oVar;
        this.a = enumeration;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public java.lang.Object nextElement() {
        return ((O30.o.b) this.a.nextElement()).b();
    }
}
