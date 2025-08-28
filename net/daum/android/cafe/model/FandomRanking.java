package net.daum.android.cafe.model;

import java.io.Serializable;

public class FandomRanking implements Serializable {
    private String grpid;
    private int rank;

    public FandomRanking() {
        super();
    }

    public String getGrpid() {
        return this.grpid;
    }

    public int getRank() {
        return this.rank;
    }
}

