package androidx.work.impl.model;

import androidx.room.p0;

public final class v0 extends p0 {
    @Override  // androidx.room.p0
    public String createQuery() {
        return "DELETE FROM worktag WHERE work_spec_id=?";
    }
}

