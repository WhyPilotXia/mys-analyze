package org.greenrobot.greendao.converter;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface PropertyConverter<P, D> {
    D convertToDatabaseValue(P p);

    P convertToEntityProperty(D d);
}
