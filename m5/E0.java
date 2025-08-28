package M5;

import java.util.List;

public final class e0 extends c1 {
    public String a;
    public String b;
    public List c;
    public d1 d;
    public Integer e;

    @Override  // M5.c1
    public d1 build() {
        String s = this.a == null ? " type" : "";
        if(this.c == null) {
            s = s + " frames";
        }
        if(this.e == null) {
            s = s + " overflowCount";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new f0(this.a, this.b, this.c, this.d, ((int)this.e));
    }

    @Override  // M5.c1
    public c1 setCausedBy(d1 d10) {
        this.d = d10;
        return this;
    }

    @Override  // M5.c1
    public c1 setFrames(List list0) {
        if(list0 == null) {
            throw new NullPointerException("Null frames");
        }
        this.c = list0;
        return this;
    }

    @Override  // M5.c1
    public c1 setOverflowCount(int v) {
        this.e = v;
        return this;
    }

    @Override  // M5.c1
    public c1 setReason(String s) {
        this.b = s;
        return this;
    }

    @Override  // M5.c1
    public c1 setType(String s) {
        if(s == null) {
            throw new NullPointerException("Null type");
        }
        this.a = s;
        return this;
    }
}

