package l40;

@Q30.b
/* renamed from: l40.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1109h implements P30.J {
    public static final l40.C1109h a = new l40.C1109h();
    public static final java.lang.String[][] b = {null, new java.lang.String[3], new java.lang.String[8], new java.lang.String[8], new java.lang.String[25], new java.lang.String[8]};

    static {
        b(200, "OK");
        b(P30.A.e, "Created");
        b(P30.A.f, "Accepted");
        b(P30.A.h, "No Content");
        b(301, "Moved Permanently");
        b(302, "Moved Temporarily");
        b(P30.A.p, "Not Modified");
        b(P30.A.s, "Bad Request");
        b(401, "Unauthorized");
        b(403, "Forbidden");
        b(404, "Not Found");
        b(500, "Internal Server Error");
        b(P30.A.Q, "Not Implemented");
        b(P30.A.R, "Bad Gateway");
        b(P30.A.S, "Service Unavailable");
        b(100, "Continue");
        b(307, "Temporary Redirect");
        b(P30.A.x, "Method Not Allowed");
        b(P30.A.B, "Conflict");
        b(P30.A.E, "Precondition Failed");
        b(P30.A.F, "Request Too Long");
        b(P30.A.G, "Request-URI Too Long");
        b(P30.A.H, "Unsupported Media Type");
        b(300, "Multiple Choices");
        b(303, "See Other");
        b(P30.A.q, "Use Proxy");
        b(P30.A.u, "Payment Required");
        b(P30.A.y, "Not Acceptable");
        b(P30.A.z, "Proxy Authentication Required");
        b(P30.A.A, "Request Timeout");
        b(101, "Switching Protocols");
        b(203, "Non Authoritative Information");
        b(P30.A.i, "Reset Content");
        b(P30.A.j, "Partial Content");
        b(504, "Gateway Timeout");
        b(P30.A.U, "Http Version Not Supported");
        b(P30.A.C, "Gone");
        b(P30.A.D, "Length Required");
        b(P30.A.I, "Requested Range Not Satisfiable");
        b(P30.A.J, "Expectation Failed");
        b(102, "Processing");
        b(P30.A.k, "Multi-Status");
        b(P30.A.M, "Unprocessable Entity");
        b(P30.A.K, "Insufficient Space On Resource");
        b(420, "Method Failure");
        b(P30.A.N, "Locked");
        b(P30.A.V, "Insufficient Storage");
        b(P30.A.O, "Failed Dependency");
    }

    public static void b(int i, java.lang.String str) {
        int i2 = i / 100;
        b[i2][i - (i2 * 100)] = str;
    }

    @Override // P30.J
    public java.lang.String a(int i, java.util.Locale locale) {
        if (i < 100 || i >= 600) {
            throw new java.lang.IllegalArgumentException("Unknown category for status code " + i + ".");
        }
        int i2 = i / 100;
        int i3 = i - (i2 * 100);
        java.lang.String[] strArr = b[i2];
        if (strArr.length > i3) {
            return strArr[i3];
        }
        return null;
    }
}
