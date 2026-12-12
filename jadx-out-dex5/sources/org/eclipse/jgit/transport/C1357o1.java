package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.o1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1357o1 {
    public final java.lang.String a;
    public final java.lang.String b;
    public boolean c;
    public e60.M d;
    public e60.M e;
    public e60.i0.c f;
    public org.eclipse.jgit.transport.M0 g;

    /* renamed from: org.eclipse.jgit.transport.o1$a */
    public final class a extends org.eclipse.jgit.transport.M0 {
        public static volatile /* synthetic */ int[] r;
        public static volatile /* synthetic */ int[] s;

        public a() {
            super(org.eclipse.jgit.transport.C1357o1.this.d, org.eclipse.jgit.transport.C1357o1.this.e, org.eclipse.jgit.transport.C1357o1.this.b);
        }

        public static /* synthetic */ int[] J() {
            int[] iArr = s;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[org.eclipse.jgit.transport.M0.a.valuesCustom().length];
            try {
                iArr2[org.eclipse.jgit.transport.M0.a.LOCK_FAILURE.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.a.OK.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_CURRENT_BRANCH.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_NOCREATE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_NODELETE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            s = iArr2;
            return iArr2;
        }

        public static /* synthetic */ int[] b() {
            int[] iArr = r;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[org.eclipse.jgit.transport.M0.b.valuesCustom().length];
            try {
                iArr2[org.eclipse.jgit.transport.M0.b.CREATE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.b.DELETE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.b.UPDATE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr2[org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            r = iArr2;
            return iArr2;
        }

        @Override // org.eclipse.jgit.transport.M0
        public void C(e60.i0.c cVar) {
            org.eclipse.jgit.transport.C1357o1.this.f = cVar;
            super.C(cVar);
        }

        @Override // org.eclipse.jgit.transport.M0
        public void D(org.eclipse.jgit.transport.M0.a aVar) {
            org.eclipse.jgit.transport.C1357o1.this.f = L(aVar);
            super.D(aVar);
        }

        @Override // org.eclipse.jgit.transport.M0
        public void E(org.eclipse.jgit.transport.M0.a aVar, java.lang.String str) {
            org.eclipse.jgit.transport.C1357o1.this.f = L(aVar);
            super.E(aVar, str);
        }

        public boolean K() {
            return org.eclipse.jgit.transport.C1357o1.this.c;
        }

        public final e60.i0.c L(org.eclipse.jgit.transport.M0.a aVar) {
            int i = J()[aVar.ordinal()];
            if (i == 2 || i == 3 || i == 4) {
                return e60.i0.c.REJECTED;
            }
            if (i == 5) {
                return e60.i0.c.REJECTED_CURRENT_BRANCH;
            }
            if (i == 6) {
                return e60.i0.c.IO_FAILURE;
            }
            if (i != 9) {
                return e60.i0.c.LOCK_FAILURE;
            }
            org.eclipse.jgit.transport.C1357o1 c1357o1 = org.eclipse.jgit.transport.C1357o1.this;
            if (e60.AbstractC0782b.C(c1357o1.d, c1357o1.e)) {
                return e60.i0.c.NO_CHANGE;
            }
            int i2 = b()[q().ordinal()];
            return i2 != 1 ? i2 != 2 ? e60.i0.c.FORCED : e60.i0.c.FAST_FORWARD : e60.i0.c.NEW;
        }
    }

    public C1357o1(boolean z, java.lang.String str, java.lang.String str2, e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = abstractC0782b.e();
        this.e = abstractC0782b2.e();
    }

    public org.eclipse.jgit.transport.M0 b() {
        if (this.g == null) {
            this.g = new org.eclipse.jgit.transport.C1357o1.a();
        }
        return this.g;
    }

    public java.lang.String c() {
        return this.b;
    }

    public e60.M d() {
        return this.e;
    }

    public e60.M e() {
        return this.d;
    }

    public java.lang.String f() {
        return this.a;
    }

    public e60.i0.c g() {
        return this.f;
    }

    public void h(e60.i0.c cVar) {
        this.f = cVar;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("TrackingRefUpdate[");
        sb.append(this.a);
        sb.append(" -> ");
        sb.append(this.b);
        if (this.c) {
            sb.append(" (forced)");
        }
        sb.append(org.eclipse.jgit.transport.M.c);
        e60.M m = this.d;
        sb.append(m == null ? "" : m.a(7).l());
        sb.append(Y50.c.d);
        e60.M m2 = this.e;
        sb.append(m2 != null ? m2.a(7).l() : "");
        sb.append("]");
        return sb.toString();
    }
}
