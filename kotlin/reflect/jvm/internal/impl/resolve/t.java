package kotlin.reflect.jvm.internal.impl.resolve;

public final class t {
    public final OverridingUtil.OverrideCompatibilityInfo.Result a;
    public static final t b;

    static {
        t.b = new t(OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE, "SUCCESS");
    }

    public t(OverridingUtil.OverrideCompatibilityInfo.Result overridingUtil$OverrideCompatibilityInfo$Result0, String s) {
        if(overridingUtil$OverrideCompatibilityInfo$Result0 != null) {
            if(s != null) {
                super();
                this.a = overridingUtil$OverrideCompatibilityInfo$Result0;
                return;
            }
            t.a(4);
            throw null;
        }
        t.a(3);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 1 || v == 2 || v == 3 || v == 4 ? 3 : 2)];
        switch(v) {
            case 3: {
                arr_object[0] = "success";
                break;
            }
            case 1: 
            case 2: 
            case 4: {
                arr_object[0] = "debugMessage";
                break;
            }
            default: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            }
        }
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                break;
            }
            case 5: {
                arr_object[1] = "getResult";
                break;
            }
            case 6: {
                arr_object[1] = "getDebugMessage";
                break;
            }
            default: {
                arr_object[1] = "success";
            }
        }
        switch(v) {
            case 1: {
                arr_object[2] = "incompatible";
                break;
            }
            case 2: {
                arr_object[2] = "conflict";
                break;
            }
            case 3: 
            case 4: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 1 || v == 2 || v == 3 || v == 4 ? "Argument for @NotNull parameter \'%s\' of %s.%s must not be null" : "@NotNull method %s.%s must not return null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 1 || v == 2 || v == 3 || v == 4 ? new IllegalArgumentException(s) : new IllegalStateException(s);
        throw illegalArgumentException0;
    }

    public static t conflict(String s) {
        if(s != null) {
            return new t(OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT, s);
        }
        t.a(2);
        throw null;
    }

    public OverridingUtil.OverrideCompatibilityInfo.Result getResult() {
        OverridingUtil.OverrideCompatibilityInfo.Result overridingUtil$OverrideCompatibilityInfo$Result0 = this.a;
        if(overridingUtil$OverrideCompatibilityInfo$Result0 != null) {
            return overridingUtil$OverrideCompatibilityInfo$Result0;
        }
        t.a(5);
        throw null;
    }

    public static t incompatible(String s) {
        if(s != null) {
            return new t(OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE, s);
        }
        t.a(1);
        throw null;
    }

    public static t success() {
        t t0 = t.b;
        if(t0 != null) {
            return t0;
        }
        t.a(0);
        throw null;
    }
}

