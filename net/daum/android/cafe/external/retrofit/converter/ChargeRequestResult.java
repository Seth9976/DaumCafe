package net.daum.android.cafe.external.retrofit.converter;

import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.fancafe.Pocket;

public class ChargeRequestResult extends RequestResult {
    private int fandomRank;
    private Pocket pocket;
    private int widgetScore;

    public ChargeRequestResult() {
        super();
    }

    public int getFandomRank() {
        return this.fandomRank;
    }

    public Pocket getPocket() {
        return this.pocket;
    }

    public int getWidgetScore() {
        return this.widgetScore;
    }
}

