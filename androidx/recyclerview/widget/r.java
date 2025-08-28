package androidx.recyclerview.widget;

public final class r {
    public static final r DEFAULT;
    public final boolean isolateViewTypes;
    public final ConcatAdapter.Config.StableIdMode stableIdMode;

    static {
        r.DEFAULT = new r(true, ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS);
    }

    public r(boolean z, ConcatAdapter.Config.StableIdMode concatAdapter$Config$StableIdMode0) {
        super();
        this.isolateViewTypes = z;
        this.stableIdMode = concatAdapter$Config$StableIdMode0;
    }
}

