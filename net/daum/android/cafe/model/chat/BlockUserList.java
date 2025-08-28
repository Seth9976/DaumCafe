package net.daum.android.cafe.model.chat;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class BlockUserList extends RequestResult {
    private List blockUserList;
    private int page;
    private int pageCount;

    public BlockUserList() {
        super();
        this.blockUserList = new ArrayList();
    }

    public List getBlockUserList() {
        return this.blockUserList;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public void setPage(int v) {
        this.page = v;
    }
}

