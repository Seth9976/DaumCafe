package Q7;

public final class a {
    public static final a INSTANCE;
    public static final Integer sdkVersion;

    static {
        Integer integer1;
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        Integer integer0 = null;
        try {
            Object object0 = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            integer1 = null;
            if(object0 instanceof Integer) {
                integer1 = (Integer)object0;
            }
        }
        catch(Throwable unused_ex) {
        }
        if(integer1 != null && integer1.intValue() > 0) {
            integer0 = integer1;
        }
        a.sdkVersion = integer0;
    }
}

