package R30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h {
    public R30.c a = R30.c.UNCHALLENGED;
    public R30.d b;
    public R30.g c;
    public R30.m d;
    public java.util.Queue<R30.b> e;

    public java.util.Queue<R30.b> a() {
        return this.e;
    }

    public R30.d b() {
        return this.b;
    }

    @java.lang.Deprecated
    public R30.g c() {
        return this.c;
    }

    public R30.m d() {
        return this.d;
    }

    public R30.c e() {
        return this.a;
    }

    public boolean f() {
        java.util.Queue<R30.b> queue = this.e;
        return (queue == null || queue.isEmpty()) ? false : true;
    }

    @java.lang.Deprecated
    public void g() {
        i();
    }

    @java.lang.Deprecated
    public boolean h() {
        return this.b != null;
    }

    public void i() {
        this.a = R30.c.UNCHALLENGED;
        this.e = null;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @java.lang.Deprecated
    public void j(R30.d dVar) {
        if (dVar == null) {
            i();
        } else {
            this.b = dVar;
        }
    }

    @java.lang.Deprecated
    public void k(R30.g gVar) {
        this.c = gVar;
    }

    @java.lang.Deprecated
    public void l(R30.m mVar) {
        this.d = mVar;
    }

    public void m(R30.c cVar) {
        if (cVar == null) {
            cVar = R30.c.UNCHALLENGED;
        }
        this.a = cVar;
    }

    public void n(R30.d dVar, R30.m mVar) {
        if (dVar == null) {
            throw new java.lang.IllegalArgumentException("Auth scheme may not be null or empty");
        }
        if (mVar == null) {
            throw new java.lang.IllegalArgumentException("Credentials may not be null or empty");
        }
        this.b = dVar;
        this.d = mVar;
        this.e = null;
    }

    public void o(java.util.Queue<R30.b> queue) {
        if (queue == null || queue.isEmpty()) {
            throw new java.lang.IllegalArgumentException("Queue of auth options may not be null or empty");
        }
        this.e = queue;
        this.b = null;
        this.d = null;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("state:");
        sb.append(this.a);
        sb.append(";");
        if (this.b != null) {
            sb.append("auth scheme:");
            sb.append(this.b.d());
            sb.append(";");
        }
        if (this.d != null) {
            sb.append("credentials present");
        }
        return sb.toString();
    }
}
