package net.daum.android.cafe.model;

import java.util.ArrayList;
import java.util.List;

public class Keywords extends RequestResult {
    List keywords;

    public Keywords() {
        super();
    }

    public List getKeywords() {
        List list0 = this.keywords;
        return list0 == null ? new ArrayList() : list0;
    }
}

