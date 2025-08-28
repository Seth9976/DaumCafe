package androidx.recyclerview.widget;

public final class q {
    public boolean a;
    public ConcatAdapter.Config.StableIdMode b;

    public q() {
        super();
        this.a = r.DEFAULT.isolateViewTypes;
        this.b = r.DEFAULT.stableIdMode;
    }

    public r build() {
        return new r(this.a, this.b);
    }

    public q setIsolateViewTypes(boolean z) {
        this.a = z;
        return this;
    }

    public q setStableIdMode(ConcatAdapter.Config.StableIdMode concatAdapter$Config$StableIdMode0) {
        this.b = concatAdapter$Config$StableIdMode0;
        return this;
    }
}

