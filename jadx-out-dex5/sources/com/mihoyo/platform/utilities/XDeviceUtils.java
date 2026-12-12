package com.mihoyo.platform.utilities;

@kotlin.jvm.internal.r0({"SMAP\nXDeviceUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XDeviceUtils.kt\ncom/mihoyo/platform/utilities/XDeviceUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,914:1\n13579#2,2:915\n37#3,2:917\n1#4:919\n*S KotlinDebug\n*F\n+ 1 XDeviceUtils.kt\ncom/mihoyo/platform/utilities/XDeviceUtils\n*L\n75#1:915,2\n175#1:917,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class XDeviceUtils {

    @D60.l
    public static final com.mihoyo.platform.utilities.XDeviceUtils INSTANCE = new com.mihoyo.platform.utilities.XDeviceUtils();

    @D60.l
    private static final java.lang.String TAG = "XDeviceUtils";
    private static final int EXCEPTION_CODE = -99;
    private static int cachedIsRooted = EXCEPTION_CODE;

    @D60.l
    private static java.lang.String userSetDeviceName = "";

    private XDeviceUtils() {
    }

    public static /* synthetic */ java.lang.String getAndroidID$default(com.mihoyo.platform.utilities.XDeviceUtils xDeviceUtils, android.content.Context context, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return xDeviceUtils.getAndroidID(context, z);
    }

    public static /* synthetic */ java.lang.String getCpuModel$default(com.mihoyo.platform.utilities.XDeviceUtils xDeviceUtils, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = "hardware";
        }
        return xDeviceUtils.getCpuModel(str);
    }

    private final java.lang.String getCpuModelFromSystemProperties() {
        try {
            java.lang.Class<?> cls = java.lang.Class.forName("android.os.SystemProperties");
            java.lang.Object objInvoke = cls.getDeclaredMethod("get", java.lang.String.class, java.lang.String.class).invoke(cls, "ro.soc.model", "");
            kotlin.jvm.internal.K.n(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (java.lang.String) objInvoke;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return "";
        }
    }

    private final boolean isEmulatorByGoogle(android.content.Context context) {
        java.lang.String androidID$default = getAndroidID$default(this, context, false, 2, null);
        java.lang.String str = android.os.Build.PRODUCT;
        return kotlin.jvm.internal.K.g("sdk", str) || kotlin.jvm.internal.K.g("google_sdk", str) || androidID$default.length() == 0 || kotlin.jvm.internal.K.g(androidID$default, "unknown");
    }

    public final int getAPILevel() {
        return android.os.Build.VERSION.SDK_INT;
    }

    @D60.l
    @android.annotation.SuppressLint({"HardwareIds"})
    public final java.lang.String getAndroidID(@D60.l android.content.Context context, boolean z) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            java.lang.String string = android.provider.Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string != null && string.length() != 0) {
                kotlin.jvm.internal.K.o(string, "id");
                return string;
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
        }
        return z ? "" : "unknown";
    }

    public final long getAppInstallTimeDiff(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.content.pm.PackageManager packageManager = context.getPackageManager();
            kotlin.jvm.internal.K.o(packageManager, "context.packageManager");
            java.lang.String packageName = context.getPackageName();
            kotlin.jvm.internal.K.o(packageName, "context.packageName");
            android.content.pm.PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            kotlin.jvm.internal.K.o(packageInfo, "packageManager.getPackageInfo(packageName, 0)");
            return packageInfo.firstInstallTime;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return -99L;
        }
    }

    public final long getAppUpdateTimeDiff(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.content.pm.PackageManager packageManager = context.getPackageManager();
            kotlin.jvm.internal.K.o(packageManager, "context.packageManager");
            java.lang.String packageName = context.getPackageName();
            kotlin.jvm.internal.K.o(packageName, "context.packageName");
            android.content.pm.PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            kotlin.jvm.internal.K.o(packageInfo, "packageManager.getPackageInfo(packageName, 0)");
            return packageInfo.lastUpdateTime;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return -99L;
        }
    }

    public final int getBatteryChargingStatus(@D60.l android.content.Context context) {
        boolean z;
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.content.Intent intentRegisterReceiver = context.registerReceiver(null, new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED"));
            java.lang.Integer numValueOf = intentRegisterReceiver != null ? java.lang.Integer.valueOf(intentRegisterReceiver.getIntExtra("status", -1)) : null;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                z = true;
            } else {
                if (numValueOf != null && numValueOf.intValue() == 5) {
                    z = true;
                }
                z = false;
            }
            int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("plugged", 0) : 0;
            boolean z2 = intExtra == 2;
            boolean z3 = intExtra == 1;
            boolean z4 = intExtra == 4;
            if (!z) {
                return 1;
            }
            if (z2) {
                return 2;
            }
            if (z3) {
                return 3;
            }
            return z4 ? 4 : 0;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return 0;
        }
    }

    public final int getBatteryStatus(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            java.lang.Object systemService = context.getSystemService("batterymanager");
            android.os.BatteryManager batteryManager = systemService instanceof android.os.BatteryManager ? (android.os.BatteryManager) systemService : null;
            if (batteryManager != null) {
                return batteryManager.getIntProperty(4);
            }
            return -1;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return EXCEPTION_CODE;
        }
    }

    @D60.l
    public final java.lang.String getBoard() {
        java.lang.String str = android.os.Build.BOARD;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    public final long getBoot2NowTime() {
        return android.os.SystemClock.elapsedRealtime() / 1000;
    }

    public final int getBrightness(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.content.ContentResolver contentResolver = context.getContentResolver();
            kotlin.jvm.internal.K.o(contentResolver, "context.contentResolver");
            return android.provider.Settings.System.getInt(contentResolver, "screen_brightness");
        } catch (java.lang.Throwable unused) {
            return EXCEPTION_CODE;
        }
    }

    @D60.l
    public final java.lang.String getBuildHost() {
        java.lang.String str = android.os.Build.HOST;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getBuildTags() {
        java.lang.String str = android.os.Build.TAGS;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getBuildTime() {
        return java.lang.String.valueOf(android.os.Build.TIME);
    }

    @D60.l
    public final java.lang.String getBuildType() {
        java.lang.String str = android.os.Build.TYPE;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getBuildUser() {
        java.lang.String str = android.os.Build.USER;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getCPUType() {
        java.lang.String str = android.os.Build.CPU_ABI;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    public final int getCpuCores() {
        try {
            return java.lang.Runtime.getRuntime().availableProcessors();
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0048, code lost:
    
        r0 = r1[1];
     */
    @D60.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.String getCpuModel(@D60.l java.lang.String str) {
        java.lang.String strZ2;
        java.lang.String strZ22;
        kotlin.jvm.internal.K.p(str, "type");
        java.lang.String str2 = null;
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.FileReader("/proc/cpuinfo"));
            while (true) {
                java.lang.String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                java.util.Locale locale = java.util.Locale.ROOT;
                kotlin.jvm.internal.K.o(locale, R60.c.W1);
                java.lang.String lowerCase = line.toLowerCase(locale);
                kotlin.jvm.internal.K.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                java.lang.String[] strArr = (java.lang.String[]) new JA.v(":\\s+").r(lowerCase, 2).toArray(new java.lang.String[0]);
                if (JA.K.J2(strArr[0], str, false, 2, (java.lang.Object) null)) {
                    break;
                }
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
        }
        java.lang.String str3 = str2;
        java.lang.String cpuModelFromSystemProperties = getCpuModelFromSystemProperties();
        java.lang.String str4 = android.os.Build.HARDWARE;
        java.lang.String str5 = "";
        if (str3 == null || (strZ2 = JA.K.z2(str3, "|", "", false, 4, (java.lang.Object) null)) == null) {
            strZ2 = "";
        }
        java.lang.String strZ23 = JA.K.z2(cpuModelFromSystemProperties, "|", "", false, 4, (java.lang.Object) null);
        if (strZ23 == null) {
            strZ23 = "";
        }
        if (str4 != null && (strZ22 = JA.K.z2(str4, "|", "", false, 4, (java.lang.Object) null)) != null) {
            str5 = strZ22;
        }
        return strZ2 + '|' + strZ23 + '|' + str5;
    }

    @D60.l
    public final java.lang.String getDeviceBootLoaderVersion() {
        java.lang.String str = android.os.Build.BOOTLOADER;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getDeviceBrand() {
        java.lang.String str = android.os.Build.BRAND;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getDeviceInternalVersion() {
        java.lang.String str = android.os.Build.DISPLAY;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getDeviceManufacturer() {
        java.lang.String str = android.os.Build.MANUFACTURER;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getDeviceModel() {
        java.lang.String str = android.os.Build.MODEL;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getDeviceName(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        if (userSetDeviceName.length() > 0) {
            return userSetDeviceName;
        }
        try {
            java.lang.String string = android.os.Build.VERSION.SDK_INT > 31 ? android.provider.Settings.Global.getString(context.getContentResolver(), "device_name") : android.provider.Settings.Secure.getString(context.getContentResolver(), "bluetooth_name");
            if (android.text.TextUtils.isEmpty(string)) {
                string = "unknown";
            }
            kotlin.jvm.internal.K.o(string, "name");
            return string;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return "unknown";
        }
    }

    @D60.l
    public final java.lang.String getDeviceType() {
        java.lang.String str = android.os.Build.DEVICE;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getDeviceVersion() {
        java.lang.String str = android.os.Build.VERSION.RELEASE;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    public final float getFontScalePercent(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return context.getResources().getConfiguration().fontScale;
    }

    @D60.l
    public final java.lang.String getHardware() {
        java.lang.String str = android.os.Build.HARDWARE;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    public final long getJavaHeapMemRemaining() {
        try {
            long jMaxMemory = java.lang.Runtime.getRuntime().maxMemory();
            android.os.Debug.MemoryInfo memoryInfo = new android.os.Debug.MemoryInfo();
            android.os.Debug.getMemoryInfo(memoryInfo);
            java.lang.String memoryStat = memoryInfo.getMemoryStat("summary.java-heap");
            kotlin.jvm.internal.K.o(memoryStat, "info.getMemoryStat(\"summary.java-heap\")");
            java.lang.Long lR1 = JA.J.r1(memoryStat);
            return jMaxMemory - ((lR1 != null ? lR1.longValue() : 0L) * 1024);
        } catch (java.lang.Throwable unused) {
            return -99L;
        }
    }

    @D60.l
    public final java.lang.String getManufacturerOSVersion(@D60.l android.content.Context context) throws java.io.IOException {
        kotlin.jvm.internal.K.p(context, "context");
        java.lang.String lowerCase = getDeviceManufacturer().toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.K.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (kotlin.jvm.internal.K.g(lowerCase, "huawei")) {
            try {
                java.lang.String str = context.getPackageManager().getPackageInfo("com.huawei.hwid", 0).versionName;
                return str == null ? "" : str;
            } catch (java.lang.Throwable unused) {
                return "";
            }
        }
        if (!kotlin.jvm.internal.K.g(lowerCase, "xiaomi")) {
            return "unknown";
        }
        java.lang.String systemProperty = getSystemProperty("ro.miui.ui.version.name");
        return systemProperty == null ? "" : systemProperty;
    }

    @D60.l
    public final java.lang.String getNetworkType(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                android.net.NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                android.net.Network[] allNetworks = connectivityManager.getAllNetworks();
                kotlin.jvm.internal.K.o(allNetworks, "cm.allNetworks");
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    return "other";
                }
                for (android.net.Network network : allNetworks) {
                    android.net.NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null) {
                        if (networkCapabilities.hasTransport(1)) {
                            return "WiFi";
                        }
                        if (networkCapabilities.hasTransport(0)) {
                            java.lang.Integer numValueOf = activeNetworkInfo != null ? java.lang.Integer.valueOf(activeNetworkInfo.getSubtype()) : null;
                            if (numValueOf != null && numValueOf.intValue() == 1) {
                                return "2G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                return "2G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 4) {
                                return "2G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 7) {
                                return "2G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 11) {
                                return "2G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 16) {
                                return "2G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 3) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 5) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 6) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 8) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 9) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 10) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 12) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 14) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 15) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 17) {
                                return "3G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 13) {
                                return "4G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 18) {
                                return "4G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 19) {
                                return "4G";
                            }
                            if (numValueOf != null && numValueOf.intValue() == 20) {
                                return "5G";
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
        }
        return "other";
    }

    @D60.l
    public final java.lang.String getOperatorType(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.telephony.TelephonyManager telephonyManager = (android.telephony.TelephonyManager) context.getSystemService("phone");
            java.lang.String simOperator = telephonyManager != null ? telephonyManager.getSimOperator() : null;
            if (android.text.TextUtils.isEmpty(simOperator)) {
                return "unknown";
            }
            if (!"46001".equals(simOperator) && !"46006".equals(simOperator) && !"46009".equals(simOperator)) {
                if (!"46000".equals(simOperator) && !"46002".equals(simOperator) && !"46004".equals(simOperator) && !"46007".equals(simOperator)) {
                    if (!"46003".equals(simOperator) && !"46005".equals(simOperator)) {
                        if (!"46011".equals(simOperator)) {
                            return "unknown";
                        }
                    }
                    return "中国电信";
                }
                return "中国移动";
            }
            return "中国联通";
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return "unknown";
        }
    }

    public final int getPhoneRingMode(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            java.lang.Object systemService = context.getSystemService("audio");
            android.media.AudioManager audioManager = systemService instanceof android.media.AudioManager ? (android.media.AudioManager) systemService : null;
            if (audioManager != null) {
                return audioManager.getRingerMode();
            }
            return -1;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return EXCEPTION_CODE;
        }
    }

    @D60.l
    public final java.lang.String getProductName() {
        java.lang.String str = android.os.Build.PRODUCT;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    public final long getRamSpaceRemaining(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.app.ActivityManager activityManager = (android.app.ActivityManager) context.getSystemService("activity");
            android.app.ActivityManager.MemoryInfo memoryInfo = new android.app.ActivityManager.MemoryInfo();
            if (activityManager == null) {
                return -99L;
            }
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.availMem;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return -99L;
        }
    }

    public final long getRomSpaceRemaining() {
        try {
            return android.os.Environment.getDataDirectory().getFreeSpace();
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return -99L;
        }
    }

    public final long getSDCardAvailableSize() {
        try {
            if (!kotlin.jvm.internal.K.g("mounted", android.os.Environment.getExternalStorageState())) {
                return -99L;
            }
            android.os.StatFs statFs = new android.os.StatFs(android.os.Environment.getExternalStorageDirectory().getPath());
            return (statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong()) / 1048576;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return -99L;
        }
    }

    public final long getSDCardTotalSize() {
        try {
            if (!kotlin.jvm.internal.K.g("mounted", android.os.Environment.getExternalStorageState())) {
                return -99L;
            }
            android.os.StatFs statFs = new android.os.StatFs(android.os.Environment.getExternalStorageDirectory().getPath());
            return (statFs.getBlockSizeLong() * statFs.getBlockCountLong()) / 1048576;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return -99L;
        }
    }

    public final int getScreenResolutionX(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public final int getScreenResolutionY(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    @D60.l
    public final java.lang.String getSerial() {
        java.lang.String str = android.os.Build.SERIAL;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    public final int getSimCardState(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            java.lang.Object systemService = context.getSystemService("phone");
            android.telephony.TelephonyManager telephonyManager = systemService instanceof android.telephony.TelephonyManager ? (android.telephony.TelephonyManager) systemService : null;
            if (telephonyManager != null) {
                return telephonyManager.getSimState();
            }
            return -1;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return EXCEPTION_CODE;
        }
    }

    @D60.m
    public final java.lang.String getSystemProperty(@D60.l java.lang.String str) throws java.io.IOException {
        java.lang.String str2;
        kotlin.jvm.internal.K.p(str, "name");
        java.io.BufferedReader bufferedReader = null;
        java.lang.String line = null;
        try {
            java.io.BufferedReader bufferedReader2 = new java.io.BufferedReader(new java.io.InputStreamReader(java.lang.Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                line = bufferedReader2.readLine();
                bufferedReader2.close();
                bufferedReader2.close();
                return line;
            } catch (java.lang.Throwable unused) {
                str2 = line;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                return str2;
            }
        } catch (java.lang.Throwable unused2) {
            str2 = null;
        }
    }

    public final long getTotalRamSpace(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.app.ActivityManager activityManager = (android.app.ActivityManager) context.getSystemService("activity");
            android.app.ActivityManager.MemoryInfo memoryInfo = new android.app.ActivityManager.MemoryInfo();
            if (activityManager == null) {
                return -99L;
            }
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo.totalMem;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return -99L;
        }
    }

    public final long getTotalRomSpace() {
        try {
            return android.os.Environment.getDataDirectory().getTotalSpace();
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return -99L;
        }
    }

    @D60.l
    public final java.lang.String getUiModeType(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            java.lang.Object systemService = context.getSystemService("uimode");
            android.app.UiModeManager uiModeManager = systemService instanceof android.app.UiModeManager ? (android.app.UiModeManager) systemService : null;
            java.lang.Integer numValueOf = uiModeManager != null ? java.lang.Integer.valueOf(uiModeManager.getCurrentModeType()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return "UI_MODE_TYPE_UNDEFINED";
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                return "UI_MODE_TYPE_NORMAL";
            }
            if (numValueOf != null && numValueOf.intValue() == 2) {
                return "UI_MODE_TYPE_DESK";
            }
            if (numValueOf != null && numValueOf.intValue() == 3) {
                return "UI_MODE_TYPE_CAR";
            }
            if (numValueOf != null && numValueOf.intValue() == 4) {
                return "UI_MODE_TYPE_TELEVISION";
            }
            if (numValueOf != null && numValueOf.intValue() == 5) {
                return "UI_MODE_TYPE_APPLIANCE";
            }
            if (numValueOf != null && numValueOf.intValue() == 6) {
                return "UI_MODE_TYPE_WATCH";
            }
            return numValueOf == null ? "unknown" : numValueOf.intValue() == 7 ? "UI_MODE_TYPE_VR_HEADSET" : "unknown";
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return "unknown";
        }
    }

    @D60.l
    public final java.lang.String getVersionCodeName() {
        java.lang.String str = android.os.Build.VERSION.CODENAME;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "unknown" : str;
    }

    @D60.l
    public final java.lang.String getVolumePercent(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.media.AudioManager audioManager = (android.media.AudioManager) context.getSystemService("audio");
            return audioManager != null ? java.lang.String.valueOf(audioManager.getStreamVolume(1)) : "unknown";
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return "unknown";
        }
    }

    public final int hasOpenDebugMode(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            return android.provider.Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0 ? 1 : 0;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return EXCEPTION_CODE;
        }
    }

    public final int hasPhysicalButtons(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            return (android.view.ViewConfiguration.get(context).hasPermanentMenuKey() && android.view.KeyCharacterMap.deviceHasKey(4)) ? 1 : 0;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return EXCEPTION_CODE;
        }
    }

    public final int isAirplaneModeOn(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            return android.provider.Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 1 : 0;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return EXCEPTION_CODE;
        }
    }

    public final int isEmulator(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            java.lang.String str = android.os.Build.FINGERPRINT;
            kotlin.jvm.internal.K.o(str, "FINGERPRINT");
            if (JA.K.J2(str, "generic", false, 2, (java.lang.Object) null)) {
                return 1;
            }
            kotlin.jvm.internal.K.o(str, "FINGERPRINT");
            java.util.Locale locale = java.util.Locale.getDefault();
            kotlin.jvm.internal.K.o(locale, "getDefault()");
            java.lang.String lowerCase = str.toLowerCase(locale);
            kotlin.jvm.internal.K.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (JA.P.n3(lowerCase, "vbox", false, 2, (java.lang.Object) null)) {
                return 1;
            }
            kotlin.jvm.internal.K.o(str, "FINGERPRINT");
            java.util.Locale locale2 = java.util.Locale.getDefault();
            kotlin.jvm.internal.K.o(locale2, "getDefault()");
            java.lang.String lowerCase2 = str.toLowerCase(locale2);
            kotlin.jvm.internal.K.o(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (JA.P.n3(lowerCase2, "test-keys", false, 2, (java.lang.Object) null)) {
                return 1;
            }
            java.lang.String str2 = android.os.Build.MODEL;
            kotlin.jvm.internal.K.o(str2, "MODEL");
            if (JA.P.n3(str2, "google_sdk", false, 2, (java.lang.Object) null)) {
                return 1;
            }
            kotlin.jvm.internal.K.o(str2, "MODEL");
            if (JA.P.n3(str2, "Emulator", false, 2, (java.lang.Object) null)) {
                return 1;
            }
            kotlin.jvm.internal.K.o(str2, "MODEL");
            if (JA.P.n3(str2, "Android SDK built for x86", false, 2, (java.lang.Object) null)) {
                return 1;
            }
            java.lang.String str3 = android.os.Build.MANUFACTURER;
            kotlin.jvm.internal.K.o(str3, "MANUFACTURER");
            if (JA.P.n3(str3, "Genymotion", false, 2, (java.lang.Object) null)) {
                return 1;
            }
            java.lang.String str4 = android.os.Build.BRAND;
            kotlin.jvm.internal.K.o(str4, "BRAND");
            if (JA.K.J2(str4, "generic", false, 2, (java.lang.Object) null)) {
                java.lang.String str5 = android.os.Build.DEVICE;
                kotlin.jvm.internal.K.o(str5, "DEVICE");
                if (JA.K.J2(str5, "generic", false, 2, (java.lang.Object) null)) {
                    return 1;
                }
            }
            if (kotlin.jvm.internal.K.g("google_sdk", android.os.Build.PRODUCT)) {
                return 1;
            }
            java.lang.Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            java.lang.Object objInvoke = clsLoadClass.getMethod("get", java.lang.String.class).invoke(clsLoadClass, "ro.kernel.qemu");
            return android.text.TextUtils.equals(objInvoke != null ? objInvoke.toString() : null, "1") ? 1 : 0;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return EXCEPTION_CODE;
        }
    }

    public final int isMockLocationEnabled(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            return android.provider.Settings.Secure.getInt(context.getContentResolver(), "mock_location", 0) != 0 ? 1 : 0;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return EXCEPTION_CODE;
        }
    }

    public final int isProxy() {
        try {
            return (java.lang.System.getProperty("http.proxyHost") == null && java.lang.System.getProperty("https.proxyHost") == null) ? 0 : 1;
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
            return EXCEPTION_CODE;
        }
    }

    public final int isRooted(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        int i = cachedIsRooted;
        if (i != EXCEPTION_CODE) {
            return i;
        }
        try {
            boolean zIsEmulatorByGoogle = isEmulatorByGoogle(context);
            java.lang.String str = android.os.Build.TAGS;
            int i2 = 0;
            if ((zIsEmulatorByGoogle || str == null || !JA.P.n3(str, "test-keys", false, 2, (java.lang.Object) null)) && !new java.io.File("/system/app/Superuser.apk").exists()) {
                java.io.File file = new java.io.File("/system/xbin/su");
                java.io.File file2 = new java.io.File("/system/bin/su");
                if (!zIsEmulatorByGoogle && (file.exists() || file2.exists())) {
                    i2 = 1;
                }
                cachedIsRooted = i2;
            } else {
                cachedIsRooted = 1;
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.w(TAG, Ky.q.i(th));
        }
        return cachedIsRooted;
    }

    public final int isTabletDevice(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3 ? 1 : 0;
    }

    public final void setDeviceName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "name");
        userSetDeviceName = str;
    }
}
