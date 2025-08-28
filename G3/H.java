package g3;

public abstract class h {
    public h() {
        super();
    }

    public static g builder() {
        return new a();  // 初始化器: Lg3/g;-><init>()V
    }

    public static h create(Iterable iterable0) {
        return h.builder().setEvents(iterable0).build();
    }

    public abstract Iterable getEvents();

    public abstract byte[] getExtras();
}

