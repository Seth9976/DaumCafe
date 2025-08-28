package com.kakao.keditor.plugin.pluginspec.codeblock.editor;

import android.view.View;
import androidx.lifecycle.D0;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import com.google.common.base.z;
import com.kakao.keditor.plugin.itemspec.codeblock.CodeBlockItem;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.actions.OnChangeLanguageClicked;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.actions.OnCloseClicked;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.actions.OnConfirmClicked;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.N;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001A\u00020\b2\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000F\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u000F\u0010\u0010J\u0015\u0010\u0011\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010R\u001D\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0017\u0010\u0018R%\u0010\u001B\u001A\u0010\u0012\f\u0012\n \u001A*\u0004\u0018\u00010\u00190\u00190\u00138\u0006¢\u0006\f\n\u0004\b\u001B\u0010\u0016\u001A\u0004\b\u001B\u0010\u0018R\u001D\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001C0\u00138\u0006¢\u0006\f\n\u0004\b\u001D\u0010\u0016\u001A\u0004\b\u001E\u0010\u0018RR\u0010!\u001A2\u0012.\u0012,\u0012\u0004\u0012\u00020\u0006 \u001A*\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001Fj\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001` 0\u001Fj\b\u0012\u0004\u0012\u00020\u0006` 0\u00138\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001A\u0004\b\"\u0010\u0018\"\u0004\b#\u0010$R*\u0010%\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00138\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b%\u0010\u0016\u001A\u0004\b&\u0010\u0018\"\u0004\b\'\u0010$¨\u0006("}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/CodeBlockViewModel;", "Landroidx/lifecycle/D0;", "Landroidx/lifecycle/r0;", "handle", "<init>", "(Landroidx/lifecycle/r0;)V", "", "language", "Lkotlin/L;", "setLanguage", "(Ljava/lang/String;)V", "code", "setCode", "Landroid/view/View;", "v", "onCloseClicked", "(Landroid/view/View;)V", "onConfirmClicked", "onChangeLanguageClicked", "Landroidx/lifecycle/X;", "Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/actions/Action;", "action", "Landroidx/lifecycle/X;", "getAction", "()Landroidx/lifecycle/X;", "", "kotlin.jvm.PlatformType", "isEditMode", "Lcom/kakao/keditor/plugin/itemspec/codeblock/CodeBlockItem;", "codeBlockItem", "getCodeBlockItem", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "supportedLanguages", "getSupportedLanguages", "setSupportedLanguages", "(Landroidx/lifecycle/X;)V", "currentLanguage", "getCurrentLanguage", "setCurrentLanguage", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CodeBlockViewModel extends D0 {
    private final X action;
    private final X codeBlockItem;
    private X currentLanguage;
    private final X isEditMode;
    private X supportedLanguages;

    public CodeBlockViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        this.action = new X();
        this.isEditMode = new X(Boolean.valueOf(r00.get("data") != null));
        X x0 = r00.getLiveData("data", new CodeBlockItem());
        this.codeBlockItem = x0;
        ArrayList arrayList0 = (ArrayList)r00.get("languages");
        if(arrayList0 == null) {
            throw new IllegalArgumentException("Missing String Array extra LANGUAGES: CodeBlockItem");
        }
        this.supportedLanguages = new X(arrayList0);
        this.currentLanguage = new X();
        CodeBlockItem codeBlockItem0 = (CodeBlockItem)x0.getValue();
        ArrayList arrayList1 = (ArrayList)this.supportedLanguages.getValue();
        String s = null;
        if(arrayList1 == null) {
        label_23:
            ArrayList arrayList2 = (ArrayList)this.supportedLanguages.getValue();
            if(arrayList2 != null) {
                s = (String)s0.firstOrNull(arrayList2);
            }
        }
        else {
            Object object0 = null;
            for(Object object1: arrayList1) {
                if(N.equals(((String)object1), (codeBlockItem0 == null ? null : codeBlockItem0.getLanguageName()), true)) {
                    object0 = object1;
                    break;
                }
            }
            if(((String)object0) != null) {
                s = (String)object0;
                this.setLanguage(s);
                return;
            }
            goto label_23;
        }
        this.setLanguage(s);
    }

    public final X getAction() {
        return this.action;
    }

    public final X getCodeBlockItem() {
        return this.codeBlockItem;
    }

    public final X getCurrentLanguage() {
        return this.currentLanguage;
    }

    public final X getSupportedLanguages() {
        return this.supportedLanguages;
    }

    public final X isEditMode() {
        return this.isEditMode;
    }

    public final void onChangeLanguageClicked(View view0) {
        A.checkNotNullParameter(view0, "v");
        this.action.setValue(OnChangeLanguageClicked.INSTANCE);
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
        CodeBlockItem codeBlockItem0 = (CodeBlockItem)this.codeBlockItem.getValue();
        if(codeBlockItem0 != null) {
            codeBlockItem0.setCode(s);
        }
    }

    public final void setCurrentLanguage(X x0) {
        A.checkNotNullParameter(x0, "<set-?>");
        this.currentLanguage = x0;
    }

    public final void setLanguage(String s) {
        String s1;
        CodeBlockItem codeBlockItem0 = (CodeBlockItem)this.codeBlockItem.getValue();
        if(codeBlockItem0 != null) {
            if(s == null) {
                s1 = "";
            }
            else {
                s1 = z.m(Locale.ROOT, "ROOT", s, Locale.ROOT, "toLowerCase(...)");
                if(s1 == null) {
                    s1 = "";
                }
            }
            codeBlockItem0.setLanguageName(s1);
        }
        this.currentLanguage.setValue(s);
    }

    public final void setSupportedLanguages(X x0) {
        A.checkNotNullParameter(x0, "<set-?>");
        this.supportedLanguages = x0;
    }
}

