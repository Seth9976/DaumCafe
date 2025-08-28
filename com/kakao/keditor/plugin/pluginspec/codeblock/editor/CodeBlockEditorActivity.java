package com.kakao.keditor.plugin.pluginspec.codeblock.editor;

import U7.a;
import U7.r;
import U7.v;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation.Callback;
import android.view.WindowInsetsAnimation;
import android.widget.EditText;
import androidx.activity.ComponentActivity;
import androidx.activity.G;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.P;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.common.util.UnitConversionKt;
import com.kakao.common.view.SoftInputInfo;
import com.kakao.common.view.SoftInputKt;
import com.kakao.common.view.SoftInputWindowFrameDetector;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.base.KeditorBaseAppCompatActivity;
import com.kakao.keditor.plugin.R.color;
import com.kakao.keditor.plugin.R.dimen;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.integer;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.databinding.KeActivityCodeBlockEditorBinding;
import com.kakao.keditor.plugin.databinding.KeViewCodeBlockLanguageOverlayBinding;
import com.kakao.keditor.plugin.itemspec.codeblock.CodeBlockItem;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.actions.Action;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.actions.OnChangeLanguageClicked;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.actions.OnCloseClicked;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.actions.OnConfirmClicked;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.view.CodeEditScrollView;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.view.LanguageOverlay;
import com.kakao.keditor.standard.EditTextStandardKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.text.T;
import n1.c;
import u0.h;

