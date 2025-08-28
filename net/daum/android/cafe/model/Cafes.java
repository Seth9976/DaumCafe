package net.daum.android.cafe.model;

import D0.d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cafes extends RequestResult implements Serializable {
    private List cafes;
    private boolean showBizBoard;

    public Cafes(List list0) {
        super();
        new ArrayList();
        this.cafes = list0;
    }

    public List getFavoriteCafeList() {
        List list0 = new ArrayList();
        List list1 = this.cafes;
        if(list1 == null) {
            return list0;
        }
        for(Object object0: list1) {
            Cafe cafe0 = (Cafe)object0;
            if(cafe0.isFavorite()) {
                ((ArrayList)list0).add(cafe0);
            }
        }
        Collections.sort(list0, new d(12));
        return list0;
    }

    public List getList() {
        List list0 = this.cafes;
        return list0 == null ? new ArrayList() : list0;
    }

    public boolean isJoinedAnyCafe() {
        return this.cafes.size() > 0;
    }

    public boolean isShowBizBoard() {
        return this.showBizBoard;
    }

    private static int lambda$getFavoriteCafeList$0(Cafe cafe0, Cafe cafe1) {
        return cafe0.getDispord() - cafe1.getDispord();
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return super.toString() + " Cafes{cafes=" + this.cafes + ", cafeCnt=" + this.cafes.size() + '}';
    }
}

