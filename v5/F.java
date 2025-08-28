package V5;

public interface f {
    f add(d arg1, double arg2);

    f add(d arg1, float arg2);

    f add(d arg1, int arg2);

    f add(d arg1, long arg2);

    f add(d arg1, Object arg2);

    f add(d arg1, boolean arg2);

    @Deprecated
    f add(String arg1, double arg2);

    @Deprecated
    f add(String arg1, int arg2);

    @Deprecated
    f add(String arg1, long arg2);

    @Deprecated
    f add(String arg1, Object arg2);

    @Deprecated
    f add(String arg1, boolean arg2);

    f inline(Object arg1);

    f nested(d arg1);

    f nested(String arg1);
}

