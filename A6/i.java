package a6;

import java.util.List;

public abstract class i {
    public i() {
        super();
    }

    public static i create(String s, List list0) {
        return new a(s, list0);
    }

    public abstract List getUsedDates();

    public abstract String getUserAgent();
}

