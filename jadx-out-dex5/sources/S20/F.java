package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F extends org.objectweb.asm.ClassReader {
    public boolean a;
    public int b;
    public boolean c;
    public java.lang.String d;

    public F(byte[] bArr) {
        super(bArr);
    }

    public java.lang.String a() {
        return this.d;
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.a;
    }

    public java.lang.Object d(int i, char[] cArr) {
        this.a = i == this.b;
        return super.readConst(i, cArr);
    }

    public java.lang.String e(int i, char[] cArr) {
        java.lang.String utf8 = super.readUTF8(i, cArr);
        if (!this.c && "Synthetic".equals(utf8)) {
            this.c = true;
        }
        return utf8;
    }

    public int f(int i) {
        int unsignedShort = super.readUnsignedShort(i);
        if (this.b[i - 1] == 19) {
            this.b = unsignedShort;
        } else {
            this.b = -32768;
        }
        return unsignedShort;
    }

    public void g(java.lang.String str) {
        this.d = str;
    }
}
