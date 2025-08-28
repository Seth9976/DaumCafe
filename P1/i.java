package P1;

import java.util.ArrayList;
import java.util.List;

public final class i {
    public List a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public int h;
    public boolean i;

    public i() {
        super();
        this.a = new ArrayList();
        this.g = true;
        this.h = 0;
        this.i = false;
    }

    public i(j j0) {
        super();
        this.a = new ArrayList();
        this.g = true;
        this.h = 0;
        this.i = false;
        this.a = j0.getBrandVersionList();
        this.b = j0.getFullVersion();
        this.c = j0.getPlatform();
        this.d = j0.getPlatformVersion();
        this.e = j0.getArchitecture();
        this.f = j0.getModel();
        this.g = j0.isMobile();
        this.h = j0.getBitness();
        this.i = j0.isWow64();
    }

    public j build() {
        return new j(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public i setArchitecture(String s) {
        this.e = s;
        return this;
    }

    public i setBitness(int v) {
        this.h = v;
        return this;
    }

    public i setBrandVersionList(List list0) {
        this.a = list0;
        return this;
    }

    public i setFullVersion(String s) {
        if(s == null) {
            this.b = null;
            return this;
        }
        if(s.trim().isEmpty()) {
            throw new IllegalArgumentException("Full version should not be blank.");
        }
        this.b = s;
        return this;
    }

    public i setMobile(boolean z) {
        this.g = z;
        return this;
    }

    public i setModel(String s) {
        this.f = s;
        return this;
    }

    public i setPlatform(String s) {
        if(s == null) {
            this.c = null;
            return this;
        }
        if(s.trim().isEmpty()) {
            throw new IllegalArgumentException("Platform should not be blank.");
        }
        this.c = s;
        return this;
    }

    public i setPlatformVersion(String s) {
        this.d = s;
        return this;
    }

    public i setWow64(boolean z) {
        this.i = z;
        return this;
    }
}

