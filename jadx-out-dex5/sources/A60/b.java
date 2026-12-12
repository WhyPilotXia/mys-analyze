package A60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends A60.c {
    public b(A60.i iVar, A60.d dVar, long j, int i) {
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.a ? java.nio.ByteOrder.BIG_ENDIAN : java.nio.ByteOrder.LITTLE_ENDIAN);
        long j2 = j + (i * 16);
        this.a = iVar.g(byteBufferAllocate, j2);
        this.b = iVar.g(byteBufferAllocate, j2 + 8);
    }
}
