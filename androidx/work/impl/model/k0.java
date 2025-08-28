package androidx.work.impl.model;

import androidx.room.p0;

public final class k0 extends p0 {
    @Override  // androidx.room.p0
    public String createQuery() {
        return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
    }
}

