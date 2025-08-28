package net.daum.android.cafe.model.chat;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class BlockCafeList extends RequestResult {
    private List blockCafeList;
    private int page;
    private int pageCount;

    public BlockCafeList() {
        super();
        this.blockCafeList = new ArrayList();
    }

    public List getBlockCafeList() {
        return this.blockCafeList;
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

