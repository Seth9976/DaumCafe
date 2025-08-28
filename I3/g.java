package i3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class g {
    public String a;
    public List b;

    public g() {
        super();
        this.a = "";
        this.b = new ArrayList();
    }

    public g addLogEventDropped(f f0) {
        this.b.add(f0);
        return this;
    }

    public h build() {
        return new h(this.a, Collections.unmodifiableList(this.b));
    }

    public g setLogEventDroppedList(List list0) {
        this.b = list0;
        return this;
    }

    public g setLogSource(String s) {
        this.a = s;
        return this;
    }
}