@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0005*\u0001H\b\u0000\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0014\u00A2\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\u0004H\u0014\u00A2\u0006\u0004\b\n\u0010\bJ\u000F\u0010\u000B\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u000B\u0010\u0003J\u000F\u0010\f\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\f\u0010\u0003J\u000F\u0010\r\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\r\u0010\u0003J\u000F\u0010\u000E\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u000E\u0010\u0003J\u0019\u0010\u0011\u001A\u00020\u00062\b\b\u0002\u0010\u0010\u001A\u00020\u000FH\u0002\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0003J\u000F\u0010\u0014\u001A\u00020\u0006H\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0003J\u000F\u0010\u0015\u001A\u00020\u0006H\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0003J\u000F\u0010\u0016\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0016\u0010\u0003R\"\u0010\u0018\u001A\u00020\u00178\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\"\u0010\u001F\u001A\u00020\u001E8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001A\u00020%8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\b&\u0010\'\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001A\u00020,8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\b-\u0010.\u001A\u0004\b/\u00100\"\u0004\b1\u00102R\u001B\u00108\u001A\u0002038BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b4\u00105\u001A\u0004\b6\u00107R\u0014\u0010:\u001A\u0002098\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b:\u0010;RN\u0010?\u001A<\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00060<j\u0002`>8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b?\u0010@R$\u0010B\u001A\u0004\u0018\u00010A8\u0014@\u0014X\u0094\u000E\u00A2\u0006\u0012\n\u0004\bB\u0010C\u001A\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0014\u0010K\u001A\u00020H8CX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bI\u0010J\u00A8\u0006L"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/CodeBlockEditorActivity;", "Lcom/kakao/keditor/base/KeditorBaseAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "finish", "initView", "initSoftInputOverlay", "initViewModel", "", "showSoftInput", "requestCloseLanguageSelector", "(Z)V", "requestOpenLanguageSelector", "doOnPrepareSoftInputShown", "doOnPrepareSoftInputHidden", "saveCurrentState", "Lcom/kakao/keditor/plugin/databinding/KeActivityCodeBlockEditorBinding;", "binding", "Lcom/kakao/keditor/plugin/databinding/KeActivityCodeBlockEditorBinding;", "getBinding", "()Lcom/kakao/keditor/plugin/databinding/KeActivityCodeBlockEditorBinding;", "setBinding", "(Lcom/kakao/keditor/plugin/databinding/KeActivityCodeBlockEditorBinding;)V", "Lcom/kakao/keditor/plugin/databinding/KeViewCodeBlockLanguageOverlayBinding;", "languageOverlayContentBinding", "Lcom/kakao/keditor/plugin/databinding/KeViewCodeBlockLanguageOverlayBinding;", "getLanguageOverlayContentBinding", "()Lcom/kakao/keditor/plugin/databinding/KeViewCodeBlockLanguageOverlayBinding;", "setLanguageOverlayContentBinding", "(Lcom/kakao/keditor/plugin/databinding/KeViewCodeBlockLanguageOverlayBinding;)V", "Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/view/LanguageOverlay;", "languageOverlay", "Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/view/LanguageOverlay;", "getLanguageOverlay", "()Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/view/LanguageOverlay;", "setLanguageOverlay", "(Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/view/LanguageOverlay;)V", "Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "softInputDetector", "Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "getSoftInputDetector", "()Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "setSoftInputDetector", "(Lcom/kakao/common/view/SoftInputWindowFrameDetector;)V", "Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/CodeBlockViewModel;", "vm$delegate", "Lkotlin/l;", "getVm", "()Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/CodeBlockViewModel;", "vm", "Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/LanguageAdapter;", "languageAdapter", "Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/LanguageAdapter;", "Lkotlin/Function8;", "", "Lcom/kakao/keditor/delegate/FrameChangedListener;", "frameChangeListener", "LU7/v;", "Landroidx/activity/G;", "onBackPressedCallback", "Landroidx/activity/G;", "getOnBackPressedCallback", "()Landroidx/activity/G;", "setOnBackPressedCallback", "(Landroidx/activity/G;)V", "com/kakao/keditor/plugin/pluginspec/codeblock/editor/CodeBlockEditorActivity$windowInsetsAnimationListener$1", "getWindowInsetsAnimationListener", "()Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/CodeBlockEditorActivity$windowInsetsAnimationListener$1;", "windowInsetsAnimationListener", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CodeBlockEditorActivity extends KeditorBaseAppCompatActivity {
    public KeActivityCodeBlockEditorBinding binding;
    private final v frameChangeListener;
    private final LanguageAdapter languageAdapter;
    public LanguageOverlay languageOverlay;
    public KeViewCodeBlockLanguageOverlayBinding languageOverlayContentBinding;
    private G onBackPressedCallback;
    public SoftInputWindowFrameDetector softInputDetector;
    private final l vm$delegate;

    public CodeBlockEditorActivity() {
        super();
        com.kakao.keditor.plugin.pluginspec.codeblock.editor.CodeBlockEditorActivity.special..inlined.viewModels.default.1 codeBlockEditorActivity$special$$inlined$viewModels$default$10 = new a() {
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
        this.vm$delegate = new ViewModelLazy(kotlin.jvm.internal.G.getOrCreateKotlinClass(CodeBlockViewModel.class), new a() {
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
        }, codeBlockEditorActivity$special$$inlined$viewModels$default$10, new a(this) {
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
        this.languageAdapter = new LanguageAdapter(new U7.l() {
            {
                CodeBlockEditorActivity.this = codeBlockEditorActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((String)object0));
                return L.INSTANCE;
            }

            public final void invoke(String s) {
                A.checkNotNullParameter(s, "language");
                CodeBlockEditorActivity.access$getVm(CodeBlockEditorActivity.this).setLanguage(s);
                CodeBlockEditorActivity.requestCloseLanguageSelector$default(CodeBlockEditorActivity.this, false, 1, null);
            }
        });
        this.frameChangeListener = new v() {
            {
                CodeBlockEditorActivity.this = codeBlockEditorActivity0;
                super(8);
            }

            @Override  // U7.v
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).intValue(), ((Number)object2).intValue(), ((Number)object3).intValue(), ((Number)object4).intValue(), ((Number)object5).intValue(), ((Number)object6).intValue(), ((Number)object7).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
                if((v3 >= v7 ? 0 : 1) != (v7 >= v3 ? 0 : 1)) {
                    CodeBlockEditorActivity.requestCloseLanguageSelector$default(CodeBlockEditorActivity.this, false, 1, null);
                }
            }
        };
        this.onBackPressedCallback = new G() {
            {
                CodeBlockEditorActivity.this = codeBlockEditorActivity0;
                super(true);
            }

            @Override  // androidx.activity.G
            public void handleOnBackPressed() {
                if(CodeBlockEditorActivity.this.getLanguageOverlay().isShowing()) {
                    CodeBlockEditorActivity.access$requestCloseLanguageSelector(CodeBlockEditorActivity.this, false);
                    return;
                }
                CodeBlockEditorActivity.this.finish();
            }
        };
    }

    public static final void access$requestCloseLanguageSelector(CodeBlockEditorActivity codeBlockEditorActivity0, boolean z) {
        codeBlockEditorActivity0.requestCloseLanguageSelector(z);
    }

    private final void doOnPrepareSoftInputHidden() {
        if(this.getLanguageOverlay().isShowing()) {
            this.getBinding().overlay.setVisibility(0);
        }
    }

    private final void doOnPrepareSoftInputShown() {
        this.getBinding().setIsOverlayOpen(false);
        LanguageOverlay.dismiss$default(this.getLanguageOverlay(), null, 1, null);
        this.getBinding().overlay.setVisibility(8);
    }

    @Override  // android.app.Activity
    public void finish() {
        SoftInputKt.hideSoftInput(this);
        super.finish();
    }

    public final KeActivityCodeBlockEditorBinding getBinding() {
        KeActivityCodeBlockEditorBinding keActivityCodeBlockEditorBinding0 = this.binding;
        if(keActivityCodeBlockEditorBinding0 != null) {
            return keActivityCodeBlockEditorBinding0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final LanguageOverlay getLanguageOverlay() {
        LanguageOverlay languageOverlay0 = this.languageOverlay;
        if(languageOverlay0 != null) {
            return languageOverlay0;
        }
        A.throwUninitializedPropertyAccessException("languageOverlay");
        return null;
    }

    public final KeViewCodeBlockLanguageOverlayBinding getLanguageOverlayContentBinding() {
        KeViewCodeBlockLanguageOverlayBinding keViewCodeBlockLanguageOverlayBinding0 = this.languageOverlayContentBinding;
        if(keViewCodeBlockLanguageOverlayBinding0 != null) {
            return keViewCodeBlockLanguageOverlayBinding0;
        }
        A.throwUninitializedPropertyAccessException("languageOverlayContentBinding");
        return null;
    }

    @Override  // com.kakao.keditor.base.KeditorBaseAppCompatActivity
    public G getOnBackPressedCallback() {
        return this.onBackPressedCallback;
    }

    public final SoftInputWindowFrameDetector getSoftInputDetector() {
        SoftInputWindowFrameDetector softInputWindowFrameDetector0 = this.softInputDetector;
        if(softInputWindowFrameDetector0 != null) {
            return softInputWindowFrameDetector0;
        }
        A.throwUninitializedPropertyAccessException("softInputDetector");
        return null;
    }

    private final CodeBlockViewModel getVm() {
        return (CodeBlockViewModel)this.vm$delegate.getValue();
    }

    private final com.kakao.keditor.plugin.pluginspec.codeblock.editor.CodeBlockEditorActivity.windowInsetsAnimationListener.1 getWindowInsetsAnimationListener() {
        return new WindowInsetsAnimation.Callback() {
            {
                CodeBlockEditorActivity.this = codeBlockEditorActivity0;
                super(1);
            }

            @Override  // android.view.WindowInsetsAnimation$Callback
            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation0) {
                A.checkNotNullParameter(windowInsetsAnimation0, "animation");
                if(windowInsetsAnimation0.getTypeMask() != SoftInputInfo.INSTANCE.getTypeIme()) {
                    return;
                }
                View view0 = CodeBlockEditorActivity.this.getBinding().getRoot();
                A.checkNotNullExpressionValue(view0, "getRoot(...)");
                if(!SoftInputKt.imeVisible(view0)) {
                    CodeBlockEditorActivity.this.doOnPrepareSoftInputShown();
                    return;
                }
                CodeBlockEditorActivity.this.doOnPrepareSoftInputHidden();
            }

            @Override  // android.view.WindowInsetsAnimation$Callback
            public WindowInsets onProgress(WindowInsets windowInsets0, List list0) {
                A.checkNotNullParameter(windowInsets0, "insets");
                A.checkNotNullParameter(list0, "runningAnimations");
                return windowInsets0;
            }
        };
    }

    private final void initSoftInputOverlay() {
        View view0 = this.getBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setSoftInputDetector(SoftInputWindowFrameDetector.Companion.withRootViewOf(view0));
        KeViewCodeBlockLanguageOverlayBinding keViewCodeBlockLanguageOverlayBinding0 = KeViewCodeBlockLanguageOverlayBinding.inflate(LayoutInflater.from(this));
        A.checkNotNullExpressionValue(keViewCodeBlockLanguageOverlayBinding0, "inflate(...)");
        RecyclerView recyclerView0 = keViewCodeBlockLanguageOverlayBinding0.list;
        recyclerView0.setAdapter(this.languageAdapter);
        recyclerView0.setLayoutManager(new GridLayoutManager(this, 3));
        Drawable drawable0 = h.getDrawable(this, drawable.ke_divider_horizontal_divide_2);
        if(drawable0 != null) {
            P p0 = new P(this, 1);
            p0.setDrawable(drawable0);
            recyclerView0.addItemDecoration(p0);
        }
        this.setLanguageOverlayContentBinding(keViewCodeBlockLanguageOverlayBinding0);
        SoftInputWindowFrameDetector softInputWindowFrameDetector0 = this.getSoftInputDetector();
        View view1 = this.getBinding().getRoot();
        A.checkNotNullExpressionValue(view1, "getRoot(...)");
        KeActivityCodeBlockEditorBinding keActivityCodeBlockEditorBinding0 = this.getBinding();
        A.checkNotNullExpressionValue(keActivityCodeBlockEditorBinding0.overlay, "overlay");
        View view2 = this.getLanguageOverlayContentBinding().getRoot();
        A.checkNotNullExpressionValue(view2, "getRoot(...)");
        this.setLanguageOverlay(new LanguageOverlay(softInputWindowFrameDetector0, view1, keActivityCodeBlockEditorBinding0.overlay, view2));
        if(SoftInputInfo.INSTANCE.useInsetListenerMethod()) {
            this.getBinding().getRoot().getRootView().setWindowInsetsAnimationCallback(this.getWindowInsetsAnimationListener());
            return;
        }
        this.getSoftInputDetector().setFrameChangeListener(this.frameChangeListener);
    }

    private final void initView() {
        CodeEditScrollView codeEditScrollView0 = this.getBinding().keCodeBlockCode;
        codeEditScrollView0.setOnClickListener(new com.kakao.keditor.plugin.pluginspec.codeblock.editor.a(this));
        codeEditScrollView0.setLineNumberPaddingLeft(codeEditScrollView0.getResources().getDimensionPixelSize(dimen.ke_code_block_line_padding_left));
        codeEditScrollView0.setLineNumberPaddingRight(codeEditScrollView0.getResources().getDimensionPixelSize(dimen.ke_code_block_line_padding_right));
        codeEditScrollView0.setTextColor(h.getColor(this, color.ke_color_text));
        Keditor keditor0 = Keditor.INSTANCE;
        Object object0 = keditor0.getConfig().get("code_extra_line_spacing");
        Double double0 = null;
        if(!(object0 instanceof Double)) {
            object0 = null;
        }
        Double double1 = (Double)object0;
        if(double1 == null) {
            double1 = null;
        }
        codeEditScrollView0.setLineSpacingExtra((double1 == null ? UnitConversionKt.dp2px(codeEditScrollView0.getResources().getInteger(integer.ke_code_block_extra_line_spacing)) : UnitConversionKt.dp2px(((float)(((double)double1))))));
        Object object1 = keditor0.getConfig().get("code_text_size");
        if(!(object1 instanceof Double)) {
            object1 = null;
        }
        if(((Double)object1) != null) {
            double0 = (Double)object1;
        }
        if(double0 != null) {
            codeEditScrollView0.setTextSize(((float)double0.doubleValue()));
        }
        EditTextStandardKt.onTextChanged(codeEditScrollView0.getEditText(), new r() {
            {
                CodeBlockEditorActivity.this = codeBlockEditorActivity0;
                super(4);
            }

            public final U7.l invoke(CharSequence charSequence0, int v, int v1, int v2) {
                A.checkNotNullParameter(charSequence0, "text");
                return new U7.l(charSequence0) {
                    final CharSequence $text;

                    {
                        CodeBlockEditorActivity.this = codeBlockEditorActivity0;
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
                        CodeBlockEditorActivity.this.getBinding().setIsAttachable(!T.isBlank(this.$text));
                    }
                };
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((CharSequence)object0), ((Number)object1).intValue(), ((Number)object2).intValue(), ((Number)object3).intValue());
            }
        });
    }

    private static final void initView$lambda$2$lambda$0(CodeBlockEditorActivity codeBlockEditorActivity0, View view0) {
        A.checkNotNullParameter(codeBlockEditorActivity0, "this$0");
        if(codeBlockEditorActivity0.getLanguageOverlay().isShowing()) {
            CodeBlockEditorActivity.requestCloseLanguageSelector$default(codeBlockEditorActivity0, false, 1, null);
        }
    }

    private final void initViewModel() {
        this.getVm().getSupportedLanguages().observe(this, new b(this, 0));
        this.getVm().getCurrentLanguage().observe(this, new b(this, 1));
        this.getVm().getCodeBlockItem().observe(this, new CodeBlockEditorActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                CodeBlockEditorActivity.this = codeBlockEditorActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((CodeBlockItem)object0));
                return L.INSTANCE;
            }

            public final void invoke(CodeBlockItem codeBlockItem0) {
                EditText editText0 = CodeBlockEditorActivity.this.getBinding().keCodeBlockCode.getEditText();
                editText0.setText(codeBlockItem0.getCode());
                editText0.requestFocus();
                editText0.setSelection(0);
                editText0.postDelayed(new com.kakao.keditor.plugin.pluginspec.codeblock.editor.c(CodeBlockEditorActivity.this), 200L);
            }

            private static final void invoke$lambda$1$lambda$0(CodeBlockEditorActivity codeBlockEditorActivity0) {
                A.checkNotNullParameter(codeBlockEditorActivity0, "this$0");
                if(!codeBlockEditorActivity0.getSoftInputDetector().isKeyboardOpen()) {
                    SoftInputKt.showSoftInput(codeBlockEditorActivity0, true);
                }
            }
        }));
        this.getVm().getAction().observe(this, new CodeBlockEditorActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                CodeBlockEditorActivity.this = codeBlockEditorActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Action)object0));
                return L.INSTANCE;
            }

            public final void invoke(Action action0) {
                if(A.areEqual(action0, OnCloseClicked.INSTANCE)) {
                    Keditor.clickEvent$default(Keditor.INSTANCE, "kCodeblock", "close", null, 4, null);
                    CodeBlockEditorActivity.this.finish();
                    return;
                }
                if(A.areEqual(action0, OnConfirmClicked.INSTANCE)) {
                    Keditor.clickEvent$default(Keditor.INSTANCE, "kCodeblock", "confirm", null, 4, null);
                    Intent intent0 = CodeBlockEditorActivity.this.getIntent();
                    CodeBlockEditorActivity.this.setResult(-1, intent0);
                    CodeBlockEditorActivity.this.saveCurrentState();
                    Intent intent1 = CodeBlockEditorActivity.this.getIntent();
                    intent1.putExtra("data", ((Serializable)CodeBlockEditorActivity.this.getVm().getCodeBlockItem().getValue()));
                    intent1.putExtra("is_edit_flag", ((Serializable)CodeBlockEditorActivity.this.getVm().isEditMode().getValue()));
                    CodeBlockEditorActivity.this.finish();
                    return;
                }
                if(A.areEqual(action0, OnChangeLanguageClicked.INSTANCE)) {
                    Keditor.clickEvent$default(Keditor.INSTANCE, "kCodeblock", "changeLanguage", null, 4, null);
                    if(!CodeBlockEditorActivity.this.getLanguageOverlay().isShowing()) {
                        CodeBlockEditorActivity.this.getBinding().setIsOverlayOpen(true);
                        CodeBlockEditorActivity.this.requestOpenLanguageSelector();
                        return;
                    }
                    CodeBlockEditorActivity.this.getBinding().setIsOverlayOpen(false);
                    CodeBlockEditorActivity.requestCloseLanguageSelector$default(CodeBlockEditorActivity.this, false, 1, null);
                }
            }
        }));
    }

    private static final void initViewModel$lambda$6(CodeBlockEditorActivity codeBlockEditorActivity0, ArrayList arrayList0) {
        A.checkNotNullParameter(codeBlockEditorActivity0, "this$0");
        A.checkNotNull(arrayList0);
        codeBlockEditorActivity0.languageAdapter.setSupportedLanguages(arrayList0);
        codeBlockEditorActivity0.languageAdapter.notifyDataSetChanged();
    }

    private static final void initViewModel$lambda$7(CodeBlockEditorActivity codeBlockEditorActivity0, String s) {
        A.checkNotNullParameter(codeBlockEditorActivity0, "this$0");
        codeBlockEditorActivity0.getBinding().setLanguage(s);
        codeBlockEditorActivity0.languageAdapter.setSelectedLanguage(s);
        codeBlockEditorActivity0.languageAdapter.notifyDataSetChanged();
        CodeBlockEditorActivity.requestCloseLanguageSelector$default(codeBlockEditorActivity0, false, 1, null);
    }

    @Override  // com.kakao.keditor.base.KeditorBaseAppCompatActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        W w0 = i.setContentView(this, layout.ke_activity_code_block_editor);
        A.checkNotNullExpressionValue(w0, "setContentView(...)");
        this.setBinding(((KeActivityCodeBlockEditorBinding)w0));
        this.getBinding().setVm(this.getVm());
        this.initView();
        this.initSoftInputOverlay();
        this.initViewModel();
    }

    @Override  // androidx.activity.ComponentActivity
    public void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        super.onSaveInstanceState(bundle0);
        this.saveCurrentState();
    }

    private final void requestCloseLanguageSelector(boolean z) {
        boolean z1 = false;
        if(SoftInputInfo.INSTANCE.useInsetListenerMethod()) {
            if(z) {
                z1 = SoftInputKt.showSoftInput$default(this, false, 1, null);
            }
            if(!z1) {
                this.doOnPrepareSoftInputShown();
            }
        }
        else {
            this.getBinding().setIsOverlayOpen(false);
            LanguageOverlay.dismiss$default(this.getLanguageOverlay(), null, 1, null);
        }
    }

    public static void requestCloseLanguageSelector$default(CodeBlockEditorActivity codeBlockEditorActivity0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        codeBlockEditorActivity0.requestCloseLanguageSelector(z);
    }

    private final void requestOpenLanguageSelector() {
        this.getBinding().setIsOverlayOpen(true);
        this.getLanguageOverlay().show();
        this.getLanguageOverlayContentBinding().list.scrollToPosition(0);
        if(SoftInputInfo.INSTANCE.useInsetListenerMethod() && !SoftInputKt.hideSoftInput(this)) {
            this.doOnPrepareSoftInputHidden();
        }
    }

    private final void saveCurrentState() {
        this.getVm().setCode(this.getBinding().keCodeBlockCode.getEditText().getText().toString());
    }

    public final void setBinding(KeActivityCodeBlockEditorBinding keActivityCodeBlockEditorBinding0) {
        A.checkNotNullParameter(keActivityCodeBlockEditorBinding0, "<set-?>");
        this.binding = keActivityCodeBlockEditorBinding0;
    }

    public final void setLanguageOverlay(LanguageOverlay languageOverlay0) {
        A.checkNotNullParameter(languageOverlay0, "<set-?>");
        this.languageOverlay = languageOverlay0;
    }

    public final void setLanguageOverlayContentBinding(KeViewCodeBlockLanguageOverlayBinding keViewCodeBlockLanguageOverlayBinding0) {
        A.checkNotNullParameter(keViewCodeBlockLanguageOverlayBinding0, "<set-?>");
        this.languageOverlayContentBinding = keViewCodeBlockLanguageOverlayBinding0;
    }

    @Override  // com.kakao.keditor.base.KeditorBaseAppCompatActivity
    public void setOnBackPressedCallback(G g0) {
        this.onBackPressedCallback = g0;
    }

    public final void setSoftInputDetector(SoftInputWindowFrameDetector softInputWindowFrameDetector0) {
        A.checkNotNullParameter(softInputWindowFrameDetector0, "<set-?>");
        this.softInputDetector = softInputWindowFrameDetector0;
    }
}

