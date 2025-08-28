package M5;

import java.util.List;

public final class i0 extends g1 {
    public String a;
    public Integer b;
    public List c;

    @Override  // M5.g1
    public j1 build() {
        String s = this.a == null ? " name" : "";
        if(this.b == null) {
            s = s + " importance";
        }
        if(this.c == null) {
            s = s + " frames";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new j0(this.a, ((int)this.b), this.c);
    }

    @Override  // M5.g1
    public g1 setFrames(List list0) {
        if(list0 == null) {
            throw new NullPointerException("Null frames");
        }
        this.c = list0;
        return this;
    }

    @Override  // M5.g1
    public g1 setImportance(int v) {
        this.b = v;
        return this;
    }

    @Override  // M5.g1
    public g1 setName(String s) {
        if(s == null) {
            throw new NullPointerException("Null name");
        }
        this.a = s;
        return this;
    }
}

