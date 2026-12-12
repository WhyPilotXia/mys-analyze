package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C extends org.objectweb.asm.Attribute {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final java.lang.String e;
    public byte[] f;
    public int g;
    public org.objectweb.asm.Label[] h;
    public org.objectweb.asm.ClassReader i;
    public char[] j;

    public static class a extends S20.C {
        public a(java.lang.String str, int i) {
            super(str, "", i);
        }

        @Override // S20.C
        public org.objectweb.asm.Attribute l(org.objectweb.asm.ClassReader classReader, int i, int i2, char[] cArr, int i3, org.objectweb.asm.Label[] labelArr) {
            throw new java.lang.Error("Attribute " + this.type + " was found");
        }
    }

    public static class b extends S20.C {
        public b(java.lang.String str, int i) {
            super(str, "", i);
        }

        @Override // S20.C
        public org.objectweb.asm.Attribute l(org.objectweb.asm.ClassReader classReader, int i, int i2, char[] cArr, int i3, org.objectweb.asm.Label[] labelArr) {
            throw new S20.N.b();
        }
    }

    public static class c extends S20.C {
        public c(java.lang.String str, int i) {
            super(str, "", i);
        }

        @Override // S20.C
        public org.objectweb.asm.Attribute l(org.objectweb.asm.ClassReader classReader, int i, int i2, char[] cArr, int i3, org.objectweb.asm.Label[] labelArr) {
            return null;
        }
    }

    public C(java.lang.String str, java.lang.String str2, int i) {
        super(str);
        this.a = false;
        this.b = false;
        this.c = false;
        this.d = false;
        this.e = str2;
        a(i);
    }

    public void a(int i) {
        if (i == 0) {
            this.a = true;
            return;
        }
        if (i == 1) {
            this.c = true;
        } else if (i == 2) {
            this.b = true;
        } else {
            if (i != 3) {
                return;
            }
            this.d = true;
        }
    }

    public byte[] b() {
        return this.f;
    }

    public org.objectweb.asm.Label c(int i) {
        return this.h[i];
    }

    public java.lang.String d() {
        return this.e;
    }

    public boolean e() {
        return this.g != -1;
    }

    public boolean f() {
        return this.a;
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        return this.c;
    }

    public boolean i() {
        return this.b;
    }

    public boolean j() {
        return false;
    }

    public boolean k(int i) {
        if (i == 0) {
            return !this.a;
        }
        if (i == 1) {
            return !this.c;
        }
        if (i == 2) {
            return !this.b;
        }
        if (i != 3) {
            return false;
        }
        return !this.d;
    }

    public org.objectweb.asm.Attribute l(org.objectweb.asm.ClassReader classReader, int i, int i2, char[] cArr, int i3, org.objectweb.asm.Label[] labelArr) {
        byte[] bArr = new byte[i2];
        java.lang.System.arraycopy(classReader.b, i, bArr, 0, i2);
        return new S20.C(classReader, this.type, this.e, bArr, cArr, i3, labelArr);
    }

    public java.lang.String m(int i) {
        return this.i.readClass(i, this.j);
    }

    public java.lang.Object n(int i) {
        return this.i.readConst(i, this.j);
    }

    public java.lang.String o(int i) {
        return this.i.readUTF8(i, this.j);
    }

    public C(org.objectweb.asm.ClassReader classReader, java.lang.String str, java.lang.String str2, byte[] bArr, char[] cArr, int i, org.objectweb.asm.Label[] labelArr) {
        super(str);
        this.a = false;
        this.b = false;
        this.c = false;
        this.d = false;
        this.i = classReader;
        this.f = bArr;
        this.e = str2;
        this.g = i;
        this.h = labelArr;
        this.j = cArr;
    }
}
