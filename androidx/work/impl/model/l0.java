package androidx.work.impl.model;

import androidx.room.p0;

public final class l0 extends p0 {
    @Override  // androidx.room.p0
    public String createQuery() {
        return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
    }
}

