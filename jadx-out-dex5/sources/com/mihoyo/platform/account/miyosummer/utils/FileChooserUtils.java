package com.mihoyo.platform.account.miyosummer.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FileChooserUtils {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils INSTANCE = new com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils();
    private static final int REQUEST_IMAGE_CAPTURE = 310;
    private static final int REQUEST_IMAGE_PICK = 311;
    private static final int REQUEST_VIDEO_CAPTURE = 312;
    private static final int REQUEST_VIDEO_PICK = 313;

    @D60.m
    private static android.webkit.ValueCallback<android.net.Uri[]> mediaCallback;

    @D60.m
    private static android.net.Uri photoURI;

    private FileChooserUtils() {
    }

    private final void checkAlbumPermission(android.app.Activity activity, final kotlin.jvm.functions.Function0<Ky.N0> function0, final kotlin.jvm.functions.Function0<Ky.N0> function02) {
        com.mihoyo.platform.utilities.permissions.XPermissionV2Utils xPermissionV2Utils = com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.INSTANCE;
        if (xPermissionV2Utils.checkOrRequestPermission(activity, xPermissionV2Utils.compatForSingleMediaPermissionCN(activity, "android.permission.READ_EXTERNAL_STORAGE"), new com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo(false, com.mihoyo.platform.account.sdk.constant.Tips.USER_APPEAL_MEDIA_TIP, com.mihoyo.platform.account.sdk.constant.Tips.MEDIA_TITLE, com.mihoyo.platform.account.sdk.constant.Tips.USER_APPEAL_MEDIA_SETTING_TIP, "取消", com.mihoyo.platform.account.sdk.constant.Tips.AGREE, com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$checkAlbumPermission$permissionV2ShowInfo$1.INSTANCE), new com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback() { // from class: com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$checkAlbumPermission$granted$1
            @Override // com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback
            public void onFailure() {
                function02.invoke();
            }

            @Override // com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback
            public void onPermissionDenied() {
                function02.invoke();
            }

            @Override // com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback
            public void onPermissionGranted() {
                function0.invoke();
            }

            @Override // com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback
            public void onPermissionRejectRequest() {
                function02.invoke();
            }
        })) {
            function0.invoke();
        }
    }

    private final void checkCameraPermission(android.app.Activity activity, final kotlin.jvm.functions.Function0<Ky.N0> function0, final kotlin.jvm.functions.Function0<Ky.N0> function02) {
        if (com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.INSTANCE.checkOrRequestPermission(activity, "android.permission.CAMERA", new com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo(false, com.mihoyo.platform.account.sdk.constant.Tips.USER_APPEAL_CAMERA_TIP, com.mihoyo.platform.account.sdk.constant.Tips.CAMERA_TITLE, com.mihoyo.platform.account.sdk.constant.Tips.USER_APPEAL_CAMERA_SETTING_TIP, "取消", com.mihoyo.platform.account.sdk.constant.Tips.AGREE, com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$checkCameraPermission$permissionV2ShowInfo$1.INSTANCE), new com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback() { // from class: com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$checkCameraPermission$granted$1
            @Override // com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback
            public void onFailure() {
                function02.invoke();
            }

            @Override // com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback
            public void onPermissionDenied() {
                function02.invoke();
            }

            @Override // com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback
            public void onPermissionGranted() {
                function0.invoke();
            }

            @Override // com.mihoyo.platform.utilities.permissions.inner.IPermissionResultCallback
            public void onPermissionRejectRequest() {
                function02.invoke();
            }
        })) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealFileChooser$lambda$0(android.content.DialogInterface dialogInterface) {
        INSTANCE.releaseCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealFileChooser$lambda$1(android.app.Activity activity, android.content.DialogInterface dialogInterface, int i) {
        INSTANCE.checkCameraPermission(activity, new com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$dealFileChooser$2$1(activity), com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$dealFileChooser$2$2.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealFileChooser$lambda$2(android.app.Activity activity, android.content.DialogInterface dialogInterface, int i) {
        INSTANCE.checkAlbumPermission(activity, new com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$dealFileChooser$3$1(activity), com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$dealFileChooser$3$2.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealFileChooser$lambda$4(android.content.DialogInterface dialogInterface) {
        INSTANCE.releaseCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealFileChooser$lambda$5(android.app.Activity activity, android.content.DialogInterface dialogInterface, int i) {
        INSTANCE.checkCameraPermission(activity, new com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$dealFileChooser$6$1(activity), com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$dealFileChooser$6$2.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dealFileChooser$lambda$6(android.app.Activity activity, android.content.DialogInterface dialogInterface, int i) {
        INSTANCE.checkAlbumPermission(activity, new com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$dealFileChooser$7$1(activity), com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils$dealFileChooser$7$2.INSTANCE);
    }

    private final android.app.Activity getActivity(android.content.Context context) {
        while (context instanceof android.content.ContextWrapper) {
            if (context instanceof android.app.Activity) {
                return (android.app.Activity) context;
            }
            context = ((android.content.ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openAlbumPhoto(android.app.Activity activity) {
        android.content.Intent intent = new android.content.Intent("android.intent.action.PICK");
        intent.setType("image/*");
        activity.startActivityForResult(intent, REQUEST_IMAGE_PICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openAlbumVideo(android.app.Activity activity) {
        android.content.Intent intent = new android.content.Intent("android.intent.action.PICK");
        intent.setType("video/*");
        activity.startActivityForResult(intent, REQUEST_VIDEO_PICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openCameraPhoto(android.app.Activity activity) {
        java.io.File file;
        android.content.Intent intent = new android.content.Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(activity.getPackageManager()) == null) {
            releaseCallback();
            return;
        }
        try {
            java.lang.String str = "JPEG_" + new java.text.SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.getDefault()).format(new java.util.Date()) + "_.jpg";
            java.io.File externalFilesDir = activity.getExternalFilesDir(android.os.Environment.DIRECTORY_PICTURES);
            if (externalFilesDir == null) {
                externalFilesDir = activity.getFilesDir();
            }
            file = new java.io.File(externalFilesDir, str);
        } catch (java.lang.Exception unused) {
            releaseCallback();
            file = null;
        }
        if (file != null) {
            try {
                android.net.Uri uriForFile = androidx.core.content.FileProvider.getUriForFile(activity, activity.getPackageName() + ".miHoYo.porte.sdk.fileprovider", file);
                photoURI = uriForFile;
                intent.putExtra("output", uriForFile);
                activity.startActivityForResult(intent, REQUEST_IMAGE_CAPTURE);
            } catch (java.lang.Exception e) {
                e.printStackTrace();
                releaseCallback();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openCameraVideo(android.app.Activity activity) {
        android.content.Intent intent = new android.content.Intent("android.media.action.VIDEO_CAPTURE");
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivityForResult(intent, REQUEST_VIDEO_CAPTURE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseCallback() {
        android.webkit.ValueCallback<android.net.Uri[]> valueCallback = mediaCallback;
        if (valueCallback != null) {
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
            mediaCallback = null;
        }
    }

    public final boolean dealFileChooser(@D60.l android.content.Context context, @D60.m android.webkit.ValueCallback<android.net.Uri[]> valueCallback, @D60.l android.webkit.WebChromeClient.FileChooserParams fileChooserParams) {
        android.view.View decorView;
        android.view.View decorView2;
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(fileChooserParams, "fileChooserParams");
        mediaCallback = valueCallback;
        final android.app.Activity activity = getActivity(context);
        if (!(activity instanceof com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity)) {
            releaseCallback();
            return false;
        }
        java.lang.String[] acceptTypes = fileChooserParams.getAcceptTypes();
        kotlin.jvm.internal.K.o(acceptTypes, "acceptTypes");
        if (Ny.A.B8(acceptTypes, "image/*")) {
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(activity);
            builder.setTitle(com.mihoyo.platform.account.miyosummer.constant.Tips.IMAGE_CHOOSER_TITLE);
            builder.setOnCancelListener(new android.content.DialogInterface.OnCancelListener() { // from class: com.mihoyo.platform.account.miyosummer.utils.a
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(android.content.DialogInterface dialogInterface) {
                    com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils.dealFileChooser$lambda$0(dialogInterface);
                }
            });
            builder.setPositiveButton(com.mihoyo.platform.account.miyosummer.constant.Tips.CAMERA, new android.content.DialogInterface.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.utils.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                    com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils.dealFileChooser$lambda$1(activity, dialogInterface, i);
                }
            });
            builder.setNegativeButton(com.mihoyo.platform.account.miyosummer.constant.Tips.DOCUMENT, new android.content.DialogInterface.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.utils.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                    com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils.dealFileChooser$lambda$2(activity, dialogInterface, i);
                }
            });
            android.app.AlertDialog alertDialogCreate = builder.create();
            android.view.Window window = alertDialogCreate.getWindow();
            if (window != null && (decorView2 = window.getDecorView()) != null) {
                kotlin.jvm.internal.K.o(decorView2, "decorView");
                com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(decorView2);
            }
            alertDialogCreate.show();
            return true;
        }
        if (!Ny.A.B8(acceptTypes, "video/*")) {
            return false;
        }
        android.app.AlertDialog.Builder builder2 = new android.app.AlertDialog.Builder(activity);
        builder2.setTitle(com.mihoyo.platform.account.miyosummer.constant.Tips.VIDEO_CHOOSER_TITLE);
        builder2.setOnCancelListener(new android.content.DialogInterface.OnCancelListener() { // from class: com.mihoyo.platform.account.miyosummer.utils.d
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(android.content.DialogInterface dialogInterface) {
                com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils.dealFileChooser$lambda$4(dialogInterface);
            }
        });
        builder2.setPositiveButton(com.mihoyo.platform.account.miyosummer.constant.Tips.CAMERA, new android.content.DialogInterface.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.utils.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils.dealFileChooser$lambda$5(activity, dialogInterface, i);
            }
        });
        builder2.setNegativeButton(com.mihoyo.platform.account.miyosummer.constant.Tips.DOCUMENT, new android.content.DialogInterface.OnClickListener() { // from class: com.mihoyo.platform.account.miyosummer.utils.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.mihoyo.platform.account.miyosummer.utils.FileChooserUtils.dealFileChooser$lambda$6(activity, dialogInterface, i);
            }
        });
        android.app.AlertDialog alertDialogCreate2 = builder2.create();
        android.view.Window window2 = alertDialogCreate2.getWindow();
        if (window2 != null && (decorView = window2.getDecorView()) != null) {
            kotlin.jvm.internal.K.o(decorView, "decorView");
            com.mihoyo.platform.account.miyosummer.utils.ViewUtilsKt.disablePorteForceDark(decorView);
        }
        alertDialogCreate2.show();
        return true;
    }

    @D60.m
    public final android.webkit.ValueCallback<android.net.Uri[]> getMediaCallback() {
        return mediaCallback;
    }

    @D60.m
    public final android.net.Uri getPhotoURI() {
        return photoURI;
    }

    public final int getREQUEST_IMAGE_CAPTURE() {
        return REQUEST_IMAGE_CAPTURE;
    }

    public final int getREQUEST_IMAGE_PICK() {
        return REQUEST_IMAGE_PICK;
    }

    public final int getREQUEST_VIDEO_CAPTURE() {
        return REQUEST_VIDEO_CAPTURE;
    }

    public final int getREQUEST_VIDEO_PICK() {
        return REQUEST_VIDEO_PICK;
    }

    public final void setMediaCallback(@D60.m android.webkit.ValueCallback<android.net.Uri[]> valueCallback) {
        mediaCallback = valueCallback;
    }

    public final void setPhotoURI(@D60.m android.net.Uri uri) {
        photoURI = uri;
    }
}
