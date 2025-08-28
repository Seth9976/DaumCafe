package net.daum.android.cafe.schedule.edit;

import A7.g;
import java.util.List;
import net.daum.android.cafe.model.schedule.ScheduleCategory;
import net.daum.android.cafe.model.schedule.ScheduleCategoryList;

public final class r implements g {
    public final ScheduleEditSelectCategoryActivity b;

    public r(ScheduleEditSelectCategoryActivity scheduleEditSelectCategoryActivity0) {
        super();
        this.b = scheduleEditSelectCategoryActivity0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((ScheduleCategoryList)object0));
    }

    public void accept(ScheduleCategoryList scheduleCategoryList0) {
        List list0 = scheduleCategoryList0.getCategories();
        ScheduleEditSelectCategoryActivity scheduleEditSelectCategoryActivity0 = this.b;
        if(scheduleEditSelectCategoryActivity0.v != null) {
            for(Object object0: list0) {
                ((ScheduleCategory)object0).setChecked(scheduleEditSelectCategoryActivity0.v.getCategoryId() == ((ScheduleCategory)object0).getCategoryId());
            }
        }
        scheduleEditSelectCategoryActivity0.s.setDatas(list0);
    }
}

