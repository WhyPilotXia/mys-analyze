package O50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends O50.c {
    public final java.util.regex.Pattern g;

    public g(java.lang.String str, java.lang.Character ch, boolean z) throws H50.r {
        super(str, ch, z, false);
        this.g = O50.e.c(this.f);
    }

    @Override // O50.c, N50.b
    public boolean a(java.lang.String str, int i, int i2) {
        return this.g.matcher(str.substring(i, i2)).matches();
    }
}
