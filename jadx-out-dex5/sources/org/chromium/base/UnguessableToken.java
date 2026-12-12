package org.chromium.base;

@Lw.m
@Mw.d("base::android")
@com.google.errorprone.annotations.DoNotMock("This is a simple value object.")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UnguessableToken extends org.chromium.base.TokenBase implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<org.chromium.base.UnguessableToken> CREATOR = new org.chromium.base.UnguessableToken.a();
    public static int c;

    public class a implements android.os.Parcelable.Creator<org.chromium.base.UnguessableToken> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.chromium.base.UnguessableToken createFromParcel(android.os.Parcel source) {
            long j = source.readLong();
            long j2 = source.readLong();
            if (j == 0 || j2 == 0) {
                return null;
            }
            return new org.chromium.base.UnguessableToken(j, j2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public org.chromium.base.UnguessableToken[] newArray(int size) {
            return new org.chromium.base.UnguessableToken[size];
        }
    }

    public static org.chromium.base.UnguessableToken a() {
        int i = c;
        long j = i + 1;
        int i2 = i + 2;
        c = i2;
        return new org.chromium.base.UnguessableToken(j, i2);
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @internal.org.jni_zero.CalledByNative
    public final org.chromium.base.UnguessableToken parcelAndUnparcelForTesting() {
        android.os.Parcel parcelObtain = android.os.Parcel.obtain();
        writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        org.chromium.base.UnguessableToken unguessableTokenCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return unguessableTokenCreateFromParcel;
    }

    public java.lang.String toString() {
        return super.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int flags) {
        dest.writeLong(this.a);
        dest.writeLong(this.b);
    }

    @internal.org.jni_zero.CalledByNative
    public UnguessableToken(long high, long low) {
        super(high, low);
    }
}
