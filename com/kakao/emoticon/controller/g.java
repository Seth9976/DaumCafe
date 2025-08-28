package com.kakao.emoticon.controller;

import kotlin.jvm.internal.A;

public final class g implements b {
    public final l a;

    public g(l l0) {
        super();
        this.a = l0;
    }

    @Override  // com.kakao.emoticon.controller.b
    public void onFailure(com.kakao.emoticon.net.b b0) {
        A.checkNotNullParameter(b0, "errorResult");
        l l0 = this.a;
        if(l.access$isDestroy$p(l0)) {
            return;
        }
        if(EmoticonManager.INSTANCE.getAllEmoticonList().isEmpty()) {
            l.access$showEmptyView(l0);
            return;
        }
        l.access$reloadEmoticonTabs(l0);
        l.access$hideEmptyView(l0);
    }

    @Override  // com.kakao.emoticon.controller.b
    public void onSuccess() {
        l l0 = this.a;
        if(l.access$isDestroy$p(l0)) {
            return;
        }
        l.access$hideEmptyView(l0);
        l.access$reloadEmoticonTabs(l0);
    }
}

