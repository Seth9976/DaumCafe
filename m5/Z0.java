package M5;

import com.google.common.base.z;

public final class z0 extends B1 {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;

    public z0(String s, int v, String s1, boolean z) {
        super();
        this.a = v;
        this.b = s;
        this.c = s1;
        this.d = z;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof B1) {
            int v = ((B1)object0).getPlatform();
            if(this.a == v) {
                String s = ((B1)object0).getVersion();
                if(this.b.equals(s)) {
                    String s1 = ((B1)object0).getBuildVersion();
                    if(this.c.equals(s1)) {
                        boolean z = ((B1)object0).isJailbroken();
                        return this.d == z;
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override  // M5.B1
    public String getBuildVersion() {
        return this.c;
    }

    @Override  // M5.B1
    public int getPlatform() {
        return this.a;
    }

    @Override  // M5.B1
    public String getVersion() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = (((this.a ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ this.c.hashCode()) * 1000003;
        return this.d ? v ^ 0x4CF : v ^ 0x4D5;
    }

    @Override  // M5.B1
    public boolean isJailbroken() {
        return this.d;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OperatingSystem{platform=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", version=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", buildVersion=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", jailbroken=");
        return z.l(stringBuilder0, this.d, "}");
    }
}

