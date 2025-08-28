package com.kakao.keditor.plugin.pluginspec.grammarcheck;

public final class a implements Runnable {
    public final GrammarCheckActivity b;
    public final GrammarRequest c;

    public a(GrammarCheckActivity grammarCheckActivity0, GrammarRequest grammarRequest0) {
        super();
        this.b = grammarCheckActivity0;
        this.c = grammarRequest0;
    }

    @Override
    public final void run() {
        com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckActivity.initViewModel.2.invoke$lambda$1(this.b, this.c);
    }
}

