package f50;

@Lw.m
/* renamed from: f50.D, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0864D {
    public static final java.lang.String d = "CommandLine";
    public static final java.lang.String e = "--";
    public static final java.lang.String f = "--";
    public static final java.lang.String g = "=";
    public static final f50.C0864D h = new f50.C0864D();
    public static final /* synthetic */ boolean i = false;
    public java.util.Map<java.lang.String, java.lang.String> a;
    public java.util.ArrayList<java.lang.String> b;
    public volatile int c;

    /* renamed from: f50.D$a */
    public interface a {
        void a(java.lang.String switchString, java.lang.String value);

        void b(java.util.List<java.lang.String> args);

        void c(java.lang.String[] array);

        java.util.Map<java.lang.String, java.lang.String> d();

        void e(java.lang.String switchString);

        java.lang.String f(java.lang.String switchString);

        boolean g(java.lang.String switchString);
    }

    public static f50.C0864D f() {
        return h;
    }

    public static java.lang.String[] g() {
        f50.C0864D c0864d = h;
        return c0864d == null ? new java.lang.String[0] : (java.lang.String[]) ((java.util.ArrayList) Kw.b.b(c0864d.b)).toArray(new java.lang.String[0]);
    }

    public static boolean l() {
        return h.b == null;
    }

    public static void m(java.lang.String[] args) {
        h.o(args);
    }

    public static void n(java.lang.String file) throws java.io.IOException {
        char[] cArrR = r(file);
        java.lang.String[] strArrV = cArrR == null ? null : v(cArrR);
        m(strArrV);
        if (strArrV != null) {
            f50.C0909l0.v(d, "COMMAND-LINE FLAGS: %s (from %s)", java.util.Arrays.toString(strArrV), file);
        }
    }

    public static boolean p() {
        return h.c != 0;
    }

    public static /* synthetic */ void q(f50.C0864D c0864d, java.util.Map map, java.util.ArrayList arrayList, int i2) {
        c0864d.a = map;
        c0864d.b = arrayList;
        c0864d.c = i2;
    }

    public static char[] r(java.lang.String fileName) throws java.io.IOException {
        java.io.File file = new java.io.File(fileName);
        try {
            java.io.FileReader fileReader = new java.io.FileReader(file);
            try {
                char[] cArr = new char[(int) file.length()];
                char[] cArrCopyOfRange = java.util.Arrays.copyOfRange(cArr, 0, fileReader.read(cArr));
                fileReader.close();
                return cArrCopyOfRange;
            } finally {
            }
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    public static void t(boolean initialize) {
        final f50.C0864D c0864d = h;
        final java.util.Map<java.lang.String, java.lang.String> map = c0864d.a;
        final java.util.ArrayList<java.lang.String> arrayList = c0864d.b;
        final int i2 = c0864d.c;
        c0864d.a = null;
        c0864d.b = null;
        c0864d.c = 0;
        if (initialize) {
            c0864d.o(null);
        }
        f50.N0.h(new java.lang.Runnable() { // from class: f50.C
            @Override // java.lang.Runnable
            public final void run() {
                f50.C0864D.q(this.a, map, arrayList, i2);
            }
        });
    }

    @i.n0
    public static java.lang.String[] v(char[] buffer) {
        if (buffer.length > 98304) {
            throw new java.lang.RuntimeException("Flags file too big: " + buffer.length);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.StringBuilder sb = null;
        char c = 0;
        for (char c2 : buffer) {
            if ((c == 0 && (c2 == '\'' || c2 == '\"')) || c2 == c) {
                if (sb == null || sb.length() <= 0 || sb.charAt(sb.length() - 1) != '\\') {
                    c = c == 0 ? c2 : (char) 0;
                } else {
                    sb.setCharAt(sb.length() - 1, c2);
                }
            } else if (c != 0 || !java.lang.Character.isWhitespace(c2)) {
                if (sb == null) {
                    sb = new java.lang.StringBuilder();
                }
                sb.append(c2);
            } else if (sb != null) {
                arrayList.add(sb.toString());
                sb = null;
            }
        }
        if (sb != null) {
            if (c != 0) {
                f50.C0909l0.M(d, "Unterminated quoted string: %s", sb);
            }
            arrayList.add(sb.toString());
        }
        return (java.lang.String[]) arrayList.toArray(new java.lang.String[arrayList.size()]);
    }

    public void b(java.lang.String switchString) {
        c(switchString, null);
    }

    public synchronized void c(java.lang.String switchString, java.lang.String value) {
        if (value == null) {
            value = "";
        }
        try {
            java.util.Map<java.lang.String, java.lang.String> map = this.a;
            if (map == null) {
                f50.C0866F.h().a(switchString, value);
                return;
            }
            map.put(switchString, value);
            java.lang.String str = "--" + switchString;
            if (!value.isEmpty()) {
                str = str + "=" + value;
            }
            Kw.b.b(this.b);
            java.util.ArrayList<java.lang.String> arrayList = this.b;
            int i2 = this.c;
            this.c = i2 + 1;
            arrayList.add(i2, str);
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public synchronized void d(java.lang.String[] array) {
        try {
            if (this.b == null) {
                f50.C0866F.h().c(array);
            } else {
                e(array, 0);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    @Lw.q({"mArgs"})
    public final void e(java.lang.String[] array, int skipCount) {
        boolean z = true;
        for (java.lang.String str : array) {
            if (skipCount > 0) {
                skipCount--;
            } else {
                if (str.equals("--")) {
                    z = false;
                }
                if (z && str.startsWith("--")) {
                    java.lang.String[] strArrSplit = str.split("=", 2);
                    c(strArrSplit[0].substring(2), strArrSplit.length > 1 ? strArrSplit[1] : null);
                } else {
                    this.b.add(str);
                }
            }
        }
    }

    public java.lang.String h(java.lang.String switchString) {
        java.lang.String strF;
        java.util.Map<java.lang.String, java.lang.String> map = this.a;
        if (map == null) {
            strF = f50.C0866F.h().f(switchString);
        } else {
            synchronized (this) {
                strF = map.get(switchString);
            }
        }
        if (android.text.TextUtils.isEmpty(strF)) {
            return null;
        }
        return strF;
    }

    public java.lang.String i(java.lang.String switchString, java.lang.String defaultValue) {
        java.lang.String strH = h(switchString);
        return android.text.TextUtils.isEmpty(strH) ? defaultValue : strH;
    }

    public java.util.Map<java.lang.String, java.lang.String> j() {
        java.util.HashMap map;
        java.util.Map<java.lang.String, java.lang.String> map2 = this.a;
        if (map2 == null) {
            return f50.C0866F.h().d();
        }
        synchronized (this) {
            map = new java.util.HashMap(map2);
        }
        return map;
    }

    public boolean k(java.lang.String switchString) {
        boolean zContainsKey;
        java.util.Map<java.lang.String, java.lang.String> map = this.a;
        if (map == null) {
            return f50.C0866F.h().g(switchString);
        }
        synchronized (this) {
            zContainsKey = map.containsKey(switchString);
        }
        return zContainsKey;
    }

    public final synchronized void o(java.lang.String[] args) {
        java.lang.String str;
        try {
            this.b = new java.util.ArrayList<>();
            this.a = new java.util.HashMap();
            this.c = 1;
            if (args == null || args.length == 0 || (str = args[0]) == null) {
                this.b.add("");
            } else {
                this.b.add(str);
                e(args, 1);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[Catch: all -> 0x000e, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0010, B:12:0x0031, B:14:0x003d, B:16:0x005a), top: B:22:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void s(java.lang.String switchString) {
        java.util.ArrayList<java.lang.String> arrayList = this.b;
        if (arrayList == null) {
            f50.C0866F.h().e(switchString);
            return;
        }
        Kw.b.b(this.a);
        this.a.remove(switchString);
        java.lang.String str = "--" + switchString;
        for (int i2 = this.c - 1; i2 > 0; i2--) {
            if (!arrayList.get(i2).equals(str)) {
                if (arrayList.get(i2).startsWith(str + "=")) {
                    this.c--;
                    arrayList.remove(i2);
                }
            }
        }
    }

    public synchronized void u() {
        if (l()) {
            return;
        }
        f50.C0866F.h().b((java.util.List) Kw.b.b(this.b));
        this.b = null;
        this.a = null;
        f50.C0909l0.K(d, "Switched to native command-line", new java.lang.Object[0]);
    }
}
