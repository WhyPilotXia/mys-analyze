package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class EncryptedSharedPreferences implements android.content.SharedPreferences {

    @D60.l
    public static final com.mihoyo.platform.utilities.EncryptedSharedPreferences.Companion Companion = new com.mihoyo.platform.utilities.EncryptedSharedPreferences.Companion(null);

    @D60.l
    private final android.content.SharedPreferences innerSP;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.m
        public final android.content.SharedPreferences create(@D60.l android.content.Context context, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(context, "applicationContext");
            kotlin.jvm.internal.K.p(str, "fileName");
            android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
            if (sharedPreferences == null) {
                return null;
            }
            return new com.mihoyo.platform.utilities.EncryptedSharedPreferences(sharedPreferences, defaultConstructorMarker);
        }

        private Companion() {
        }
    }

    public static final class Editor implements android.content.SharedPreferences.Editor {

        @D60.l
        private final android.content.SharedPreferences.Editor editor;

        public Editor(@D60.l android.content.SharedPreferences.Editor editor) {
            kotlin.jvm.internal.K.p(editor, "editor");
            this.editor = editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.editor.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        @D60.l
        public android.content.SharedPreferences.Editor clear() {
            android.content.SharedPreferences.Editor editorClear = this.editor.clear();
            kotlin.jvm.internal.K.o(editorClear, "editor.clear()");
            return editorClear;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.editor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        @D60.l
        public android.content.SharedPreferences.Editor putBoolean(@D60.l java.lang.String str, boolean z) {
            kotlin.jvm.internal.K.p(str, "key");
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @D60.l
        public android.content.SharedPreferences.Editor putFloat(@D60.l java.lang.String str, float f) {
            kotlin.jvm.internal.K.p(str, "key");
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @D60.l
        public android.content.SharedPreferences.Editor putInt(@D60.l java.lang.String str, int i) {
            kotlin.jvm.internal.K.p(str, "key");
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @D60.l
        public android.content.SharedPreferences.Editor putLong(@D60.l java.lang.String str, long j) {
            kotlin.jvm.internal.K.p(str, "key");
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @D60.l
        public android.content.SharedPreferences.Editor putString(@D60.l java.lang.String str, @D60.m java.lang.String str2) {
            kotlin.jvm.internal.K.p(str, "key");
            android.content.SharedPreferences.Editor editorPutString = this.editor.putString(com.combosdk.support.base.utils.CryptoUtils.AESEncrypt(str), com.combosdk.support.base.utils.CryptoUtils.AESEncrypt(str2));
            kotlin.jvm.internal.K.o(editorPutString, "editor.putString(encryptedKey, encryptedValue)");
            return editorPutString;
        }

        @Override // android.content.SharedPreferences.Editor
        @D60.l
        public android.content.SharedPreferences.Editor putStringSet(@D60.l java.lang.String str, @D60.m java.util.Set<java.lang.String> set) {
            kotlin.jvm.internal.K.p(str, "key");
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @D60.l
        public android.content.SharedPreferences.Editor remove(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "key");
            android.content.SharedPreferences.Editor editorRemove = this.editor.remove(com.combosdk.support.base.utils.CryptoUtils.AESEncrypt(str));
            kotlin.jvm.internal.K.o(editorRemove, "editor.remove(encryptedKey)");
            return editorRemove;
        }
    }

    public /* synthetic */ EncryptedSharedPreferences(android.content.SharedPreferences sharedPreferences, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences);
    }

    @Override // android.content.SharedPreferences
    public boolean contains(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        return this.innerSP.contains(com.combosdk.support.base.utils.CryptoUtils.AESEncrypt(str));
    }

    @Override // android.content.SharedPreferences
    @D60.l
    public android.content.SharedPreferences.Editor edit() {
        android.content.SharedPreferences.Editor editorEdit = this.innerSP.edit();
        kotlin.jvm.internal.K.o(editorEdit, "innerSP.edit()");
        return new com.mihoyo.platform.utilities.EncryptedSharedPreferences.Editor(editorEdit);
    }

    @Override // android.content.SharedPreferences
    @D60.m
    public java.util.Map<java.lang.String, ?> getAll() {
        return null;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(@D60.l java.lang.String str, boolean z) {
        kotlin.jvm.internal.K.p(str, "key");
        return false;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(@D60.l java.lang.String str, float f) {
        kotlin.jvm.internal.K.p(str, "key");
        return 0.0f;
    }

    @Override // android.content.SharedPreferences
    public int getInt(@D60.l java.lang.String str, int i) {
        kotlin.jvm.internal.K.p(str, "key");
        return 0;
    }

    @Override // android.content.SharedPreferences
    public long getLong(@D60.l java.lang.String str, long j) {
        kotlin.jvm.internal.K.p(str, "key");
        return 0L;
    }

    @Override // android.content.SharedPreferences
    @D60.m
    public java.lang.String getString(@D60.l java.lang.String str, @D60.m java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "key");
        java.lang.String string = this.innerSP.getString(com.combosdk.support.base.utils.CryptoUtils.AESEncrypt(str), null);
        return string == null ? str2 : com.combosdk.support.base.utils.CryptoUtils.AESDecrypt(string);
    }

    @Override // android.content.SharedPreferences
    @D60.m
    public java.util.Set<java.lang.String> getStringSet(@D60.m java.lang.String str, @D60.m java.util.Set<java.lang.String> set) {
        return null;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(@D60.l android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        kotlin.jvm.internal.K.p(onSharedPreferenceChangeListener, "listener");
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(@D60.l android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        kotlin.jvm.internal.K.p(onSharedPreferenceChangeListener, "listener");
    }

    private EncryptedSharedPreferences(android.content.SharedPreferences sharedPreferences) {
        this.innerSP = sharedPreferences;
    }
}
