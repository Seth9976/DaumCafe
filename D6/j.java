package d6;

public abstract class j {
    public j() {
        super();
    }

    public static i builder() {
        return new a();  // 初始化器: Ld6/i;-><init>()V
    }

    public abstract String getToken();

    public abstract long getTokenCreationTimestamp();

    public abstract long getTokenExpirationTimestamp();

    public abstract i toBuilder();
}

