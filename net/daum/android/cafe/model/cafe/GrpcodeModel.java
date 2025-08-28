package net.daum.android.cafe.model.cafe;

import net.daum.android.cafe.model.RequestResult;

public class GrpcodeModel extends RequestResult {
    private String grpcode;

    public GrpcodeModel() {
        super();
    }

    public String getGrpcode() {
        return this.grpcode;
    }
}

