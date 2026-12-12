package U60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public static java.util.List<java.lang.Integer> a(java.util.List<java.lang.Integer> list, int i) {
        int iIntValue;
        int iRgb;
        if (i <= 0) {
            return list;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            java.lang.Integer num = list.get(i2);
            int iIntValue2 = num.intValue();
            if (i2 == list.size() - 1 || iIntValue2 == (iIntValue = list.get(i2 + 1).intValue())) {
                arrayList.add(num);
            } else {
                int i3 = i + 1;
                for (int i4 = 0; i4 < i3; i4++) {
                    float f = i4 / i3;
                    if (iIntValue2 == iIntValue) {
                        iRgb = iIntValue2;
                    } else {
                        float f2 = 1.0f - f;
                        iRgb = android.graphics.Color.rgb((int) ((android.graphics.Color.red(iIntValue) * f) + (android.graphics.Color.red(iIntValue2) * f2)), (int) ((android.graphics.Color.green(iIntValue) * f) + (android.graphics.Color.green(iIntValue2) * f2)), (int) ((android.graphics.Color.blue(iIntValue) * f) + (android.graphics.Color.blue(iIntValue2) * f2)));
                    }
                    arrayList.add(java.lang.Integer.valueOf(iRgb));
                }
            }
        }
        return arrayList;
    }
}
