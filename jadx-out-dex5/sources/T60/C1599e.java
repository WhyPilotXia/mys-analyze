package t60;

/* renamed from: t60.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1599e implements java.util.Comparator<java.time.Instant> {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(java.time.Instant instant, java.time.Instant instant2) {
        return b(instant, instant2, false);
    }

    public int b(java.time.Instant instant, java.time.Instant instant2, boolean z) {
        int iCompare = java.lang.Long.compare(instant.getEpochSecond(), instant2.getEpochSecond());
        if (iCompare != 0) {
            return iCompare;
        }
        int nano = instant.getNano();
        int nano2 = instant2.getNano();
        if (z || nano == 0 || nano2 == 0) {
            return 0;
        }
        if (nano != nano2) {
            int i = nano % 1000000;
            int i2 = nano2 % 1000000;
            if (i == 0) {
                nano2 -= i2;
            } else if (i2 == 0) {
                nano -= i;
            } else {
                int i3 = nano % 1000;
                int i4 = nano2 % 1000;
                if (i3 == 0) {
                    nano2 -= i4;
                } else if (i4 == 0) {
                    nano -= i3;
                }
            }
        }
        return java.lang.Integer.compare(nano, nano2);
    }
}
