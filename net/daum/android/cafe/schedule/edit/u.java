package net.daum.android.cafe.schedule.edit;

import Ib.p1;
import androidx.recyclerview.widget.z1;
import net.daum.android.cafe.model.schedule.ScheduleCategory;

public final class u extends z1 {
    public final p1 b;
    public final ScheduleEditSelectCategoryActivity c;

    public u(ScheduleEditSelectCategoryActivity scheduleEditSelectCategoryActivity0, p1 p10) {
        this.c = scheduleEditSelectCategoryActivity0;
        super(p10.getRoot());
        this.b = p10;
    }

    public void render(ScheduleCategory scheduleCategory0) {
        this.b.vCheck.setVisibility((scheduleCategory0.isChecked() ? 0 : 8));
        this.b.cvColor.setColor(scheduleCategory0.getColor());
        this.b.tvName.setText(scheduleCategory0.getName());
        this.b.getRoot().setOnClickListener(new t(this, scheduleCategory0));
    }
}

