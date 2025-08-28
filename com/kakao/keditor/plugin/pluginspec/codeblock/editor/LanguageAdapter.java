package com.kakao.keditor.plugin.pluginspec.codeblock.editor;

import A9.a;
import U7.l;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.plugin.databinding.KeItemCodeBlockEditorLanguageBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u000E\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u001B\u0012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\r\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u001F\u0010\u0013\u001A\u00020\u00052\u0006\u0010\u0011\u001A\u00020\u00022\u0006\u0010\u0012\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R(\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00040\u00168\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR$\u0010\u001D\u001A\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/LanguageAdapter;", "Landroidx/recyclerview/widget/Q0;", "Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/LanguageAdapter$LanguageViewHolder;", "Lkotlin/Function1;", "", "Lkotlin/L;", "onItemClicked", "<init>", "(LU7/l;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/LanguageAdapter$LanguageViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/LanguageAdapter$LanguageViewHolder;I)V", "LU7/l;", "", "supportedLanguages", "Ljava/util/List;", "getSupportedLanguages", "()Ljava/util/List;", "setSupportedLanguages", "(Ljava/util/List;)V", "selectedLanguage", "Ljava/lang/String;", "getSelectedLanguage", "()Ljava/lang/String;", "setSelectedLanguage", "(Ljava/lang/String;)V", "LanguageViewHolder", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class LanguageAdapter extends Q0 {
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001A\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/LanguageAdapter$LanguageViewHolder;", "Landroidx/recyclerview/widget/z1;", "Lcom/kakao/keditor/plugin/databinding/KeItemCodeBlockEditorLanguageBinding;", "binding", "<init>", "(Lcom/kakao/keditor/plugin/databinding/KeItemCodeBlockEditorLanguageBinding;)V", "Lcom/kakao/keditor/plugin/databinding/KeItemCodeBlockEditorLanguageBinding;", "getBinding", "()Lcom/kakao/keditor/plugin/databinding/KeItemCodeBlockEditorLanguageBinding;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class LanguageViewHolder extends z1 {
        private final KeItemCodeBlockEditorLanguageBinding binding;

        public LanguageViewHolder(KeItemCodeBlockEditorLanguageBinding keItemCodeBlockEditorLanguageBinding0) {
            A.checkNotNullParameter(keItemCodeBlockEditorLanguageBinding0, "binding");
            super(keItemCodeBlockEditorLanguageBinding0.getRoot());
            this.binding = keItemCodeBlockEditorLanguageBinding0;
        }

        public final KeItemCodeBlockEditorLanguageBinding getBinding() {
            return this.binding;
        }
    }

    private final l onItemClicked;
    private String selectedLanguage;
    private List supportedLanguages;

    public LanguageAdapter(l l0) {
        A.checkNotNullParameter(l0, "onItemClicked");
        super();
        this.onItemClicked = l0;
        this.supportedLanguages = h0.emptyList();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.supportedLanguages.size();
    }

    public final String getSelectedLanguage() {
        return this.selectedLanguage;
    }

    public final List getSupportedLanguages() {
        return this.supportedLanguages;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        this.onBindViewHolder(((LanguageViewHolder)z10), v);
    }

    public void onBindViewHolder(LanguageViewHolder languageAdapter$LanguageViewHolder0, int v) {
        A.checkNotNullParameter(languageAdapter$LanguageViewHolder0, "holder");
        String s = (String)this.supportedLanguages.get(v);
        languageAdapter$LanguageViewHolder0.getBinding().setLanguage(s);
        languageAdapter$LanguageViewHolder0.getBinding().setIsSelected(A.areEqual(s, this.selectedLanguage));
        languageAdapter$LanguageViewHolder0.getBinding().getRoot().setOnClickListener(new a(17, this, s));
    }

    private static final void onBindViewHolder$lambda$0(LanguageAdapter languageAdapter0, String s, View view0) {
        A.checkNotNullParameter(languageAdapter0, "this$0");
        A.checkNotNullParameter(s, "$language");
        languageAdapter0.onItemClicked.invoke(s);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        return this.onCreateViewHolder(viewGroup0, v);
    }

    public LanguageViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        KeItemCodeBlockEditorLanguageBinding keItemCodeBlockEditorLanguageBinding0 = KeItemCodeBlockEditorLanguageBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(keItemCodeBlockEditorLanguageBinding0, "inflate(...)");
        return new LanguageViewHolder(keItemCodeBlockEditorLanguageBinding0);
    }

    public final void setSelectedLanguage(String s) {
        this.selectedLanguage = s;
    }

    public final void setSupportedLanguages(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.supportedLanguages = list0;
    }
}

