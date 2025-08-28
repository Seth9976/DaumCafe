package kotlin.reflect.jvm.internal.impl.storage;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class LockBasedStorageManager.NotValue extends Enum {
    private static final LockBasedStorageManager.NotValue[] $VALUES;
    public static final enum LockBasedStorageManager.NotValue COMPUTING;
    public static final enum LockBasedStorageManager.NotValue NOT_COMPUTED;
    public static final enum LockBasedStorageManager.NotValue RECURSION_WAS_DETECTED;

    static {
        LockBasedStorageManager.NotValue.NOT_COMPUTED = new LockBasedStorageManager.NotValue("NOT_COMPUTED", 0);
        LockBasedStorageManager.NotValue.COMPUTING = new LockBasedStorageManager.NotValue("COMPUTING", 1);
        LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED = new LockBasedStorageManager.NotValue("RECURSION_WAS_DETECTED", 2);
        LockBasedStorageManager.NotValue.$VALUES = new LockBasedStorageManager.NotValue[]{LockBasedStorageManager.NotValue.NOT_COMPUTED, LockBasedStorageManager.NotValue.COMPUTING, LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED};
    }

    private LockBasedStorageManager.NotValue(String s, int v) {
        super(s, v);
    }

    public static LockBasedStorageManager.NotValue valueOf(String s) {
        return (LockBasedStorageManager.NotValue)Enum.valueOf(LockBasedStorageManager.NotValue.class, s);
    }

    public static LockBasedStorageManager.NotValue[] values() {
        return (LockBasedStorageManager.NotValue[])LockBasedStorageManager.NotValue.$VALUES.clone();
    }
}

