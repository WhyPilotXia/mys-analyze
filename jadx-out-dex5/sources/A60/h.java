package A60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends A60.d {
    public final A60.i j;

    public h(boolean z, A60.i iVar) {
        this.a = z;
        this.j = iVar;
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(8);
        byteBufferAllocate.order(z ? java.nio.ByteOrder.BIG_ENDIAN : java.nio.ByteOrder.LITTLE_ENDIAN);
        this.b = iVar.e(byteBufferAllocate, 16L);
        this.c = iVar.g(byteBufferAllocate, 32L);
        this.d = iVar.g(byteBufferAllocate, 40L);
        this.e = iVar.e(byteBufferAllocate, 54L);
        this.f = iVar.e(byteBufferAllocate, 56L);
        this.g = iVar.e(byteBufferAllocate, 58L);
        this.h = iVar.e(byteBufferAllocate, 60L);
        this.i = iVar.e(byteBufferAllocate, 62L);
    }

    @Override // A60.d
    public A60.c a(long j, int i) {
        return new A60.b(this.j, this, j, i);
    }

    @Override // A60.d
    public A60.e b(long j) {
        return new A60.k(this.j, this, j);
    }

    @Override // A60.d
    public A60.f c(int i) {
        return new A60.m(this.j, this, i);
    }
}
