package net.daum.android.cafe.model.schedule;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class ScheduleCategoryList extends RequestResult {
    private int calendarId;
    private List categories;

    public ScheduleCategoryList() {
        super();
        this.categories = new ArrayList();
    }

    public int getCalendarId() {
        return this.calendarId;
    }

    public List getCategories() {
        return this.categories;
    }
}

