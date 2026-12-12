package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z extends W50.f {
    public final java.util.concurrent.locks.ReentrantLock e;

    public z(p60.C1432a c1432a) {
        super(c1432a);
        this.e = new java.util.concurrent.locks.ReentrantLock();
    }

    @Override // W50.f
    public W50.f.a a(byte[] bArr, int i, int i2) {
        byte[] bArrE = e(bArr, i);
        this.e.lock();
        try {
            return super.a(bArrE, i, i2);
        } finally {
            this.e.unlock();
        }
    }

    @Override // W50.f
    public boolean b(int i, W50.p pVar, W50.p pVar2) {
        this.e.lock();
        try {
            return super.b(i, pVar, pVar2);
        } finally {
            this.e.unlock();
        }
    }

    @Override // W50.f
    public void d(int i) {
        this.e.lock();
        try {
            super.d(i);
        } finally {
            this.e.unlock();
        }
    }
}
