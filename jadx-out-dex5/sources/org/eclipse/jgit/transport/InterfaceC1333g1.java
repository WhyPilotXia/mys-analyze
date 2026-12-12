package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.g1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC1333g1 {
    public static final org.eclipse.jgit.transport.InterfaceC1333g1.b a = new org.eclipse.jgit.transport.InterfaceC1333g1.a();

    /* renamed from: org.eclipse.jgit.transport.g1$a */
    public class a implements org.eclipse.jgit.transport.InterfaceC1333g1.b {
        @Override // org.eclipse.jgit.transport.InterfaceC1333g1.b
        public java.util.List<java.lang.String> a(java.lang.String str) {
            return java.util.Collections.emptyList();
        }

        @Override // org.eclipse.jgit.transport.InterfaceC1333g1.b
        public java.util.Map<java.lang.String, java.util.List<java.lang.String>> b() {
            return java.util.Collections.emptyMap();
        }

        @Override // org.eclipse.jgit.transport.InterfaceC1333g1.b
        public java.util.Map<java.lang.String, java.lang.String> getOptions() {
            return java.util.Collections.emptyMap();
        }

        @Override // org.eclipse.jgit.transport.InterfaceC1333g1.b
        public java.lang.String getValue(java.lang.String str) {
            return null;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.g1$b */
    public interface b {
        java.util.List<java.lang.String> a(java.lang.String str);

        @A50.a
        java.util.Map<java.lang.String, java.util.List<java.lang.String>> b();

        @A50.a
        java.util.Map<java.lang.String, java.lang.String> getOptions();

        java.lang.String getValue(java.lang.String str);
    }

    @A50.a
    org.eclipse.jgit.transport.InterfaceC1333g1.b a(@A50.a java.lang.String str, int i, java.lang.String str2);
}
