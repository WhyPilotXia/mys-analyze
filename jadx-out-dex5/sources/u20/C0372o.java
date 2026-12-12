package U20;

/* renamed from: U20.o, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0372o extends U20.AbstractC0365h {
    public C0372o(java.lang.Long l, int i) {
        super((byte) 5, l, i);
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeLong(j().longValue());
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "Long: " + i();
    }
}
