package androidx.work.impl.model;

import androidx.room.p0;

public final class i0 extends p0 {
    @Override  // androidx.room.p0
    public String createQuery() {
        return "DELETE FROM workspec WHERE id=?";
    }
}

