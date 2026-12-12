package N30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends java.lang.RuntimeException {
    public java.lang.Throwable a;

    public b() {
        this.a = null;
    }

    @Override // java.lang.Throwable
    public java.lang.Throwable getCause() {
        return this.a;
    }

    public b(java.lang.String str) {
        super(str);
        this.a = null;
    }

    public b(java.lang.Throwable th) {
        this(th == null ? null : th.toString(), th);
    }

    public b(java.lang.String str, java.lang.Throwable th) {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(" (Caused by ");
        stringBuffer.append(th);
        stringBuffer.append(")");
        super(stringBuffer.toString());
        this.a = th;
    }
}
