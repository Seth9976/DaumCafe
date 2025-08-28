package net.daum.android.cafe.model;

import java.util.ArrayList;
import java.util.List;

public class SuggestedKeywords extends RequestResult {
    private List suggestedKeywords;

    public SuggestedKeywords() {
        super();
    }

    public List getList() {
        List list0 = this.suggestedKeywords;
        return list0 != null ? list0 : new ArrayList();
    }
}

