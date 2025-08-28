package net.daum.android.cafe.model.apply;

import B.e;
import net.daum.android.cafe.model.RequestResult;

public class ApplyProgressResult extends RequestResult {
    private boolean acceptable;
    private boolean progress;

    public ApplyProgressResult() {
        super();
    }

    public boolean isAcceptable() {
        return this.acceptable;
    }

    public boolean isProgress() {
        return this.progress;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append("ApplyProgressResult{progress=");
        stringBuilder0.append(this.progress);
        stringBuilder0.append(",acceptable=");
        return e.s(stringBuilder0, this.acceptable, '}');
    }
}

