package r;

import androidx.appcompat.widget.AppCompatTextView;

public class n0 extends m0 {
    public final AppCompatTextView b;

    public n0(AppCompatTextView appCompatTextView0) {
        this.b = appCompatTextView0;
        super(appCompatTextView0);
    }

    @Override  // r.m0
    public void setFirstBaselineToTopHeight(int v) {
        this.b.super.setFirstBaselineToTopHeight(v);
    }

    @Override  // r.m0
    public void setLastBaselineToBottomHeight(int v) {
        this.b.super.setLastBaselineToBottomHeight(v);
    }
}

