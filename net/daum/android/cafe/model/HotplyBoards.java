package net.daum.android.cafe.model;

import java.io.Serializable;
import java.util.List;

public class HotplyBoards extends RequestResult implements Serializable {
    private List list;

    public HotplyBoards() {
        super();
    }

    public List getList() {
        return this.list;
    }
}

