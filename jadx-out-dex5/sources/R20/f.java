package r20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static int a(byte b) throws m20.C1121e {
        int iDigit = java.lang.Character.digit((char) b, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new m20.C1121e("Invalid URL encoding: not a valid digit (radix 16): " + ((int) b));
    }
}
