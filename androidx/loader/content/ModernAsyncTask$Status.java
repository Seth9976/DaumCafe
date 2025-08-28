package androidx.loader.content;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ModernAsyncTask.Status extends Enum {
    private static final ModernAsyncTask.Status[] $VALUES;
    public static final enum ModernAsyncTask.Status FINISHED;
    public static final enum ModernAsyncTask.Status PENDING;
    public static final enum ModernAsyncTask.Status RUNNING;

    static {
        ModernAsyncTask.Status.PENDING = new ModernAsyncTask.Status("PENDING", 0);
        ModernAsyncTask.Status.RUNNING = new ModernAsyncTask.Status("RUNNING", 1);
        ModernAsyncTask.Status.FINISHED = new ModernAsyncTask.Status("FINISHED", 2);
        ModernAsyncTask.Status.$VALUES = new ModernAsyncTask.Status[]{ModernAsyncTask.Status.PENDING, ModernAsyncTask.Status.RUNNING, ModernAsyncTask.Status.FINISHED};
    }

    private ModernAsyncTask.Status(String s, int v) {
        super(s, v);
    }

    public static ModernAsyncTask.Status valueOf(String s) {
        return (ModernAsyncTask.Status)Enum.valueOf(ModernAsyncTask.Status.class, s);
    }

    public static ModernAsyncTask.Status[] values() {
        return (ModernAsyncTask.Status[])ModernAsyncTask.Status.$VALUES.clone();
    }
}

