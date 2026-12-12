package U20;

/* renamed from: U20.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0369l extends U20.AbstractC0365h {
    public C0369l(java.lang.Float f, int i) {
        super((byte) 4, f, i);
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeFloat(j().floatValue());
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "Float: " + i();
    }
}
