package com.mihoyo.router.compile.common.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ModuleMeta {

    @D60.l
    private final java.lang.String moduleContainerClazz;

    @D60.l
    private final java.lang.String moduleName;

    public ModuleMeta(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(str2, "moduleContainerClazz");
        this.moduleName = str;
        this.moduleContainerClazz = str2;
    }

    public static /* synthetic */ com.mihoyo.router.compile.common.bean.ModuleMeta copy$default(com.mihoyo.router.compile.common.bean.ModuleMeta moduleMeta, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = moduleMeta.moduleName;
        }
        if ((i & 2) != 0) {
            str2 = moduleMeta.moduleContainerClazz;
        }
        return moduleMeta.copy(str, str2);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.moduleName;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.moduleContainerClazz;
    }

    @D60.l
    public final com.mihoyo.router.compile.common.bean.ModuleMeta copy(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "moduleName");
        kotlin.jvm.internal.K.p(str2, "moduleContainerClazz");
        return new com.mihoyo.router.compile.common.bean.ModuleMeta(str, str2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.router.compile.common.bean.ModuleMeta)) {
            return false;
        }
        com.mihoyo.router.compile.common.bean.ModuleMeta moduleMeta = (com.mihoyo.router.compile.common.bean.ModuleMeta) obj;
        return kotlin.jvm.internal.K.g(this.moduleName, moduleMeta.moduleName) && kotlin.jvm.internal.K.g(this.moduleContainerClazz, moduleMeta.moduleContainerClazz);
    }

    @D60.l
    public final java.lang.String getModuleContainerClazz() {
        return this.moduleContainerClazz;
    }

    @D60.l
    public final java.lang.String getModuleName() {
        return this.moduleName;
    }

    public int hashCode() {
        return (this.moduleName.hashCode() * 31) + this.moduleContainerClazz.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "ModuleMeta(moduleName=" + this.moduleName + ", moduleContainerClazz=" + this.moduleContainerClazz + ')';
    }
}
