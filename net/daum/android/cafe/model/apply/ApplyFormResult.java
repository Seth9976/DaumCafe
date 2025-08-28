package net.daum.android.cafe.model.apply;

import androidx.compose.animation.j0;
import net.daum.android.cafe.model.RequestResult;

public class ApplyFormResult extends RequestResult {
    private ApplyForm form;
    private boolean progressing;
    private String title;

    public ApplyFormResult(ApplyForm applyForm0, boolean z, String s) {
        super();
        this.form = applyForm0;
        this.progressing = z;
        this.title = s;
    }

    public ApplyForm getForm() {
        return this.form;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isProgressing() {
        return this.progressing;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append("ApplyFormResult{form=");
        stringBuilder0.append(this.form);
        stringBuilder0.append(",progressing=");
        stringBuilder0.append(this.progressing);
        stringBuilder0.append(",title=");
        return j0.q(stringBuilder0, this.title, '}');
    }
}

