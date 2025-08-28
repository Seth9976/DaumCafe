package net.daum.android.cafe.model.create;

import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.RequestResult;

public class CreateResult extends RequestResult {
    private String cafeDesc;
    private CafeInfo cafeInfo;
    private String founder;

    public CreateResult() {
        super();
    }

    public String getCafeDesc() {
        return this.cafeDesc;
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public String getFounder() {
        return this.founder;
    }

    public void setCafeInfo(CafeInfo cafeInfo0) {
        this.cafeInfo = cafeInfo0;
    }
}

