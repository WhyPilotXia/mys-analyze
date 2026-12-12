package A60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m extends A60.f {
    public m(A60.i iVar, A60.d dVar, int i) {
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.a ? java.nio.ByteOrder.BIG_ENDIAN : java.nio.ByteOrder.LITTLE_ENDIAN);
        this.a = iVar.o(byteBufferAllocate, dVar.d + (i * dVar.g) + 44);
    }
}
