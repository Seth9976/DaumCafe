package com.kakao.keditor.plugin.pluginspec.html.editor;

import androidx.lifecycle.Y;
import com.kakao.keditor.plugin.itemspec.html.HtmlItem;
import com.kakao.keditor.plugin.pluginspec.html.editor.actions.Action;
import e9.e;
import e9.f;
import e9.g;
import net.daum.android.cafe.model.Article;

public final class a implements Y {
    public final int b;
    public final Object c;

    public a(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        switch(this.b) {
            case 0: {
                HtmlEditorActivity.initViewModel$lambda$3(((HtmlEditorActivity)this.c), ((HtmlItem)object0));
                return;
            }
            case 1: {
                HtmlEditorActivity.initViewModel$lambda$5(((HtmlEditorActivity)this.c), ((Action)object0));
                return;
            }
            default: {
                ((g)this.c).getClass();
                int v = f.a[((e9.a)object0).getType().ordinal()];
                e e0 = ((g)this.c).o;
                if(v == 1) {
                    e0.onRemove(((Article)((e9.a)object0).getBundle().getSerializable("ARTICLE")));
                }
                else if(v != 2) {
                    return;
                }
                e0.onUpdate(((Article)((e9.a)object0).getBundle().getSerializable("ORIGIN_ARTICLE")), ((Article)((e9.a)object0).getBundle().getSerializable("MOVED_ARTICLE")));
            }
        }
    }
}

