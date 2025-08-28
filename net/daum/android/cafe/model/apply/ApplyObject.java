package net.daum.android.cafe.model.apply;

import net.daum.android.cafe.util.z;

public class ApplyObject {
    private boolean duplicate;
    private ApplyForm form;
    private ApplyPeriod period;
    private String title;
    private String type;

    public ApplyObject() {
        super();
    }

    // 去混淆评级： 低(30)
    public boolean equals(ApplyObject applyObject0) {
        return applyObject0 != null && this.title.equals(applyObject0.getTitle()) && this.form.getDescription().equals(applyObject0.getForm().getDescription()) && this.period.getPeriod().equals(applyObject0.getPeriod().getPeriod());
    }

    public ApplyForm getForm() {
        return this.form;
    }

    public ApplyPeriod getPeriod() {
        return this.period;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public boolean isDuplicate() {
        return this.duplicate;
    }

    // 去混淆评级： 低(20)
    public boolean isLevelUp() {
        return z.isNotEmpty(this.type) && this.type.equals("levelUp");
    }

    public void setDuplicate(boolean z) {
        this.duplicate = z;
    }

    public void setForm(ApplyForm applyForm0) {
        this.form = applyForm0;
    }

    public void setPeriod(ApplyPeriod applyPeriod0) {
        this.period = applyPeriod0;
    }
}

