package org.chromium.net;

@Lw.m
@Mw.d("net::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class NetStringUtil {
    @internal.org.jni_zero.CalledByNative
    public static java.lang.String convertToUnicode(java.nio.ByteBuffer text, java.lang.String charsetName) {
        try {
            return java.nio.charset.Charset.forName(charsetName).newDecoder().decode(text).toString();
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String convertToUnicodeAndNormalize(java.nio.ByteBuffer text, java.lang.String charsetName) {
        java.lang.String strConvertToUnicode = convertToUnicode(text, charsetName);
        if (strConvertToUnicode == null) {
            return null;
        }
        return java.text.Normalizer.normalize(strConvertToUnicode, java.text.Normalizer.Form.NFC);
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String convertToUnicodeWithSubstitutions(java.nio.ByteBuffer text, java.lang.String charsetName) {
        try {
            java.nio.charset.CharsetDecoder charsetDecoderNewDecoder = java.nio.charset.Charset.forName(charsetName).newDecoder();
            java.nio.charset.CodingErrorAction codingErrorAction = java.nio.charset.CodingErrorAction.REPLACE;
            charsetDecoderNewDecoder.onMalformedInput(codingErrorAction);
            charsetDecoderNewDecoder.onUnmappableCharacter(codingErrorAction);
            charsetDecoderNewDecoder.replaceWith("�");
            return charsetDecoderNewDecoder.decode(text).toString();
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String toUpperCase(java.lang.String str) {
        try {
            return str.toUpperCase(java.util.Locale.getDefault());
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
