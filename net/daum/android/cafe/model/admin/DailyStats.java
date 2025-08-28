package net.daum.android.cafe.model.admin;

import java.util.ArrayList;
import java.util.List;

public class DailyStats {
    private List stat;

    public DailyStats() {
        super();
        this.stat = new ArrayList();
    }

    public List getStat() {
        return this.stat;
    }
}

