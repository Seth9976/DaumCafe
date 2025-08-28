package net.daum.android.cafe.model.admin;

import net.daum.android.cafe.model.RequestResult;

public class Statistics extends RequestResult {
    private CurStat curStat;
    private DailyStats dailyStats;

    public Statistics() {
        super();
        this.dailyStats = new DailyStats();
        this.curStat = new CurStat();
    }

    public CurStat getCurStat() {
        return this.curStat;
    }

    public DailyStats getDailyStats() {
        return this.dailyStats;
    }
}

