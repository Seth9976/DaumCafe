package com.kakao.keditor.plugin.pluginspec.codeblock.editor;

public final class c implements Runnable {
    public final CodeBlockEditorActivity b;

    public c(CodeBlockEditorActivity codeBlockEditorActivity0) {
        super();
        this.b = codeBlockEditorActivity0;
    }

    @Override
    public final void run() {
        com.kakao.keditor.plugin.pluginspec.codeblock.editor.CodeBlockEditorActivity.initViewModel.3.invoke$lambda$1$lambda$0(this.b);
    }
}

