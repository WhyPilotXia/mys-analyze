package A40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i {
    public byte[] a;
    public int[] b;

    public static void a(A40.i iVar, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int[] iArr = iVar.b;
            byte[] bArr = iVar.a;
            int i3 = i2 * 4;
            iArr[i2] = ((bArr[i3 + 3] & v60.C1740a.b) << 24) | (bArr[i3] & v60.C1740a.b) | ((bArr[i3 + 1] & v60.C1740a.b) << 8) | ((bArr[i3 + 2] & v60.C1740a.b) << 16);
        }
    }

    public static void b(A40.i iVar, byte[] bArr, int[] iArr) {
        iVar.a = bArr;
        iVar.b = iArr;
    }
}
