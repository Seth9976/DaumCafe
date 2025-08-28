package net.daum.android.cafe.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PushTestModel implements Serializable {
    private char atype;
    private String deviceid;
    private List receivers;
    private char type;

    public PushTestModel(String s, String s1) {
        super();
        ArrayList arrayList0 = new ArrayList();
        this.receivers = arrayList0;
        this.atype = '_';
        this.type = 'S';
        arrayList0.add(s);
        this.deviceid = s1;
    }
}

