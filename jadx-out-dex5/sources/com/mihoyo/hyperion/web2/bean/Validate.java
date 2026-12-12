package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class Validate {
    public static final int $stable = 0;
    private final boolean hasDuplicateVideo;
    private final boolean hasErrorImg;
    private final boolean isEmpty;

    public Validate() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ com.mihoyo.hyperion.web2.bean.Validate copy$default(com.mihoyo.hyperion.web2.bean.Validate validate, boolean z, boolean z2, boolean z3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = validate.isEmpty;
        }
        if ((i & 2) != 0) {
            z2 = validate.hasErrorImg;
        }
        if ((i & 4) != 0) {
            z3 = validate.hasDuplicateVideo;
        }
        return validate.copy(z, z2, z3);
    }

    public final boolean component1() {
        return this.isEmpty;
    }

    public final boolean component2() {
        return this.hasErrorImg;
    }

    public final boolean component3() {
        return this.hasDuplicateVideo;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.Validate copy(boolean z, boolean z2, boolean z3) {
        return new com.mihoyo.hyperion.web2.bean.Validate(z, z2, z3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.Validate)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.Validate validate = (com.mihoyo.hyperion.web2.bean.Validate) obj;
        return this.isEmpty == validate.isEmpty && this.hasErrorImg == validate.hasErrorImg && this.hasDuplicateVideo == validate.hasDuplicateVideo;
    }

    public final boolean getHasDuplicateVideo() {
        return this.hasDuplicateVideo;
    }

    public final boolean getHasErrorImg() {
        return this.hasErrorImg;
    }

    public int hashCode() {
        return (((java.lang.Boolean.hashCode(this.isEmpty) * 31) + java.lang.Boolean.hashCode(this.hasErrorImg)) * 31) + java.lang.Boolean.hashCode(this.hasDuplicateVideo);
    }

    public final boolean isEmpty() {
        return this.isEmpty;
    }

    @D60.l
    public java.lang.String toString() {
        return "Validate(isEmpty=" + this.isEmpty + ", hasErrorImg=" + this.hasErrorImg + ", hasDuplicateVideo=" + this.hasDuplicateVideo + ")";
    }

    public Validate(boolean z, boolean z2, boolean z3) {
        this.isEmpty = z;
        this.hasErrorImg = z2;
        this.hasDuplicateVideo = z3;
    }

    public /* synthetic */ Validate(boolean z, boolean z2, boolean z3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }
}
