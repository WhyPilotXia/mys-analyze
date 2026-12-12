package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
abstract class b {
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0069: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:29:0x0069 */
    public static byte[] a(java.lang.String str) throws java.lang.Throwable {
        java.net.HttpURLConnection httpURLConnection;
        java.io.InputStream inputStream;
        java.io.InputStream inputStream2;
        byte[] bArrReadFile = org.libpag.PAGDiskCache.ReadFile(str);
        if (bArrReadFile != null && bArrReadFile.length > 0) {
            return bArrReadFile;
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.InputStream inputStream3 = null;
        try {
            try {
                httpURLConnection = (java.net.HttpURLConnection) new java.net.URL(str).openConnection();
            } catch (java.lang.Throwable th) {
                th = th;
                inputStream3 = inputStream2;
            }
            try {
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode / 100 != 2) {
                    android.util.Log.e("NetworkFetcher", "Error: HTTP response code " + responseCode);
                    try {
                        byteArrayOutputStream.close();
                    } catch (java.lang.Exception e) {
                        e.printStackTrace();
                    }
                    httpURLConnection.disconnect();
                    return null;
                }
                inputStream = httpURLConnection.getInputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    org.libpag.PAGDiskCache.WriteFile(str, byteArray);
                    try {
                        inputStream.close();
                    } catch (java.lang.Exception e2) {
                        e2.printStackTrace();
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (java.lang.Exception e3) {
                        e3.printStackTrace();
                    }
                    httpURLConnection.disconnect();
                    return byteArray;
                } catch (java.io.IOException e4) {
                    e = e4;
                    android.util.Log.e("NetworkFetcher", "Error: " + e.getMessage());
                    e.printStackTrace();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (java.lang.Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (java.lang.Exception e6) {
                        e6.printStackTrace();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
            } catch (java.io.IOException e7) {
                e = e7;
                inputStream = null;
            } catch (java.lang.Throwable th2) {
                th = th2;
                if (inputStream3 != null) {
                    try {
                        inputStream3.close();
                    } catch (java.lang.Exception e8) {
                        e8.printStackTrace();
                    }
                }
                try {
                    byteArrayOutputStream.close();
                } catch (java.lang.Exception e9) {
                    e9.printStackTrace();
                }
                if (httpURLConnection == null) {
                    throw th;
                }
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (java.io.IOException e10) {
            e = e10;
            httpURLConnection = null;
            inputStream = null;
        } catch (java.lang.Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
    }
}
