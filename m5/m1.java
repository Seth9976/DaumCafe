package M5;

public abstract class m1 {
    public m1() {
        super();
    }

    public static l1 builder() {
        return new m0();  // 初始化器: LM5/l1;-><init>()V
    }

    public abstract int getImportance();

    public abstract int getPid();

    public abstract String getProcessName();

    public abstract boolean isDefaultProcess();
}

