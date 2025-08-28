package com.kakao.keditor.plugin.pluginspec.html.editor;

import android.view.View;
import androidx.lifecycle.D0;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import com.kakao.keditor.plugin.itemspec.html.HtmlItem;
import com.kakao.keditor.plugin.pluginspec.html.editor.actions.OnCloseClicked;
import com.kakao.keditor.plugin.pluginspec.html.editor.actions.OnConfirmClicked;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001A\u00020\b2\u0006\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\r\u0010\u000EJ\u0015\u0010\u000F\u001A\u00020\b2\u0006\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\u000F\u0010\u000ER\u001D\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0014\u0010\u0015R%\u0010\u0018\u001A\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u00108\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001A\u0004\b\u0018\u0010\u0015R\u001D\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00190\u00108\u0006¢\u0006\f\n\u0004\b\u001A\u0010\u0013\u001A\u0004\b\u001B\u0010\u0015¨\u0006\u001C"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/html/editor/HtmlViewModel;", "Landroidx/lifecycle/D0;", "Landroidx/lifecycle/r0;", "handle", "<init>", "(Landroidx/lifecycle/r0;)V", "", "code", "Lkotlin/L;", "setCode", "(Ljava/lang/String;)V", "Landroid/view/View;", "v", "onCloseClicked", "(Landroid/view/View;)V", "onConfirmClicked", "Landroidx/lifecycle/X;", "Lcom/kakao/keditor/plugin/pluginspec/html/editor/actions/Action;", "action", "Landroidx/lifecycle/X;", "getAction", "()Landroidx/lifecycle/X;", "", "kotlin.jvm.PlatformType", "isEditMode", "Lcom/kakao/keditor/plugin/itemspec/html/HtmlItem;", "htmlItem", "getHtmlItem", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class HtmlViewModel extends D0 {
    private final X action;
    private final X htmlItem;
    private final X isEditMode;

    public HtmlViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        this.action = new X();
        this.isEditMode = new X(Boolean.valueOf(r00.get("data") != null));
        this.htmlItem = r00.getLiveData("data", new HtmlItem());
    }

    public final X getAction() {
        return this.action;
    }

    public final X getHtmlItem() {
        return this.htmlItem;
    }

    public final X isEditMode() {
        return this.isEditMode;
    }

    public final void onCloseClicked(View view0) {
        A.checkNotNullParameter(view0, "v");
        this.action.setValue(OnCloseClicked.INSTANCE);
    }

    public final void onConfirmClicked(View view0) {
        A.checkNotNullParameter(view0, "v");
        this.action.setValue(OnConfirmClicked.INSTANCE);
    }

    public final void setCode(String s) {
        A.checkNotNullParameter(s, "code");
        HtmlItem htmlItem0 = (HtmlItem)this.htmlItem.getValue();
        if(htmlItem0 != null) {
            htmlItem0.setSource(s);
        }
    }
}

