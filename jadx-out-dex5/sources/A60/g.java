package A60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends A60.d {
    public final A60.i j;

    public g(boolean z, A60.i iVar) {
        this.a = z;
        this.j = iVar;
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(4);
        byteBufferAllocate.order(z ? java.nio.ByteOrder.BIG_ENDIAN : java.nio.ByteOrder.LITTLE_ENDIAN);
        this.b = iVar.e(byteBufferAllocate, 16L);
        this.c = iVar.o(byteBufferAllocate, 28L);
        this.d = iVar.o(byteBufferAllocate, 32L);
        this.e = iVar.e(byteBufferAllocate, 42L);
        this.f = iVar.e(byteBufferAllocate, 44L);
        this.g = iVar.e(byteBufferAllocate, 46L);
        this.h = iVar.e(byteBufferAllocate, 48L);
        this.i = iVar.e(byteBufferAllocate, 50L);
    }

    @Override // A60.d
    public A60.c a(long j, int i) {
        return new A60.a(this.j, this, j, i);
    }

    @Override // A60.d
    public A60.e b(long j) {
        return new A60.j(this.j, this, j);
    }

    @Override // A60.d
    public A60.f c(int i) {
        return new A60.l(this.j, this, i);
    }
}
