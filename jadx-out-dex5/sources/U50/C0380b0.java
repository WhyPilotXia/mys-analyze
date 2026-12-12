package U50;

/* renamed from: U50.b0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0380b0 extends W50.y {
    public U50.C0408p0 e;
    public long f;
    public long g;
    public long h;
    public e60.M i;

    /* renamed from: U50.b0$a */
    public class a extends U50.C0380b0 {
        @Override // W50.y
        public int b() {
            return 1;
        }
    }

    /* renamed from: U50.b0$b */
    public static final class b extends U50.C0380b0 {
        public b() {
        }

        @Override // W50.y
        public int b() {
            return 0;
        }

        public /* synthetic */ b(U50.C0380b0.b bVar) {
            this();
        }
    }

    public static U50.C0380b0 e(U50.C0408p0 c0408p0, long j, long j2, long j3) {
        U50.C0380b0.b bVar = new U50.C0380b0.b(null);
        bVar.e = c0408p0;
        bVar.f = j;
        bVar.g = j2;
        bVar.h = j3;
        return bVar;
    }

    public static U50.C0380b0 f(U50.C0408p0 c0408p0, long j, long j2, e60.M m) {
        U50.C0380b0.b bVar = new U50.C0380b0.b(null);
        bVar.e = c0408p0;
        bVar.f = j;
        bVar.g = j2;
        bVar.i = m;
        return bVar;
    }

    public static U50.C0380b0 g(U50.C0408p0 c0408p0, long j, long j2) {
        U50.C0380b0.a aVar = new U50.C0380b0.a();
        aVar.e = c0408p0;
        aVar.f = j;
        aVar.g = j2;
        return aVar;
    }

    @Override // W50.y
    public e60.M a() {
        if (this.i == null && b() == 0) {
            try {
                this.i = this.e.v(this.h);
            } catch (java.io.IOException unused) {
                return null;
            }
        }
        return this.i;
    }

    @Override // W50.y
    public int c() {
        return (int) java.lang.Math.min(this.g, 2147483647L);
    }
}
