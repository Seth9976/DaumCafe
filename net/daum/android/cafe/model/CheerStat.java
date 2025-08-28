package net.daum.android.cafe.model;

import java.io.Serializable;

public class CheerStat implements Serializable {
    private int rank;
    private int score;

    public CheerStat() {
        super();
    }

    public int getRank() {
        return this.rank;
    }

    public int getScore() {
        return this.score;
    }
}

