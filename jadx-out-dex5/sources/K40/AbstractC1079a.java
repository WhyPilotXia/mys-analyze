package k40;

/* renamed from: k40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1079a implements k40.InterfaceC1081c {
    public final java.lang.String a;
    public final java.lang.String b;
    public final java.lang.String c;

    public AbstractC1079a(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("MIME type may not be null");
        }
        this.a = str;
        int iIndexOf = str.indexOf(47);
        if (iIndexOf != -1) {
            this.b = str.substring(0, iIndexOf);
            this.c = str.substring(iIndexOf + 1);
        } else {
            this.b = str;
            this.c = null;
        }
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String d() {
        return this.a;
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String f() {
        return this.c;
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String getMediaType() {
        return this.b;
    }
}
