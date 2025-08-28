package com.kakao.keditor.plugin.itemspec.menulistener;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/menulistener/CodeMenuClickListener;", "", "Lkotlin/L;", "onItemEditClicked", "()V", "onRemoveMenuClicked", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface CodeMenuClickListener {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void onItemEditClicked(CodeMenuClickListener codeMenuClickListener0) {
        }

        public static void onRemoveMenuClicked(CodeMenuClickListener codeMenuClickListener0) {
        }
    }

    void onItemEditClicked();

    void onRemoveMenuClicked();
}

