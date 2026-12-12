package f50;

/* renamed from: f50.w0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final /* synthetic */ class C0931w0 {
    public static /* synthetic */ boolean a(java.lang.String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!java.lang.Character.isWhitespace(iCodePointAt)) {
                return false;
            }
            iCharCount += java.lang.Character.charCount(iCodePointAt);
        }
        return true;
    }
}
