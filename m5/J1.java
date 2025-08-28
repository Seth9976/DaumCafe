package M5;

import java.util.List;

public abstract class j1 {
    public j1() {
        super();
    }

    public static g1 builder() {
        return new i0();  // 初始化器: LM5/g1;-><init>()V
    }

    public abstract List getFrames();

    public abstract int getImportance();

    public abstract String getName();
}

