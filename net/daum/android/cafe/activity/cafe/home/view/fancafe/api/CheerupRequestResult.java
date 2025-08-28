package net.daum.android.cafe.activity.cafe.home.view.fancafe.api;

import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.fancafe.Pocket;

public class CheerupRequestResult extends RequestResult {
    int addScore;
    int fandomRank;
    Pocket pocket;
    int rank;
    int totalScore;

    public CheerupRequestResult() {
        super();
    }

    public int getAddScore() {
        return this.addScore;
    }

    public int getFandomRank() {
        return this.fandomRank;
    }

    public Pocket getPocket() {
        return this.pocket;
    }

    public int getRank() {
        return this.rank;
    }

    public int getTotalScore() {
        return this.totalScore;
    }
}

