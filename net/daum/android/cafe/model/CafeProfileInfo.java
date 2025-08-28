package net.daum.android.cafe.model;

import java.io.Serializable;

public class CafeProfileInfo extends RequestResult implements Serializable {
    private CafeInfo cafeInfo;
    private JoinWaiters joinWaiters;
    private String regcondDesc;

    public CafeProfileInfo() {
        super();
        this.regcondDesc = "";
        this.joinWaiters = new JoinWaiters();
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public JoinWaiters getJoinWaiters() {
        return this.joinWaiters;
    }

    public String getRegcondDesc() {
        return this.regcondDesc;
    }

    public void setCafeInfo(CafeInfo cafeInfo0) {
        this.cafeInfo = cafeInfo0;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "CafeProfileInfo{regcondDesc=\'" + this.regcondDesc + "\', joinWaiters=" + this.joinWaiters + '}';
    }
}

