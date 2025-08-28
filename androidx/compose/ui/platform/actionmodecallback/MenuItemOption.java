package androidx.compose.ui.platform.actionmodecallback;

import X.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001A\u00020\u00038F¢\u0006\u0006\u001A\u0004\b\n\u0010\u0006j\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u000F"}, d2 = {"Landroidx/compose/ui/platform/actionmodecallback/MenuItemOption;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "order", "getOrder", "titleResource", "getTitleResource", "Copy", "Paste", "Cut", "SelectAll", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class MenuItemOption extends Enum {
    private static final MenuItemOption[] $VALUES;
    public static final enum MenuItemOption Copy;
    public static final enum MenuItemOption Cut;
    public static final enum MenuItemOption Paste;
    public static final enum MenuItemOption SelectAll;
    private final int id;
    private final int order;

    private static final MenuItemOption[] $values() [...] // Inlined contents

    static {
        MenuItemOption.Copy = new MenuItemOption("Copy", 0, 0);
        MenuItemOption.Paste = new MenuItemOption("Paste", 1, 1);
        MenuItemOption.Cut = new MenuItemOption("Cut", 2, 2);
        MenuItemOption.SelectAll = new MenuItemOption("SelectAll", 3, 3);
        MenuItemOption.$VALUES = new MenuItemOption[]{MenuItemOption.Copy, MenuItemOption.Paste, MenuItemOption.Cut, MenuItemOption.SelectAll};
    }

    private MenuItemOption(String s, int v, int v1) {
        super(s, v);
        this.id = v1;
        this.order = v1;
    }

    public final int getId() {
        return this.id;
    }

    public final int getOrder() {
        return this.order;
    }

    public final int getTitleResource() {
        switch(b.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return 0x1040001;
            }
            case 2: {
                return 0x104000B;
            }
            case 3: {
                return 0x1040003;
            }
            case 4: {
                return 0x104000D;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static MenuItemOption valueOf(String s) {
        return (MenuItemOption)Enum.valueOf(MenuItemOption.class, s);
    }

    public static MenuItemOption[] values() {
        return (MenuItemOption[])MenuItemOption.$VALUES.clone();
    }
}

