package q30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public final boolean a;
    public int b = -1;
    public int c = 0;

    public f(boolean z) {
        this.a = z;
    }

    public void a(b30.e eVar) throws java.io.IOException {
        int i = this.c;
        if (i > 0) {
            if (i == 1) {
                int i2 = this.b;
                if ((i2 & 192) != 192) {
                    eVar.write(i2);
                    return;
                }
            }
            eVar.write(i | 192);
            eVar.write(this.b);
        }
    }

    public void b(b30.e eVar, byte[] bArr) throws java.io.IOException {
        int i;
        if (!this.a) {
            eVar.write(bArr);
            return;
        }
        for (byte b : bArr) {
            int i2 = b & v60.C1740a.b;
            int i3 = this.b;
            if (i2 != i3 || (i = this.c) >= 63) {
                int i4 = this.c;
                if (i4 > 0) {
                    if (i4 != 1 || (i3 & 192) == 192) {
                        eVar.write(i4 | 192);
                        eVar.write(this.b);
                    } else {
                        eVar.write(i3);
                    }
                }
                this.b = i2;
                this.c = 1;
            } else {
                this.c = i + 1;
            }
        }
    }
}
