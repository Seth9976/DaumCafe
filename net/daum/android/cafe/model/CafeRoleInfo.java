package net.daum.android.cafe.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.util.p0;

public class CafeRoleInfo implements Serializable {
    private List rolecode;
    private static final long serialVersionUID = 0xFAD6A78EFA5D9D8AL;

    public CafeRoleInfo() {
        super();
        this.rolecode = new ArrayList();
    }

    public List getChangableRolecodes() {
        List list0 = new ArrayList();
        for(Object object0: this.rolecode) {
            Rolecode rolecode0 = (Rolecode)object0;
            if(p0.isChangeableRoleCode(rolecode0.getCode())) {
                ((ArrayList)list0).add(rolecode0);
            }
        }
        return list0;
    }

    public List getRolecode() {
        return this.rolecode;
    }

    public void setRolecode(List list0) {
        this.rolecode = list0;
    }
}

