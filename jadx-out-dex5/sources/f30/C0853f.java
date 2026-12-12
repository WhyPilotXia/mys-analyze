package f30;

/* renamed from: f30.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0853f implements f30.InterfaceC0852e {
    public final M30.q a;
    public final int b;

    public C0853f(M30.q qVar) {
        this.a = qVar;
        if (qVar.length() <= 2) {
            this.b = 1;
        } else if (qVar.length() <= 16) {
            this.b = 4;
        } else {
            this.b = 8;
        }
    }

    @Override // f30.InterfaceC0852e
    public byte[] a(java.awt.image.BufferedImage bufferedImage) {
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = height - 1; i4 >= 0; i4--) {
            for (int i5 = 0; i5 < width; i5++) {
                int iA = this.a.a(bufferedImage.getRGB(i5, i4) & X50.r.q);
                int i6 = this.b;
                if (i6 == 8) {
                    byteArrayOutputStream.write(iA & 255);
                    i3++;
                } else {
                    i = (i << i6) | iA;
                    i2 += i6;
                    if (i2 >= 8) {
                        byteArrayOutputStream.write(i & 255);
                        i3++;
                        i = 0;
                        i2 = 0;
                    }
                }
            }
            if (i2 > 0) {
                byteArrayOutputStream.write((i << (8 - i2)) & 255);
                i3++;
                i = 0;
                i2 = 0;
            }
            while (i3 % 4 != 0) {
                byteArrayOutputStream.write(0);
                i3++;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // f30.InterfaceC0852e
    public int b() {
        return this.a.length();
    }

    @Override // f30.InterfaceC0852e
    public void c(b30.e eVar) throws java.io.IOException {
        for (int i = 0; i < this.a.length(); i++) {
            int entry = this.a.getEntry(i);
            eVar.write(entry & 255);
            eVar.write((entry >> 8) & 255);
            eVar.write((entry >> 16) & 255);
            eVar.write(0);
        }
    }

    @Override // f30.InterfaceC0852e
    public int d() {
        return this.b;
    }
}
