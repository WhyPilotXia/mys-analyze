package H50;

/* renamed from: H50.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0257s extends java.lang.RuntimeException {
    public static final long b = 1;
    public e60.M a;

    /* renamed from: H50.s$a */
    public static class a extends H50.C0257s {
        public static final long c = 1;

        @Override // H50.C0257s, java.lang.Throwable
        public java.lang.String getMessage() {
            return java.text.MessageFormat.format(P50.a.d().H6, b());
        }
    }

    /* renamed from: H50.s$b */
    public static class b extends H50.C0257s {
        public static final long e = 1;
        public final long c;
        public final long d;

        public b(long j, long j2) {
            this.c = j;
            this.d = j2;
        }

        @Override // H50.C0257s, java.lang.Throwable
        public java.lang.String getMessage() {
            return java.text.MessageFormat.format(P50.a.d().I6, b(), java.lang.Long.valueOf(this.c), java.lang.Long.valueOf(this.d));
        }
    }

    /* renamed from: H50.s$c */
    public static class c extends H50.C0257s {
        public static final long c = 1;

        public c(java.lang.OutOfMemoryError outOfMemoryError) {
            initCause(outOfMemoryError);
        }

        @Override // H50.C0257s, java.lang.Throwable
        public java.lang.String getMessage() {
            return java.text.MessageFormat.format(P50.a.d().K6, b());
        }
    }

    public C0257s() {
    }

    public e60.M a() {
        return this.a;
    }

    public java.lang.String b() {
        return a() != null ? a().Q() : P50.a.d().Sc;
    }

    public void c(e60.AbstractC0782b abstractC0782b) {
        if (this.a == null) {
            this.a = abstractC0782b.e();
        }
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
        return java.text.MessageFormat.format(P50.a.d().J6, b());
    }

    public C0257s(java.lang.Throwable th) {
        initCause(th);
    }

    public C0257s(e60.AbstractC0782b abstractC0782b) {
        c(abstractC0782b);
    }
}
