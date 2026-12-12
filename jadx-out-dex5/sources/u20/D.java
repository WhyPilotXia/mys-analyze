package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class D extends U20.B {
    public static final byte e = 7;
    public static final byte f = 6;
    public static final byte g = 9;
    public static final byte h = 4;
    public static final byte i = 3;
    public static final byte j = 11;
    public static final byte k = 5;
    public static final byte l = 10;
    public static final byte m = 12;
    public static final byte n = 8;
    public static final byte o = 1;
    public byte c;
    public int d;

    public D(byte b, int i2) {
        this.c = b;
        this.d = i2;
    }

    @Override // U20.B
    public void a(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeByte(this.c);
        h(dataOutputStream);
    }

    @Override // U20.B
    public abstract boolean equals(java.lang.Object obj);

    public int f() {
        return this.d;
    }

    public byte g() {
        return this.c;
    }

    public abstract void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException;

    @Override // U20.B
    public abstract int hashCode();
}
