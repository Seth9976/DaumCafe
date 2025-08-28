package com.kakao.kandinsky.filter.contract;

import kotlin.Metadata;
import kotlin.enums.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001D\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001A\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/enums/a;", "Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "effectMenuList", "Lkotlin/enums/a;", "getEffectMenuList", "()Lkotlin/enums/a;", "filter_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class MenuKt {
    private static final a effectMenuList;

    static {
        MenuKt.effectMenuList = EffectMenu.getEntries();
    }

    public static final a getEffectMenuList() {
        return MenuKt.effectMenuList;
    }
}

