package A60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j extends A60.e {
    public j(A60.i iVar, A60.d dVar, long j) {
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.a ? java.nio.ByteOrder.BIG_ENDIAN : java.nio.ByteOrder.LITTLE_ENDIAN);
        long j2 = dVar.c + (j * dVar.e);
        this.a = iVar.o(byteBufferAllocate, j2);
        this.b = iVar.o(byteBufferAllocate, 4 + j2);
        this.c = iVar.o(byteBufferAllocate, 8 + j2);
        this.d = iVar.o(byteBufferAllocate, j2 + 20);
    }
}
