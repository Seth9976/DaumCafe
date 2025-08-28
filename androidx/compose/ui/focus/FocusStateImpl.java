package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\n\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001A\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001A\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\b\u0010\u0007R\u0014\u0010\n\u001A\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\n\u0010\u0007j\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u000F"}, d2 = {"Landroidx/compose/ui/focus/FocusStateImpl;", "", "Landroidx/compose/ui/focus/D;", "<init>", "(Ljava/lang/String;I)V", "", "isFocused", "()Z", "getHasFocus", "hasFocus", "isCaptured", "Active", "ActiveParent", "Captured", "Inactive", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class FocusStateImpl extends Enum implements D {
    private static final FocusStateImpl[] $VALUES;
    public static final enum FocusStateImpl Active;
    public static final enum FocusStateImpl ActiveParent;
    public static final enum FocusStateImpl Captured;
    public static final enum FocusStateImpl Inactive;

    private static final FocusStateImpl[] $values() [...] // Inlined contents

    static {
        FocusStateImpl.Active = new FocusStateImpl("Active", 0);
        FocusStateImpl.ActiveParent = new FocusStateImpl("ActiveParent", 1);
        FocusStateImpl.Captured = new FocusStateImpl("Captured", 2);
        FocusStateImpl.Inactive = new FocusStateImpl("Inactive", 3);
        FocusStateImpl.$VALUES = new FocusStateImpl[]{FocusStateImpl.Active, FocusStateImpl.ActiveParent, FocusStateImpl.Captured, FocusStateImpl.Inactive};
    }

    private FocusStateImpl(String s, int v) {
        super(s, v);
    }

    @Override  // androidx.compose.ui.focus.D
    public boolean getHasFocus() {
        switch(E.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                return true;
            }
            case 4: {
                return false;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // androidx.compose.ui.focus.D
    public boolean isCaptured() {
        switch(E.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return true;
            }
            case 2: 
            case 3: 
            case 4: {
                return false;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // androidx.compose.ui.focus.D
    public boolean isFocused() {
        switch(E.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: 
            case 2: {
                return true;
            }
            case 3: 
            case 4: {
                return false;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static FocusStateImpl valueOf(String s) {
        return (FocusStateImpl)Enum.valueOf(FocusStateImpl.class, s);
    }

    public static FocusStateImpl[] values() {
        return (FocusStateImpl[])FocusStateImpl.$VALUES.clone();
    }
}

