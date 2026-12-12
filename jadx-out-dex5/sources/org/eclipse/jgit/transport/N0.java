package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface N0 {
    default void a(java.util.List<org.eclipse.jgit.transport.M0> list, java.io.IOException iOException) {
        for (org.eclipse.jgit.transport.M0 m0 : list) {
            if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                m0.y(iOException);
            }
        }
    }

    default void b(org.eclipse.jgit.transport.M0 m0, java.io.IOException iOException) {
        if (iOException instanceof H50.C0260v) {
            m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT, iOException.getMessage());
        } else {
            m0.D(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON);
        }
    }

    default void c(org.eclipse.jgit.transport.M0 m0, java.io.IOException iOException) {
        m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT, m0.i().Q());
    }

    default void d(org.eclipse.jgit.transport.M0 m0, java.io.IOException iOException) {
        m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT, m0.k().Q());
    }
}
