package U20;

/* renamed from: U20.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0370m extends U20.AbstractC0365h {
    public C0370m(java.lang.Integer num, int i) {
        super((byte) 3, num, i);
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeInt(j().intValue());
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "Integer: " + i();
    }
}
