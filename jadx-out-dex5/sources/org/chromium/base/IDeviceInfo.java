package org.chromium.base;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class IDeviceInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<org.chromium.base.IDeviceInfo> CREATOR = new org.chromium.base.IDeviceInfo.a();
    public java.lang.String a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public int f = 0;
    public boolean g = false;
    public boolean h = false;

    public class a implements android.os.Parcelable.Creator<org.chromium.base.IDeviceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.chromium.base.IDeviceInfo createFromParcel(android.os.Parcel _aidl_source) {
            org.chromium.base.IDeviceInfo iDeviceInfo = new org.chromium.base.IDeviceInfo();
            iDeviceInfo.a(_aidl_source);
            return iDeviceInfo;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public org.chromium.base.IDeviceInfo[] newArray(int _aidl_size) {
            return new org.chromium.base.IDeviceInfo[_aidl_size];
        }
    }

    public final void a(android.os.Parcel _aidl_parcel) {
        int iDataPosition = _aidl_parcel.dataPosition();
        int i = _aidl_parcel.readInt();
        try {
            if (i < 4) {
                throw new android.os.BadParcelableException("Parcelable too small");
            }
            if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                this.a = _aidl_parcel.readString();
                if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                    this.b = _aidl_parcel.readInt() != 0;
                    if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                        this.c = _aidl_parcel.readInt() != 0;
                        if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                            this.d = _aidl_parcel.readInt() != 0;
                            if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                this.e = _aidl_parcel.readInt() != 0;
                                if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                    this.f = _aidl_parcel.readInt();
                                    if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                        this.g = _aidl_parcel.readInt() != 0;
                                        if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                            this.h = _aidl_parcel.readInt() != 0;
                                            if (iDataPosition > Integer.MAX_VALUE - i) {
                                                throw new android.os.BadParcelableException("Overflow in the size of parcelable");
                                            }
                                            _aidl_parcel.setDataPosition(iDataPosition + i);
                                            return;
                                        }
                                        if (iDataPosition > Integer.MAX_VALUE - i) {
                                            throw new android.os.BadParcelableException("Overflow in the size of parcelable");
                                        }
                                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                        throw new android.os.BadParcelableException("Overflow in the size of parcelable");
                                    }
                                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                    throw new android.os.BadParcelableException("Overflow in the size of parcelable");
                                }
                            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                                throw new android.os.BadParcelableException("Overflow in the size of parcelable");
                            }
                        } else if (iDataPosition > Integer.MAX_VALUE - i) {
                            throw new android.os.BadParcelableException("Overflow in the size of parcelable");
                        }
                    } else if (iDataPosition > Integer.MAX_VALUE - i) {
                        throw new android.os.BadParcelableException("Overflow in the size of parcelable");
                    }
                } else if (iDataPosition > Integer.MAX_VALUE - i) {
                    throw new android.os.BadParcelableException("Overflow in the size of parcelable");
                }
            } else if (iDataPosition > Integer.MAX_VALUE - i) {
                throw new android.os.BadParcelableException("Overflow in the size of parcelable");
            }
            _aidl_parcel.setDataPosition(iDataPosition + i);
        } catch (java.lang.Throwable th) {
            if (iDataPosition > Integer.MAX_VALUE - i) {
                throw new android.os.BadParcelableException("Overflow in the size of parcelable");
            }
            _aidl_parcel.setDataPosition(iDataPosition + i);
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        parcel.writeString(this.a);
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.d ? 1 : 0);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g ? 1 : 0);
        parcel.writeInt(this.h ? 1 : 0);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
