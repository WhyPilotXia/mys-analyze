package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m implements N30.a, java.io.Serializable {
    public static final java.lang.String d = "org.apache.commons.logging.simplelog.";
    public static final java.util.Properties e;
    public static final java.lang.String f = "yyyy/MM/dd HH:mm:ss:SSS zzz";
    public static boolean g = false;
    public static boolean h = false;
    public static boolean i = false;
    public static java.lang.String j = null;
    public static java.text.DateFormat k = null;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 4;
    public static final int p = 5;
    public static final int q = 6;
    public static final int r = 0;
    public static final int s = 7;
    public static /* synthetic */ java.lang.Class t;
    public static /* synthetic */ java.lang.Class u;
    public java.lang.String a;
    public int b;
    public java.lang.String c = null;

    static {
        java.util.Properties properties = new java.util.Properties();
        e = properties;
        g = false;
        h = true;
        i = false;
        j = f;
        k = null;
        java.io.InputStream inputStreamW = w("simplelog.properties");
        if (inputStreamW != null) {
            try {
                properties.load(inputStreamW);
                inputStreamW.close();
            } catch (java.io.IOException unused) {
            }
        }
        g = t("org.apache.commons.logging.simplelog.showlogname", g);
        h = t("org.apache.commons.logging.simplelog.showShortLogname", h);
        boolean zT = t("org.apache.commons.logging.simplelog.showdatetime", i);
        i = zT;
        if (zT) {
            j = y("org.apache.commons.logging.simplelog.dateTimeFormat", j);
            try {
                k = new java.text.SimpleDateFormat(j);
            } catch (java.lang.IllegalArgumentException unused2) {
                j = f;
                k = new java.text.SimpleDateFormat(j);
            }
        }
    }

    public m(java.lang.String str) {
        this.a = str;
        B(3);
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("org.apache.commons.logging.simplelog.log.");
        stringBuffer.append(this.a);
        java.lang.String strX = x(stringBuffer.toString());
        int iLastIndexOf = java.lang.String.valueOf(str).lastIndexOf(".");
        while (strX == null && iLastIndexOf > -1) {
            str = str.substring(0, iLastIndexOf);
            java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
            stringBuffer2.append("org.apache.commons.logging.simplelog.log.");
            stringBuffer2.append(str);
            strX = x(stringBuffer2.toString());
            iLastIndexOf = java.lang.String.valueOf(str).lastIndexOf(".");
        }
        strX = strX == null ? x("org.apache.commons.logging.simplelog.defaultlog") : strX;
        if ("all".equalsIgnoreCase(strX)) {
            B(0);
            return;
        }
        if ("trace".equalsIgnoreCase(strX)) {
            B(1);
            return;
        }
        if ("debug".equalsIgnoreCase(strX)) {
            B(2);
            return;
        }
        if ("info".equalsIgnoreCase(strX)) {
            B(3);
            return;
        }
        if ("warn".equalsIgnoreCase(strX)) {
            B(4);
            return;
        }
        if ("error".equalsIgnoreCase(strX)) {
            B(5);
        } else if ("fatal".equalsIgnoreCase(strX)) {
            B(6);
        } else if (org.eclipse.jgit.transport.C1336h1.O.equalsIgnoreCase(strX)) {
            B(7);
        }
    }

    public static /* synthetic */ java.lang.Class d(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.ClassNotFoundException e2) {
            throw new java.lang.NoClassDefFoundError(e2.getMessage());
        }
    }

    public static boolean t(java.lang.String str, boolean z) {
        java.lang.String strX = x(str);
        return strX == null ? z : "true".equalsIgnoreCase(strX);
    }

    public static java.lang.ClassLoader u() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        java.lang.ClassLoader classLoader = null;
        try {
            java.lang.Class clsD = t;
            if (clsD == null) {
                clsD = d("java.lang.Thread");
                t = clsD;
            }
            try {
                classLoader = (java.lang.ClassLoader) clsD.getMethod("getContextClassLoader", null).invoke(java.lang.Thread.currentThread(), null);
            } catch (java.lang.reflect.InvocationTargetException e2) {
                if (!(e2.getTargetException() instanceof java.lang.SecurityException)) {
                    throw new N30.b("Unexpected InvocationTargetException", e2.getTargetException());
                }
            }
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException unused) {
        }
        if (classLoader != null) {
            return classLoader;
        }
        java.lang.Class clsD2 = u;
        if (clsD2 == null) {
            clsD2 = d(O30.h.F);
            u = clsD2;
        }
        return clsD2.getClassLoader();
    }

    public static java.io.InputStream w(java.lang.String str) {
        return (java.io.InputStream) java.security.AccessController.doPrivileged(new O30.l(str));
    }

    public static java.lang.String x(java.lang.String str) {
        java.lang.String property;
        try {
            property = java.lang.System.getProperty(str);
        } catch (java.lang.SecurityException unused) {
            property = null;
        }
        return property == null ? e.getProperty(str) : property;
    }

    public static java.lang.String y(java.lang.String str, java.lang.String str2) {
        java.lang.String strX = x(str);
        return strX == null ? str2 : strX;
    }

    public void A(int i2, java.lang.Object obj, java.lang.Throwable th) {
        java.lang.String str;
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        if (i) {
            java.util.Date date = new java.util.Date();
            synchronized (k) {
                str = k.format(date);
            }
            stringBuffer.append(str);
            stringBuffer.append(org.eclipse.jgit.transport.M.c);
        }
        switch (i2) {
            case 1:
                stringBuffer.append("[TRACE] ");
                break;
            case 2:
                stringBuffer.append("[DEBUG] ");
                break;
            case 3:
                stringBuffer.append("[INFO] ");
                break;
            case 4:
                stringBuffer.append("[WARN] ");
                break;
            case 5:
                stringBuffer.append("[ERROR] ");
                break;
            case 6:
                stringBuffer.append("[FATAL] ");
                break;
        }
        if (h) {
            if (this.c == null) {
                java.lang.String str2 = this.a;
                java.lang.String strSubstring = str2.substring(str2.lastIndexOf(".") + 1);
                this.c = strSubstring;
                this.c = strSubstring.substring(strSubstring.lastIndexOf(K50.c.r) + 1);
            }
            stringBuffer.append(java.lang.String.valueOf(this.c));
            stringBuffer.append(" - ");
        } else if (g) {
            stringBuffer.append(java.lang.String.valueOf(this.a));
            stringBuffer.append(" - ");
        }
        stringBuffer.append(java.lang.String.valueOf(obj));
        if (th != null) {
            stringBuffer.append(" <");
            stringBuffer.append(th.toString());
            stringBuffer.append(">");
            java.io.StringWriter stringWriter = new java.io.StringWriter(1024);
            java.io.PrintWriter printWriter = new java.io.PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            printWriter.close();
            stringBuffer.append(stringWriter.toString());
        }
        C(stringBuffer);
    }

    public void B(int i2) {
        this.b = i2;
    }

    public void C(java.lang.StringBuffer stringBuffer) {
        java.lang.System.err.println(stringBuffer.toString());
    }

    @Override // N30.a
    public final boolean a() {
        return z(3);
    }

    @Override // N30.a
    public final boolean c() {
        return z(5);
    }

    @Override // N30.a
    public final boolean e() {
        return z(4);
    }

    @Override // N30.a
    public final void error(java.lang.Object obj) {
        if (z(5)) {
            A(5, obj, null);
        }
    }

    @Override // N30.a
    public final boolean f() {
        return z(2);
    }

    @Override // N30.a
    public final boolean g() {
        return z(1);
    }

    @Override // N30.a
    public final void h(java.lang.Object obj, java.lang.Throwable th) {
        if (z(5)) {
            A(5, obj, th);
        }
    }

    @Override // N30.a
    public final void i(java.lang.Object obj, java.lang.Throwable th) {
        if (z(6)) {
            A(6, obj, th);
        }
    }

    @Override // N30.a
    public final boolean j() {
        return z(6);
    }

    @Override // N30.a
    public final void k(java.lang.Object obj, java.lang.Throwable th) {
        if (z(2)) {
            A(2, obj, th);
        }
    }

    @Override // N30.a
    public final void l(java.lang.Object obj, java.lang.Throwable th) {
        if (z(4)) {
            A(4, obj, th);
        }
    }

    @Override // N30.a
    public final void m(java.lang.Object obj) {
        if (z(6)) {
            A(6, obj, null);
        }
    }

    @Override // N30.a
    public final void n(java.lang.Object obj) {
        if (z(4)) {
            A(4, obj, null);
        }
    }

    @Override // N30.a
    public final void o(java.lang.Object obj) {
        if (z(2)) {
            A(2, obj, null);
        }
    }

    @Override // N30.a
    public final void p(java.lang.Object obj) {
        if (z(3)) {
            A(3, obj, null);
        }
    }

    @Override // N30.a
    public final void q(java.lang.Object obj, java.lang.Throwable th) {
        if (z(3)) {
            A(3, obj, th);
        }
    }

    @Override // N30.a
    public final void r(java.lang.Object obj, java.lang.Throwable th) {
        if (z(1)) {
            A(1, obj, th);
        }
    }

    @Override // N30.a
    public final void s(java.lang.Object obj) {
        if (z(1)) {
            A(1, obj, null);
        }
    }

    public int v() {
        return this.b;
    }

    public boolean z(int i2) {
        return i2 >= this.b;
    }
}
