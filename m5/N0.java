package M5;

import com.google.common.base.z;

public final class n0 extends m1 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;

    public n0(String s, int v, int v1, boolean z) {
        super();
        this.a = s;
        this.b = v;
        this.c = v1;
        this.d = z;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof m1) {
            String s = ((m1)object0).getProcessName();
            if(this.a.equals(s)) {
                int v = ((m1)object0).getPid();
                if(this.b == v) {
                    int v1 = ((m1)object0).getImportance();
                    if(this.c == v1) {
                        boolean z = ((m1)object0).isDefaultProcess();
                        return this.d == z;
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override  // M5.m1
    public int getImportance() {
        return this.c;
    }

    @Override  // M5.m1
    public int getPid() {
        return this.b;
    }

    @Override  // M5.m1
    public String getProcessName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = (((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b) * 1000003 ^ this.c) * 1000003;
        return this.d ? v ^ 0x4CF : v ^ 0x4D5;
    }

    @Override  // M5.m1
    public boolean isDefaultProcess() {
        return this.d;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ProcessDetails{processName=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", pid=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", importance=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", defaultProcess=");
        return z.l(stringBuilder0, this.d, "}");
    }
}

