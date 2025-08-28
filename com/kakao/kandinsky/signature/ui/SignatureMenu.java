package com.kakao.kandinsky.signature.ui;

import com.kakao.kandinsky.signature.R.drawable;
import com.kakao.kandinsky.signature.R.string;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001B\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/kandinsky/signature/ui/SignatureMenu;", "", "titleResId", "", "iconResId", "(Ljava/lang/String;III)V", "getIconResId", "()I", "getTitleResId", "Text", "Image", "History", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SignatureMenu extends Enum {
    private static final a $ENTRIES;
    private static final SignatureMenu[] $VALUES;
    public static final enum SignatureMenu History;
    public static final enum SignatureMenu Image;
    public static final enum SignatureMenu Text;
    private final int iconResId;
    private final int titleResId;

    private static final SignatureMenu[] $values() [...] // Inlined contents

    static {
        SignatureMenu.Text = new SignatureMenu("Text", 0, string.signature_menu_text, drawable.menu_text);
        SignatureMenu.Image = new SignatureMenu("Image", 1, string.signature_menu_image, drawable.menu_image);
        SignatureMenu.History = new SignatureMenu("History", 2, string.signature_menu_history, drawable.menu_history);
        SignatureMenu[] arr_signatureMenu = {SignatureMenu.Text, SignatureMenu.Image, SignatureMenu.History};
        SignatureMenu.$VALUES = arr_signatureMenu;
        A.checkNotNullParameter(arr_signatureMenu, "entries");
        SignatureMenu.$ENTRIES = new EnumEntriesList(arr_signatureMenu);
    }

    private SignatureMenu(String s, int v, int v1, int v2) {
        super(s, v);
        this.titleResId = v1;
        this.iconResId = v2;
    }

    public static a getEntries() {
        return SignatureMenu.$ENTRIES;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    public static SignatureMenu valueOf(String s) {
        return (SignatureMenu)Enum.valueOf(SignatureMenu.class, s);
    }

    public static SignatureMenu[] values() {
        return (SignatureMenu[])SignatureMenu.$VALUES.clone();
    }
}

