package com.kakao.kandinsky.textedit.ui;

import com.kakao.kandinsky.textedit.R.drawable;
import com.kakao.kandinsky.textedit.R.string;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001A\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\bj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/textedit/ui/EditState;", "", "defaultIcon", "", "selectedIcon", "contentDescription", "(Ljava/lang/String;IIII)V", "getContentDescription", "()I", "getDefaultIcon", "getSelectedIcon", "KEYBOARD", "FONT", "TEXT_COLOR", "BACKGROUND_COLOR", "textedit_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class EditState extends Enum {
    private static final a $ENTRIES;
    private static final EditState[] $VALUES;
    public static final enum EditState BACKGROUND_COLOR;
    public static final enum EditState FONT;
    public static final enum EditState KEYBOARD;
    public static final enum EditState TEXT_COLOR;
    private final int contentDescription;
    private final int defaultIcon;
    private final int selectedIcon;

    private static final EditState[] $values() [...] // Inlined contents

    static {
        EditState.KEYBOARD = new EditState("KEYBOARD", 0, drawable.tab_keypad, drawable.tab_keypad_on, string.cd_menu_keyboard);
        EditState.FONT = new EditState("FONT", 1, drawable.tab_fontstyle, drawable.tab_fontstyle_on, string.cd_menu_text_style);
        EditState.TEXT_COLOR = new EditState("TEXT_COLOR", 2, drawable.tab_text_color, drawable.tab_text_color_on, string.cd_menu_text_color);
        EditState.BACKGROUND_COLOR = new EditState("BACKGROUND_COLOR", 3, drawable.tab_backgound_color, drawable.tab_backgound_color, string.cd_menu_background_color);
        EditState[] arr_editState = {EditState.KEYBOARD, EditState.FONT, EditState.TEXT_COLOR, EditState.BACKGROUND_COLOR};
        EditState.$VALUES = arr_editState;
        A.checkNotNullParameter(arr_editState, "entries");
        EditState.$ENTRIES = new EnumEntriesList(arr_editState);
    }

    private EditState(String s, int v, int v1, int v2, int v3) {
        super(s, v);
        this.defaultIcon = v1;
        this.selectedIcon = v2;
        this.contentDescription = v3;
    }

    public final int getContentDescription() {
        return this.contentDescription;
    }

    public final int getDefaultIcon() {
        return this.defaultIcon;
    }

    public static a getEntries() {
        return EditState.$ENTRIES;
    }

    public final int getSelectedIcon() {
        return this.selectedIcon;
    }

    public static EditState valueOf(String s) {
        return (EditState)Enum.valueOf(EditState.class, s);
    }

    public static EditState[] values() {
        return (EditState[])EditState.$VALUES.clone();
    }
}

