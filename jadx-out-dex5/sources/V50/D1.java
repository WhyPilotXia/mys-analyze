package v50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D1 extends org.chromium.net.Z {
    public static final /* synthetic */ boolean n = false;
    public final int l;
    public final int m;

    public D1(java.lang.String message, int errorCode, int cronetInternalErrorCode) {
        super(message, null);
        this.l = errorCode;
        this.m = cronetInternalErrorCode;
    }

    @Override // org.chromium.net.Z
    public int a() {
        return this.m;
    }

    @Override // org.chromium.net.Z
    public int b() {
        return this.l;
    }

    @Override // org.chromium.net.Z
    public boolean c() {
        int i = this.l;
        return i == 3 || i == 4 || i == 5 || i == 6 || i == 8;
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(super.getMessage());
        sb.append(", ErrorCode=");
        sb.append(this.l);
        if (this.m != 0) {
            sb.append(", InternalErrorCode=");
            sb.append(this.m);
        }
        sb.append(", Retryable=");
        sb.append(c());
        return sb.toString();
    }
}
