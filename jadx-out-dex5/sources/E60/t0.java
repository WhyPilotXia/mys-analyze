package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum t0 {
    BARE { // from class: e60.t0.f
        @Override // e60.t0
        public boolean canAmend() {
            return false;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return false;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return false;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return false;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().na;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    },
    SAFE { // from class: e60.t0.g
        @Override // e60.t0
        public boolean canAmend() {
            return true;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return true;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return true;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().ra;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    },
    MERGING { // from class: e60.t0.h
        @Override // e60.t0
        public boolean canAmend() {
            return false;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return false;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return false;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return true;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().pa;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    },
    MERGING_RESOLVED { // from class: e60.t0.i
        @Override // e60.t0
        public boolean canAmend() {
            return false;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return true;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return true;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().qa;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    },
    CHERRY_PICKING { // from class: e60.t0.j
        @Override // e60.t0
        public boolean canAmend() {
            return false;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return false;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return false;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return true;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().pa;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    },
    CHERRY_PICKING_RESOLVED { // from class: e60.t0.k
        @Override // e60.t0
        public boolean canAmend() {
            return false;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return true;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return true;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().qa;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    },
    REVERTING { // from class: e60.t0.l
        @Override // e60.t0
        public boolean canAmend() {
            return false;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return false;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return false;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return true;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().pa;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    },
    REVERTING_RESOLVED { // from class: e60.t0.m
        @Override // e60.t0
        public boolean canAmend() {
            return false;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return true;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return true;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().qa;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    },
    REBASING { // from class: e60.t0.n
        @Override // e60.t0
        public boolean canAmend() {
            return true;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return false;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return false;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().ua;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return true;
        }
    },
    REBASING_REBASING { // from class: e60.t0.a
        @Override // e60.t0
        public boolean canAmend() {
            return true;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return false;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return false;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().sa;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return true;
        }
    },
    APPLY { // from class: e60.t0.b
        @Override // e60.t0
        public boolean canAmend() {
            return true;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return false;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return false;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().ma;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    },
    REBASING_MERGE { // from class: e60.t0.c
        @Override // e60.t0
        public boolean canAmend() {
            return true;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return false;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return false;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().va;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return true;
        }
    },
    REBASING_INTERACTIVE { // from class: e60.t0.d
        @Override // e60.t0
        public boolean canAmend() {
            return true;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return false;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return false;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().ta;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return true;
        }
    },
    BISECTING { // from class: e60.t0.e
        @Override // e60.t0
        public boolean canAmend() {
            return false;
        }

        @Override // e60.t0
        public boolean canCheckout() {
            return true;
        }

        @Override // e60.t0
        public boolean canCommit() {
            return true;
        }

        @Override // e60.t0
        public boolean canResetHead() {
            return false;
        }

        @Override // e60.t0
        public java.lang.String getDescription() {
            return P50.a.d().oa;
        }

        @Override // e60.t0
        public boolean isRebasing() {
            return false;
        }
    };

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static e60.t0[] valuesCustom() {
        e60.t0[] t0VarArrValuesCustom = values();
        int length = t0VarArrValuesCustom.length;
        e60.t0[] t0VarArr = new e60.t0[length];
        java.lang.System.arraycopy(t0VarArrValuesCustom, 0, t0VarArr, 0, length);
        return t0VarArr;
    }

    public abstract boolean canAmend();

    public abstract boolean canCheckout();

    public abstract boolean canCommit();

    public abstract boolean canResetHead();

    public abstract java.lang.String getDescription();

    public abstract boolean isRebasing();

    /* synthetic */ t0(e60.t0 t0Var) {
        this();
    }
}
