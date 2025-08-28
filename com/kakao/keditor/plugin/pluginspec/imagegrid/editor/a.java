package com.kakao.keditor.plugin.pluginspec.imagegrid.editor;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;

public final class a implements c {
    public final int b;
    public final ImageGridEditorActivity c;

    public a(ImageGridEditorActivity imageGridEditorActivity0, int v) {
        this.b = v;
        this.c = imageGridEditorActivity0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        switch(this.b) {
            case 0: {
                ImageGridEditorActivity.onCreate$lambda$3$lambda$1(this.c, ((ActivityResult)object0));
                return;
            }
            case 1: {
                ImageGridEditorActivity.onCreate$lambda$3$lambda$2(this.c, ((ActivityResult)object0));
                return;
            }
            case 2: {
                com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridEditorActivity.cellEditorOpener.1.cellEditorResultLauncher$lambda$1(this.c, ((ActivityResult)object0));
                return;
            }
            default: {
                com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridEditorActivity.cellPickerOpener.1.cellPickerResultLauncher$lambda$1(this.c, ((ActivityResult)object0));
            }
        }
    }
}

