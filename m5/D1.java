package M5;

import java.util.List;

public abstract class d1 {
    public d1() {
        super();
    }

    public static c1 builder() {
        return new e0();  // 初始化器: LM5/c1;-><init>()V
    }

    public abstract d1 getCausedBy();

    public abstract List getFrames();

    public abstract int getOverflowCount();

    public abstract String getReason();

    public abstract String getType();
}

