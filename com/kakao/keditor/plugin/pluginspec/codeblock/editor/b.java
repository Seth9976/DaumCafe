package com.kakao.keditor.plugin.pluginspec.codeblock.editor;

import androidx.lifecycle.Y;
import java.util.ArrayList;

public final class b implements Y {
    public final int b;
    public final CodeBlockEditorActivity c;

    public b(CodeBlockEditorActivity codeBlockEditorActivity0, int v) {
        this.b = v;
        this.c = codeBlockEditorActivity0;
        super();
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        if(this.b != 0) {
            CodeBlockEditorActivity.initViewModel$lambda$7(this.c, ((String)object0));
            return;
        }
        CodeBlockEditorActivity.initViewModel$lambda$6(this.c, ((ArrayList)object0));
    }
}

