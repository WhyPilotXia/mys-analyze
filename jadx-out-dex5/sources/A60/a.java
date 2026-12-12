package A60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends A60.c {
    public a(A60.i iVar, A60.d dVar, long j, int i) {
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.a ? java.nio.ByteOrder.BIG_ENDIAN : java.nio.ByteOrder.LITTLE_ENDIAN);
        long j2 = j + (i * 8);
        this.a = iVar.o(byteBufferAllocate, j2);
        this.b = iVar.o(byteBufferAllocate, j2 + 4);
    }
}
