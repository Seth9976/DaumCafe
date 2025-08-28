package androidx.compose.ui.window;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/window/SecureFlagPolicy;", "", "(Ljava/lang/String;I)V", "Inherit", "SecureOn", "SecureOff", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SecureFlagPolicy extends Enum {
    private static final SecureFlagPolicy[] $VALUES;
    public static final enum SecureFlagPolicy Inherit;
    public static final enum SecureFlagPolicy SecureOff;
    public static final enum SecureFlagPolicy SecureOn;

    private static final SecureFlagPolicy[] $values() [...] // Inlined contents

    static {
        SecureFlagPolicy.Inherit = new SecureFlagPolicy("Inherit", 0);
        SecureFlagPolicy.SecureOn = new SecureFlagPolicy("SecureOn", 1);
        SecureFlagPolicy.SecureOff = new SecureFlagPolicy("SecureOff", 2);
        SecureFlagPolicy.$VALUES = new SecureFlagPolicy[]{SecureFlagPolicy.Inherit, SecureFlagPolicy.SecureOn, SecureFlagPolicy.SecureOff};
    }

    private SecureFlagPolicy(String s, int v) {
        super(s, v);
    }

    public static SecureFlagPolicy valueOf(String s) {
        return (SecureFlagPolicy)Enum.valueOf(SecureFlagPolicy.class, s);
    }

    public static SecureFlagPolicy[] values() {
        return (SecureFlagPolicy[])SecureFlagPolicy.$VALUES.clone();
    }
}

