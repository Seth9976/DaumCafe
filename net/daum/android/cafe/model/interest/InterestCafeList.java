package net.daum.android.cafe.model.interest;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class InterestCafeList extends RequestResult {
    private List cafeList;

    public InterestCafeList() {
        super();
    }

    public List getCafeList() {
        if(this.cafeList == null) {
            this.cafeList = new ArrayList(0);
        }
        return this.cafeList;
    }
}

