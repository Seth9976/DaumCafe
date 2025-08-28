package L5;

import Ab.r;
import P5.c;
import com.google.firebase.crashlytics.internal.common.p;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;

public final class v {
    public static final String INTERNAL_KEYDATA_FILENAME = "internal-keys";
    public static final String KEYDATA_FILENAME = "keys";
    public static final int MAX_ATTRIBUTES = 0x40;
    public static final int MAX_ATTRIBUTE_SIZE = 0x400;
    public static final int MAX_INTERNAL_KEY_SIZE = 0x2000;
    public static final int MAX_ROLLOUT_ASSIGNMENTS = 0x80;
    public static final String ROLLOUTS_STATE_FILENAME = "rollouts-state";
    public static final String USERDATA_FILENAME = "user-data";
    public final i a;
    public final p b;
    public String c;
    public final u d;
    public final u e;
    public final s f;
    public final AtomicMarkableReference g;

    public v(String s, c c0, p p0) {
        super();
        this.d = new u(this, false);
        this.e = new u(this, true);
        this.f = new s(0x80);
        this.g = new AtomicMarkableReference(null, false);
        this.c = s;
        this.a = new i(c0);
        this.b = p0;
    }

    public Map getCustomKeys() {
        return this.d.getKeys();
    }

    public Map getInternalKeys() {
        return this.e.getKeys();
    }

    public List getRolloutsState() {
        return this.f.getReportRolloutsState();
    }

    public String getUserId() {
        return (String)this.g.getReference();
    }

    public static v loadFromExistingSession(String s, c c0, p p0) {
        i i0 = new i(c0);
        v v0 = new v(s, c0, p0);
        ((e)v0.d.a.getReference()).setKeys(i0.c(s, false));
        ((e)v0.e.a.getReference()).setKeys(i0.c(s, true));
        String s1 = i0.readUserId(s);
        v0.g.set(s1, false);
        List list0 = i0.readRolloutsState(s);
        v0.f.updateRolloutAssignmentList(list0);
        return v0;
    }

    public static String readUserId(String s, c c0) {
        return new i(c0).readUserId(s);
    }

    public boolean setCustomKey(String s, String s1) {
        return this.d.setKey(s, s1);
    }

    public void setCustomKeys(Map map0) {
        this.d.setKeys(map0);
    }

    public boolean setInternalKey(String s, String s1) {
        return this.e.setKey(s, s1);
    }

    public void setNewSession(String s) {
        String s1 = this.c;
        __monitor_enter(s1);
        try {
            this.c = s;
            Map map0 = this.d.getKeys();
            List list0 = this.f.getRolloutAssignmentList();
            if(this.getUserId() != null) {
                String s2 = this.getUserId();
                this.a.writeUserData(s, s2);
            }
            if(!map0.isEmpty()) {
                this.a.writeKeyData(s, map0);
            }
            if(!list0.isEmpty()) {
                this.a.writeRolloutState(s, list0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(s1);
            throw throwable0;
        }
        __monitor_exit(s1);
    }

    public void setUserId(String s) {
        String s1 = e.sanitizeString(s, 0x400);
        AtomicMarkableReference atomicMarkableReference0 = this.g;
        __monitor_enter(atomicMarkableReference0);
        try {
            if(!com.google.firebase.crashlytics.internal.common.i.nullSafeEquals(s1, ((String)this.g.getReference()))) {
                this.g.set(s1, true);
                goto label_9;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(atomicMarkableReference0);
            throw throwable0;
        }
    label_9:
        __monitor_exit(atomicMarkableReference0);
        r r0 = new r(this, 2);
        this.b.submit(r0);
        return;
    label_13:
        __monitor_exit(atomicMarkableReference0);
    }

    public boolean updateRolloutsState(List list0) {
        s s0 = this.f;
        __monitor_enter(s0);
        try {
            if(this.f.updateRolloutAssignmentList(list0)) {
                t t0 = new t(0, this, this.f.getRolloutAssignmentList());
                this.b.submit(t0);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(s0);
            throw throwable0;
        }
    label_9:
        __monitor_exit(s0);
        return true;
    label_11:
        __monitor_exit(s0);
        return false;
    }
}

