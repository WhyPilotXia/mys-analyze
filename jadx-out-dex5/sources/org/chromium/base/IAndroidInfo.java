package org.chromium.base;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class IAndroidInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<org.chromium.base.IAndroidInfo> CREATOR = new org.chromium.base.IAndroidInfo.a();
    public java.lang.String a;
    public java.lang.String b;
    public java.lang.String c;
    public java.lang.String d;
    public java.lang.String e;
    public java.lang.String f;
    public java.lang.String g;
    public java.lang.String h;
    public java.lang.String i;
    public java.lang.String k;
    public java.lang.String l;
    public java.lang.String n;
    public java.lang.String o;
    public java.lang.String p;
    public boolean j = false;
    public int m = 0;

    public class a implements android.os.Parcelable.Creator<org.chromium.base.IAndroidInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.chromium.base.IAndroidInfo createFromParcel(android.os.Parcel _aidl_source) {
            org.chromium.base.IAndroidInfo iAndroidInfo = new org.chromium.base.IAndroidInfo();
            iAndroidInfo.a(_aidl_source);
            return iAndroidInfo;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public org.chromium.base.IAndroidInfo[] newArray(int _aidl_size) {
            return new org.chromium.base.IAndroidInfo[_aidl_size];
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
                    this.b = _aidl_parcel.readString();
                    if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                        this.c = _aidl_parcel.readString();
                        if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                            this.d = _aidl_parcel.readString();
                            if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                this.e = _aidl_parcel.readString();
                                if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                    this.f = _aidl_parcel.readString();
                                    if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                        this.g = _aidl_parcel.readString();
                                        if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                            this.h = _aidl_parcel.readString();
                                            if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                                this.i = _aidl_parcel.readString();
                                                if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                                    this.j = _aidl_parcel.readInt() != 0;
                                                    if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                                        this.k = _aidl_parcel.readString();
                                                        if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                                            this.l = _aidl_parcel.readString();
                                                            if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                                                this.m = _aidl_parcel.readInt();
                                                                if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                                                    this.n = _aidl_parcel.readString();
                                                                    if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                                                        this.o = _aidl_parcel.readString();
                                                                        if (_aidl_parcel.dataPosition() - iDataPosition < i) {
                                                                            this.p = _aidl_parcel.readString();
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
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeInt(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        int iDataPosition2 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition2 - iDataPosition);
        parcel.setDataPosition(iDataPosition2);
    }
}
