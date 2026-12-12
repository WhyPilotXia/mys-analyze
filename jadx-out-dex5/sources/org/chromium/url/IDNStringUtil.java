package org.chromium.url;

@Lw.m
@Mw.d("url::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class IDNStringUtil {
    @internal.org.jni_zero.CalledByNative
    public static java.lang.String idnToASCII(java.lang.String src) {
        try {
            return java.net.IDN.toASCII(src, 2);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
