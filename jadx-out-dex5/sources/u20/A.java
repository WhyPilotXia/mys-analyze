package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class A {
    public int a;
    public int b;
    public final int c = -889275714;
    public U20.z d = new U20.z();
    public int e;
    public int f;
    public int g;
    public int[] h;
    public U20.B[] i;
    public U20.B[] j;
    public U20.AbstractC0360c[] k;

    public void a(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeInt(-889275714);
        dataOutputStream.writeShort(this.b);
        dataOutputStream.writeShort(this.a);
        dataOutputStream.writeShort(this.d.o() + 1);
        int i = 1;
        while (i <= this.d.o()) {
            U20.D d = (U20.D) this.d.h(i);
            d.a(dataOutputStream);
            if (d.g() == 6 || d.g() == 5) {
                i++;
            }
            i++;
        }
        dataOutputStream.writeShort(this.e);
        dataOutputStream.writeShort(this.f);
        dataOutputStream.writeShort(this.g);
        dataOutputStream.writeShort(this.h.length);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.h;
            if (i3 >= iArr.length) {
                break;
            }
            dataOutputStream.writeShort(iArr[i3]);
            i3++;
        }
        dataOutputStream.writeShort(this.i.length);
        int i4 = 0;
        while (true) {
            U20.B[] bArr = this.i;
            if (i4 >= bArr.length) {
                break;
            }
            bArr[i4].e(dataOutputStream);
            i4++;
        }
        dataOutputStream.writeShort(this.j.length);
        int i5 = 0;
        while (true) {
            U20.B[] bArr2 = this.j;
            if (i5 >= bArr2.length) {
                break;
            }
            bArr2[i5].e(dataOutputStream);
            i5++;
        }
        dataOutputStream.writeShort(this.k.length);
        while (true) {
            U20.AbstractC0360c[] abstractC0360cArr = this.k;
            if (i2 >= abstractC0360cArr.length) {
                return;
            }
            abstractC0360cArr[i2].e(dataOutputStream);
            i2++;
        }
    }
}
