package com.kakao.keditor.plugin.pluginspec.codeblock.editor;

import android.view.View.OnClickListener;
import android.view.View;

public final class a implements View.OnClickListener {
    public final CodeBlockEditorActivity b;

    public a(CodeBlockEditorActivity codeBlockEditorActivity0) {
        super();
        this.b = codeBlockEditorActivity0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        CodeBlockEditorActivity.initView$lambda$2$lambda$0(this.b, view0);
    }
}

