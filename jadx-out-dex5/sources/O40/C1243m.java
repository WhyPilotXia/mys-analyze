package o40;

@java.lang.Deprecated
/* renamed from: o40.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1243m {
    public final N30.a a = N30.i.q(getClass());
    public final java.util.Map<P30.InterfaceC0311k, o40.C1243m.a> b = new java.util.HashMap();

    /* renamed from: o40.m$a */
    public static class a {
        public final long a;
        public final long b;

        public a(long j, long j2, java.util.concurrent.TimeUnit timeUnit) {
            this.a = j;
            if (j2 > 0) {
                this.b = j + timeUnit.toMillis(j2);
            } else {
                this.b = Long.MAX_VALUE;
            }
        }
    }

    public void a(P30.InterfaceC0311k interfaceC0311k, long j, java.util.concurrent.TimeUnit timeUnit) {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        if (this.a.f()) {
            this.a.o("Adding connection at: " + jCurrentTimeMillis);
        }
        this.b.put(interfaceC0311k, new o40.C1243m.a(jCurrentTimeMillis, j, timeUnit));
    }

    public void b() {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        if (this.a.f()) {
            this.a.o("Checking for expired connections, now: " + jCurrentTimeMillis);
        }
        for (java.util.Map.Entry<P30.InterfaceC0311k, o40.C1243m.a> entry : this.b.entrySet()) {
            P30.InterfaceC0311k key = entry.getKey();
            o40.C1243m.a value = entry.getValue();
            if (value.b <= jCurrentTimeMillis) {
                if (this.a.f()) {
                    this.a.o("Closing connection, expired @: " + value.b);
                }
                try {
                    key.close();
                } catch (java.io.IOException e) {
                    this.a.k("I/O error closing connection", e);
                }
            }
        }
    }

    public void c(long j) {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis() - j;
        if (this.a.f()) {
            this.a.o("Checking for connections, idle timeout: " + jCurrentTimeMillis);
        }
        for (java.util.Map.Entry<P30.InterfaceC0311k, o40.C1243m.a> entry : this.b.entrySet()) {
            P30.InterfaceC0311k key = entry.getKey();
            long j2 = entry.getValue().a;
            if (j2 <= jCurrentTimeMillis) {
                if (this.a.f()) {
                    this.a.o("Closing idle connection, connection time: " + j2);
                }
                try {
                    key.close();
                } catch (java.io.IOException e) {
                    this.a.k("I/O error closing connection", e);
                }
            }
        }
    }

    public boolean d(P30.InterfaceC0311k interfaceC0311k) {
        o40.C1243m.a aVarRemove = this.b.remove(interfaceC0311k);
        if (aVarRemove != null) {
            return java.lang.System.currentTimeMillis() <= aVarRemove.b;
        }
        this.a.n("Removing a connection that never existed!");
        return true;
    }

    public void e() {
        this.b.clear();
    }
}
