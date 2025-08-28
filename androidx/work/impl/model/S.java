package androidx.work.impl.model;

import androidx.room.p0;

public final class s extends p0 {
    @Override  // androidx.room.p0
    public String createQuery() {
        return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
    }
}

