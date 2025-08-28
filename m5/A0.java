package M5;

import java.util.List;

public final class a0 extends b1 {
    public List a;
    public d1 b;
    public J0 c;
    public f1 d;
    public List e;

    @Override  // M5.b1
    public k1 build() {
        String s = this.d == null ? " signal" : "";
        if(this.e == null) {
            s = s + " binaries";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new b0(this.a, this.b, this.c, this.d, this.e);
    }

    @Override  // M5.b1
    public b1 setAppExitInfo(J0 j00) {
        this.c = j00;
        return this;
    }

    @Override  // M5.b1
    public b1 setBinaries(List list0) {
        if(list0 == null) {
            throw new NullPointerException("Null binaries");
        }
        this.e = list0;
        return this;
    }

    @Override  // M5.b1
    public b1 setException(d1 d10) {
        this.b = d10;
        return this;
    }

    @Override  // M5.b1
    public b1 setSignal(f1 f10) {
        if(f10 == null) {
            throw new NullPointerException("Null signal");
        }
        this.d = f10;
        return this;
    }

    @Override  // M5.b1
    public b1 setThreads(List list0) {
        this.a = list0;
        return this;
    }
}

