package com.mihoyo.platform.oaidkit.util;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FileUtil {

    @D60.l
    public static final com.mihoyo.platform.oaidkit.util.FileUtil INSTANCE = new com.mihoyo.platform.oaidkit.util.FileUtil();

    private FileUtil() {
    }

    @kz.n
    @D60.l
    public static final java.lang.String readCert(@D60.l android.content.Context context, @D60.l java.lang.String str) throws java.io.IOException {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "name");
        java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(context.getAssets().open(str)));
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            java.lang.String line = bufferedReader.readLine();
            if (line == null) {
                java.lang.String string = sb.toString();
                kotlin.jvm.internal.K.o(string, "sb.toString()");
                return string;
            }
            sb.append(line);
            sb.append('\n');
        }
    }
}
