package androidx.work.impl.model;

import androidx.room.n;

public final class r extends n {
    public void bind(C1.n n0, o o0) {
        String s = o0.workSpecId;
        if(s == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, s);
        }
        n0.bindLong(2, ((long)o0.getGeneration()));
        n0.bindLong(3, ((long)o0.systemId));
    }

    @Override  // androidx.room.n
    public void bind(C1.n n0, Object object0) {
        this.bind(n0, ((o)object0));
    }

    @Override  // androidx.room.p0
    public String createQuery() {
        return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
    }
}

