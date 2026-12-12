package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1366s {
    public final java.lang.String a;
    public final boolean b;

    /* renamed from: org.eclipse.jgit.transport.s$a */
    public static class a extends org.eclipse.jgit.transport.AbstractC1366s {
        public char[] c;

        public a(java.lang.String str, boolean z) {
            super(str, z);
        }

        @Override // org.eclipse.jgit.transport.AbstractC1366s
        public void a() {
            char[] cArr = this.c;
            if (cArr != null) {
                java.util.Arrays.fill(cArr, (char) 0);
                this.c = null;
            }
        }

        public char[] d() {
            return this.c;
        }

        public void e(char[] cArr) {
            a();
            if (cArr != null) {
                char[] cArr2 = new char[cArr.length];
                this.c = cArr2;
                java.lang.System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            }
        }

        public void f(char[] cArr) {
            a();
            this.c = cArr;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.s$b */
    public static class b extends org.eclipse.jgit.transport.AbstractC1366s {
        public b(java.lang.String str) {
            super(str, false);
        }

        @Override // org.eclipse.jgit.transport.AbstractC1366s
        public void a() {
        }
    }

    /* renamed from: org.eclipse.jgit.transport.s$c */
    public static class c extends org.eclipse.jgit.transport.AbstractC1366s.a {
        public c() {
            super(P50.a.d().X2, true);
        }

        public c(java.lang.String str) {
            super(str, true);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.s$d */
    public static class d extends org.eclipse.jgit.transport.AbstractC1366s {
        public java.lang.String c;

        public d(java.lang.String str, boolean z) {
            super(str, z);
        }

        @Override // org.eclipse.jgit.transport.AbstractC1366s
        public void a() {
            this.c = null;
        }

        public java.lang.String d() {
            return this.c;
        }

        public void e(java.lang.String str) {
            this.c = str;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.s$e */
    public static class e extends org.eclipse.jgit.transport.AbstractC1366s.d {
        public e() {
            super(P50.a.d().Z2, false);
        }
    }

    /* renamed from: org.eclipse.jgit.transport.s$f */
    public static class f extends org.eclipse.jgit.transport.AbstractC1366s {
        public boolean c;

        public f(java.lang.String str) {
            super(str, false);
        }

        @Override // org.eclipse.jgit.transport.AbstractC1366s
        public void a() {
            this.c = false;
        }

        public boolean d() {
            return this.c;
        }

        public void e(boolean z) {
            this.c = z;
        }
    }

    public AbstractC1366s(java.lang.String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public abstract void a();

    public java.lang.String b() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }
}
