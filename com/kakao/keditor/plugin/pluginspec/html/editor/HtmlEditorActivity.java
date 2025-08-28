package com.kakao.keditor.plugin.pluginspec.html.editor;

import U7.a;
import U7.r;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.widget.EditText;
import androidx.activity.ComponentActivity;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import com.kakao.common.util.UnitConversionKt;
import com.kakao.common.view.SoftInputKt;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.plugin.R.color;
import com.kakao.keditor.plugin.R.dimen;
import com.kakao.keditor.plugin.R.integer;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.databinding.KeActivityHtmlEditorBinding;
import com.kakao.keditor.plugin.itemspec.html.HtmlItem;
import com.kakao.keditor.plugin.pluginspec.html.editor.actions.Action;
import com.kakao.keditor.plugin.pluginspec.html.editor.actions.OnCloseClicked;
import com.kakao.keditor.plugin.pluginspec.html.editor.actions.OnConfirmClicked;
import com.kakao.keditor.plugin.pluginspec.html.editor.view.HtmlEditScrollView;
import com.kakao.keditor.standard.EditTextStandardKt;
import java.io.Serializable;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.text.T;
import l.w;
import n1.c;
import u0.h;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000F\u0010\u0006\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000F\u0010\u0007\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001A\u00020\u00042\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\r\u001A\u00020\u00042\u0006\u0010\f\u001A\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u000BJ\u000F\u0010\u000E\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u000E\u0010\u0003R\"\u0010\u0010\u001A\u00020\u000F8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001B\u0010\u001B\u001A\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001A\u0004\b\u0019\u0010\u001A¨\u0006\u001C"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/html/editor/HtmlEditorActivity;", "Ll/w;", "<init>", "()V", "Lkotlin/L;", "initView", "initViewModel", "saveCurrentState", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "finish", "Lcom/kakao/keditor/plugin/databinding/KeActivityHtmlEditorBinding;", "binding", "Lcom/kakao/keditor/plugin/databinding/KeActivityHtmlEditorBinding;", "getBinding", "()Lcom/kakao/keditor/plugin/databinding/KeActivityHtmlEditorBinding;", "setBinding", "(Lcom/kakao/keditor/plugin/databinding/KeActivityHtmlEditorBinding;)V", "Lcom/kakao/keditor/plugin/pluginspec/html/editor/HtmlViewModel;", "vm$delegate", "Lkotlin/l;", "getVm", "()Lcom/kakao/keditor/plugin/pluginspec/html/editor/HtmlViewModel;", "vm", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class HtmlEditorActivity extends w {
    public KeActivityHtmlEditorBinding binding;
    private final l vm$delegate;

    public HtmlEditorActivity() {
        super();
        com.kakao.keditor.plugin.pluginspec.html.editor.HtmlEditorActivity.special..inlined.viewModels.default.1 htmlEditorActivity$special$$inlined$viewModels$default$10 = new a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.vm$delegate = new ViewModelLazy(G.getOrCreateKotlinClass(HtmlViewModel.class), new a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, htmlEditorActivity$special$$inlined$viewModels$default$10, new a(this) {
            final a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
    }

    @Override  // android.app.Activity
    public void finish() {
        SoftInputKt.hideSoftInput(this);
        super.finish();
    }

    public final KeActivityHtmlEditorBinding getBinding() {
        KeActivityHtmlEditorBinding keActivityHtmlEditorBinding0 = this.binding;
        if(keActivityHtmlEditorBinding0 != null) {
            return keActivityHtmlEditorBinding0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    private final HtmlViewModel getVm() {
        return (HtmlViewModel)this.vm$delegate.getValue();
    }

    private final void initView() {
        HtmlEditScrollView htmlEditScrollView0 = this.getBinding().keHtmlCode;
        htmlEditScrollView0.setLineNumberPaddingLeft(htmlEditScrollView0.getResources().getDimensionPixelSize(dimen.ke_html_line_padding_left));
        htmlEditScrollView0.setLineNumberPaddingRight(htmlEditScrollView0.getResources().getDimensionPixelSize(dimen.ke_html_line_padding_right));
        htmlEditScrollView0.setTextColor(h.getColor(this, color.ke_color_text));
        Keditor keditor0 = Keditor.INSTANCE;
        Object object0 = keditor0.getConfig().get("html_extra_line_spacing");
        Double double0 = null;
        if(!(object0 instanceof Double)) {
            object0 = null;
        }
        Double double1 = (Double)object0;
        if(double1 == null) {
            double1 = null;
        }
        htmlEditScrollView0.setLineSpacingExtra((double1 == null ? UnitConversionKt.dp2px(htmlEditScrollView0.getResources().getInteger(integer.ke_html_extra_line_spacing)) : UnitConversionKt.dp2px(((float)(((double)double1))))));
        Object object1 = keditor0.getConfig().get("html_text_size");
        if(!(object1 instanceof Double)) {
            object1 = null;
        }
        if(((Double)object1) != null) {
            double0 = (Double)object1;
        }
        if(double0 != null) {
            htmlEditScrollView0.setTextSize(((float)double0.doubleValue()));
        }
        EditTextStandardKt.onTextChanged(htmlEditScrollView0.getEditText(), new r() {
            {
                HtmlEditorActivity.this = htmlEditorActivity0;
                super(4);
            }

            public final U7.l invoke(CharSequence charSequence0, int v, int v1, int v2) {
                A.checkNotNullParameter(charSequence0, "text");
                return new U7.l(charSequence0) {
                    final CharSequence $text;

                    {
                        HtmlEditorActivity.this = htmlEditorActivity0;
                        this.$text = charSequence0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Editable)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Editable editable0) {
                        A.checkNotNullParameter(editable0, "it");
                        HtmlEditorActivity.this.getBinding().setIsAttachable(!T.isBlank(this.$text));
                    }
                };
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((CharSequence)object0), ((Number)object1).intValue(), ((Number)object2).intValue(), ((Number)object3).intValue());
            }
        });
    }

    private final void initViewModel() {
        this.getVm().getHtmlItem().observe(this, new com.kakao.keditor.plugin.pluginspec.html.editor.a(this, 0));
        this.getVm().getAction().observe(this, new com.kakao.keditor.plugin.pluginspec.html.editor.a(this, 1));
    }

    private static final void initViewModel$lambda$3(HtmlEditorActivity htmlEditorActivity0, HtmlItem htmlItem0) {
        A.checkNotNullParameter(htmlEditorActivity0, "this$0");
        EditText editText0 = htmlEditorActivity0.getBinding().keHtmlCode.getEditText();
        editText0.setText(htmlItem0.getSource());
        editText0.requestFocus();
        editText0.setSelection(0);
    }

    private static final void initViewModel$lambda$5(HtmlEditorActivity htmlEditorActivity0, Action action0) {
        A.checkNotNullParameter(htmlEditorActivity0, "this$0");
        if(A.areEqual(action0, OnCloseClicked.INSTANCE)) {
            Keditor.clickEvent$default(Keditor.INSTANCE, "kHtml", "close", null, 4, null);
            htmlEditorActivity0.finish();
            return;
        }
        if(A.areEqual(action0, OnConfirmClicked.INSTANCE)) {
            Keditor.clickEvent$default(Keditor.INSTANCE, "kHtml", "confirm", null, 4, null);
            htmlEditorActivity0.setResult(-1, htmlEditorActivity0.getIntent());
            htmlEditorActivity0.saveCurrentState();
            Intent intent0 = htmlEditorActivity0.getIntent();
            intent0.putExtra("data", ((Serializable)htmlEditorActivity0.getVm().getHtmlItem().getValue()));
            intent0.putExtra("is_edit_flag", ((Serializable)htmlEditorActivity0.getVm().isEditMode().getValue()));
            htmlEditorActivity0.finish();
        }
    }

    @Override  // androidx.fragment.app.O
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        W w0 = i.setContentView(this, layout.ke_activity_html_editor);
        A.checkNotNullExpressionValue(w0, "setContentView(...)");
        this.setBinding(((KeActivityHtmlEditorBinding)w0));
        this.getBinding().setVm(this.getVm());
        this.initView();
        this.initViewModel();
    }

    @Override  // androidx.activity.ComponentActivity
    public void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        super.onSaveInstanceState(bundle0);
        this.saveCurrentState();
    }

    private final void saveCurrentState() {
        this.getVm().setCode(this.getBinding().keHtmlCode.getEditText().getText().toString());
    }

    public final void setBinding(KeActivityHtmlEditorBinding keActivityHtmlEditorBinding0) {
        A.checkNotNullParameter(keActivityHtmlEditorBinding0, "<set-?>");
        this.binding = keActivityHtmlEditorBinding0;
    }
}

