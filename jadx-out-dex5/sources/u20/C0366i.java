package U20;

/* renamed from: U20.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0366i extends U20.AbstractC0365h {
    public C0366i(java.lang.Double d, int i) {
        super((byte) 6, d, i);
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeDouble(j().doubleValue());
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "Double: " + i();
    }
}
