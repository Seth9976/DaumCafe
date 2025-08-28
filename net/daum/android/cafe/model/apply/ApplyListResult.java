package net.daum.android.cafe.model.apply;

import B.e;
import java.util.ArrayList;
import net.daum.android.cafe.model.RequestResult;

public class ApplyListResult extends RequestResult {
    private ApplyObject apply;
    private int count;
    private boolean finish;
    private ArrayList histories;
    private boolean more;

    public ApplyListResult() {
        super();
    }

    public ApplyObject getApply() {
        return this.apply;
    }

    public int getCount() {
        return this.count;
    }

    public ArrayList getHistories() {
        return this.histories;
    }

    public boolean isFinish() {
        return this.finish;
    }

    public boolean isMore() {
        return this.more;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append("ApplyListResult{apply=");
        stringBuilder0.append(this.apply);
        stringBuilder0.append(",histories=");
        stringBuilder0.append(this.histories);
        stringBuilder0.append(",more=");
        stringBuilder0.append(this.more);
        stringBuilder0.append(",finish=");
        stringBuilder0.append(this.finish);
        stringBuilder0.append(",count=");
        return e.r(stringBuilder0, this.count, '}');
    }
}

