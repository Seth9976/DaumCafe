package com.kakao.keditor.plugin.pluginspec.grammarcheck;

import Bb.h;
import U7.a;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.G;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.lifecycle.N0;
import com.kakao.common.widget.KeditorAlertDialog.Companion;
import com.kakao.common.widget.KeditorAlertDialog;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.base.KeditorBaseAppCompatActivity;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.databinding.KeActivityGrammarCheckBinding;
import com.kakao.keditor.plugin.itemspec.grammarcheck.ClearGrammarError;
import com.kakao.keditor.plugin.itemspec.grammarcheck.HighlightGrammarError;
import com.kakao.keditor.plugin.itemspec.grammarcheck.KeditorGrammarError;
import com.kakao.keditor.plugin.itemspec.grammarcheck.ReplaceText;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.ScrollTo;
import com.kakao.keditor.util.eventbus.ViewRequest.ScrollToSpecificTextIndex;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\n\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000F\u0010\u000B\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u000B\u0010\u0003J\u0017\u0010\u000E\u001A\u00020\u00042\u0006\u0010\r\u001A\u00020\fH\u0002¢\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0012\u001A\u00020\u00042\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u0011\u001A\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001A\u00020\u00042\u0006\u0010\r\u001A\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000FJ\u000F\u0010\u0015\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001A\u00020\u00042\u0006\u0010\u0016\u001A\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000F\u0010\u0019\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u0019\u0010\u001C\u001A\u00020\u00042\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AH\u0014¢\u0006\u0004\b\u001C\u0010\u001DR\u0016\u0010\u001F\u001A\u00020\u001E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001F\u0010 R\u001B\u0010&\u001A\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010%R\u001B\u0010+\u001A\u00020\'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001A\u0004\b)\u0010*R$\u0010-\u001A\u0004\u0018\u00010,8\u0014@\u0014X\u0094\u000E¢\u0006\u0012\n\u0004\b-\u0010.\u001A\u0004\b/\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckActivity;", "Lcom/kakao/keditor/base/KeditorBaseAppCompatActivity;", "<init>", "()V", "Lkotlin/L;", "initEditorView", "Lcom/kakao/keditor/KeditorView;", "keditorView", "initKeditor", "(Lcom/kakao/keditor/KeditorView;)V", "initBottomEditWindow", "initViewModel", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;", "error", "setGrammarError", "(Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;)V", "", "isFocused", "highlightGrammarError", "(Lcom/kakao/keditor/plugin/itemspec/grammarcheck/KeditorGrammarError;Z)V", "clearGrammarError", "showExitDialog", "checkedAll", "finishGrammarCheck", "(Z)V", "saveCDMData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/kakao/keditor/plugin/databinding/KeActivityGrammarCheckBinding;", "binding", "Lcom/kakao/keditor/plugin/databinding/KeActivityGrammarCheckBinding;", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckRepository;", "repository$delegate", "Lkotlin/l;", "getRepository", "()Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckRepository;", "repository", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckViewModel;", "vm$delegate", "getVm", "()Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckViewModel;", "vm", "Landroidx/activity/G;", "onBackPressedCallback", "Landroidx/activity/G;", "getOnBackPressedCallback", "()Landroidx/activity/G;", "setOnBackPressedCallback", "(Landroidx/activity/G;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GrammarCheckActivity extends KeditorBaseAppCompatActivity {
    private KeActivityGrammarCheckBinding binding;
    private G onBackPressedCallback;
    private final l repository$delegate;
    private final l vm$delegate;

    public GrammarCheckActivity() {
        super();
        this.repository$delegate = n.lazy(new a() {
            {
                GrammarCheckActivity.this = grammarCheckActivity0;
                super(0);
            }

            public final GrammarCheckRepository invoke() {
                return new GrammarCheckRepository(GrammarCheckActivity.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.vm$delegate = n.lazy(new a() {
            {
                GrammarCheckActivity.this = grammarCheckActivity0;
                super(0);
            }

            public final GrammarCheckViewModel invoke() {
                GrammarCheckViewModelFactory grammarCheckViewModelFactory0 = new GrammarCheckViewModelFactory(GrammarCheckActivity.access$getRepository(GrammarCheckActivity.this));
                return (GrammarCheckViewModel)new N0(GrammarCheckActivity.this, grammarCheckViewModelFactory0).get(GrammarCheckViewModel.class);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.onBackPressedCallback = new G() {
            {
                GrammarCheckActivity.this = grammarCheckActivity0;
                super(true);
            }

            @Override  // androidx.activity.G
            public void handleOnBackPressed() {
                GrammarCheckActivity.access$showExitDialog(GrammarCheckActivity.this);
            }
        };
    }

    public static final GrammarCheckRepository access$getRepository(GrammarCheckActivity grammarCheckActivity0) {
        return grammarCheckActivity0.getRepository();
    }

    public static final void access$showExitDialog(GrammarCheckActivity grammarCheckActivity0) {
        grammarCheckActivity0.showExitDialog();
    }

    private final void clearGrammarError(KeditorGrammarError keditorGrammarError0) {
        ClearGrammarError clearGrammarError0 = new ClearGrammarError(keditorGrammarError0);
        KeEvent.INSTANCE.postInScope(clearGrammarError0);
    }

    private final void finishGrammarCheck(boolean z) {
        Intent intent0 = new Intent();
        intent0.putExtra("grammar_checked_all", z);
        this.setResult(-1, intent0);
        this.finish();
    }

    @Override  // com.kakao.keditor.base.KeditorBaseAppCompatActivity
    public G getOnBackPressedCallback() {
        return this.onBackPressedCallback;
    }

    private final GrammarCheckRepository getRepository() {
        return (GrammarCheckRepository)this.repository$delegate.getValue();
    }

    private final GrammarCheckViewModel getVm() {
        return (GrammarCheckViewModel)this.vm$delegate.getValue();
    }

    private final void highlightGrammarError(KeditorGrammarError keditorGrammarError0, boolean z) {
        HighlightGrammarError highlightGrammarError0 = new HighlightGrammarError(keditorGrammarError0, z, this, new U7.l(keditorGrammarError0) {
            final KeditorGrammarError $error;

            {
                GrammarCheckActivity.this = grammarCheckActivity0;
                this.$error = keditorGrammarError0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                GrammarCheckActivity.this.getVm().onGrammarErrorClicked(this.$error);
            }
        });
        KeEvent.INSTANCE.postInScope(highlightGrammarError0);
    }

    private final void initBottomEditWindow() {
        KeActivityGrammarCheckBinding keActivityGrammarCheckBinding0 = this.binding;
        if(keActivityGrammarCheckBinding0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keActivityGrammarCheckBinding0 = null;
        }
        com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckActivity.initBottomEditWindow.1.1 grammarCheckActivity$initBottomEditWindow$1$10 = new a() {
            {
                GrammarCheckActivity.this = grammarCheckActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                GrammarCheckActivity.this.getVm().iterateToNextGrammarError();
            }
        };
        keActivityGrammarCheckBinding0.keGrammarEditWindow.setOnPassClickListener(grammarCheckActivity$initBottomEditWindow$1$10);
        com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckActivity.initBottomEditWindow.1.2 grammarCheckActivity$initBottomEditWindow$1$20 = new a(keActivityGrammarCheckBinding0.keGrammarEditWindow) {
            final GrammarEditBottomView $this_apply;

            {
                GrammarCheckActivity.this = grammarCheckActivity0;
                this.$this_apply = grammarEditBottomView0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                GrammarCheckActivity.this.getVm().editCurrentGrammarError(this.$this_apply.getEditTextString());
            }
        };
        keActivityGrammarCheckBinding0.keGrammarEditWindow.setOnEditClickListener(grammarCheckActivity$initBottomEditWindow$1$20);
    }

    private final void initEditorView() {
        KeActivityGrammarCheckBinding keActivityGrammarCheckBinding0 = this.binding;
        if(keActivityGrammarCheckBinding0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keActivityGrammarCheckBinding0 = null;
        }
        A.checkNotNull(keActivityGrammarCheckBinding0.keGrammarEditorView);
        this.initKeditor(keActivityGrammarCheckBinding0.keGrammarEditorView);
        keActivityGrammarCheckBinding0.keGrammarEditorView.setRequestOnly();
    }

    private final void initKeditor(KeditorView keditorView0) {
        Keditor.INSTANCE.initEditorView(keditorView0);
    }

    private final void initViewModel() {
        this.getVm().getOriginalCdmJson().observe(this, new GrammarCheckActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                GrammarCheckActivity.this = grammarCheckActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((String)object0));
                return L.INSTANCE;
            }

            public final void invoke(String s) {
                KeActivityGrammarCheckBinding keActivityGrammarCheckBinding0 = GrammarCheckActivity.this.binding;
                KeActivityGrammarCheckBinding keActivityGrammarCheckBinding1 = null;
                if(keActivityGrammarCheckBinding0 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    keActivityGrammarCheckBinding0 = null;
                }
                A.checkNotNullExpressionValue(keActivityGrammarCheckBinding0.keGrammarEditorView, "keGrammarEditorView");
                A.checkNotNull(s);
                KeditorView.load$default(keActivityGrammarCheckBinding0.keGrammarEditorView, s, null, 2, null);
                GrammarCheckViewModel grammarCheckViewModel0 = GrammarCheckActivity.this.getVm();
                KeActivityGrammarCheckBinding keActivityGrammarCheckBinding2 = GrammarCheckActivity.this.binding;
                if(keActivityGrammarCheckBinding2 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    keActivityGrammarCheckBinding1 = keActivityGrammarCheckBinding2;
                }
                grammarCheckViewModel0.initGrammarErrors(keActivityGrammarCheckBinding1.keGrammarEditorView.grammarCheckItems(), new U7.l() {
                    {
                        GrammarCheckActivity.this = grammarCheckActivity0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((List)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(List list0) {
                        A.checkNotNullParameter(list0, "it");
                        GrammarCheckActivity.this.getVm().iterateToNextGrammarError();
                    }
                });
            }
        }));
        this.getVm().getGrammarRequest().observe(this, new GrammarCheckActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                GrammarCheckActivity.this = grammarCheckActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((GrammarRequest)object0));
                return L.INSTANCE;
            }

            public final void invoke(GrammarRequest grammarRequest0) {
                KeActivityGrammarCheckBinding keActivityGrammarCheckBinding0 = null;
                if(grammarRequest0 instanceof ChangeFocusedGrammar) {
                    KeditorGrammarError keditorGrammarError0 = ((ChangeFocusedGrammar)grammarRequest0).getPrevious();
                    if(keditorGrammarError0 != null) {
                        GrammarCheckActivity.this.highlightGrammarError(keditorGrammarError0, false);
                    }
                    KeditorGrammarError keditorGrammarError1 = ((ChangeFocusedGrammar)grammarRequest0).getCurrent();
                    GrammarCheckActivity.this.setGrammarError(keditorGrammarError1);
                    GrammarCheckActivity.this.getVm().updateGrammarIndex();
                    Keditor.clickEvent$default(Keditor.INSTANCE, "kGrammarCheck", "next", null, 4, null);
                    return;
                }
                if(grammarRequest0 instanceof EditGrammarText) {
                    KeActivityGrammarCheckBinding keActivityGrammarCheckBinding1 = GrammarCheckActivity.this.binding;
                    if(keActivityGrammarCheckBinding1 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                    }
                    else {
                        keActivityGrammarCheckBinding0 = keActivityGrammarCheckBinding1;
                    }
                    ReplaceText replaceText0 = new ReplaceText(((EditGrammarText)grammarRequest0).getError().getItem(), ((EditGrammarText)grammarRequest0).getError().getItemInnerIndex(), ((EditGrammarText)grammarRequest0).getError().getStartIndex(), ((EditGrammarText)grammarRequest0).getError().getLength() + ((EditGrammarText)grammarRequest0).getError().getStartIndex(), keActivityGrammarCheckBinding0.keGrammarEditWindow.getEditTextString());
                    KeEvent.INSTANCE.postInScope(replaceText0);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "kGrammarCheck", "replace", null, 4, null);
                    return;
                }
                if(grammarRequest0 instanceof RemoveGrammarError) {
                    KeditorGrammarError keditorGrammarError2 = ((RemoveGrammarError)grammarRequest0).getError();
                    GrammarCheckActivity.this.clearGrammarError(keditorGrammarError2);
                    return;
                }
                if(grammarRequest0 instanceof UpdateGrammarIndex) {
                    KeActivityGrammarCheckBinding keActivityGrammarCheckBinding2 = GrammarCheckActivity.this.binding;
                    if(keActivityGrammarCheckBinding2 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                        keActivityGrammarCheckBinding2 = null;
                    }
                    keActivityGrammarCheckBinding2.setTotalCount(((UpdateGrammarIndex)grammarRequest0).getTotalCount());
                    KeActivityGrammarCheckBinding keActivityGrammarCheckBinding3 = GrammarCheckActivity.this.binding;
                    if(keActivityGrammarCheckBinding3 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                    }
                    else {
                        keActivityGrammarCheckBinding0 = keActivityGrammarCheckBinding3;
                    }
                    keActivityGrammarCheckBinding0.setCurrentIndex(((UpdateGrammarIndex)grammarRequest0).getCurrentIndex() + 1);
                    return;
                }
                if(grammarRequest0 instanceof FinishGrammarCheck) {
                    Keditor.clickEvent$default(Keditor.INSTANCE, "kGrammarCheck", "close", null, 4, null);
                    KeActivityGrammarCheckBinding keActivityGrammarCheckBinding4 = GrammarCheckActivity.this.binding;
                    if(keActivityGrammarCheckBinding4 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                    }
                    else {
                        keActivityGrammarCheckBinding0 = keActivityGrammarCheckBinding4;
                    }
                    com.kakao.keditor.plugin.pluginspec.grammarcheck.a a0 = new com.kakao.keditor.plugin.pluginspec.grammarcheck.a(GrammarCheckActivity.this, grammarRequest0);
                    keActivityGrammarCheckBinding0.keGrammarEditorView.postDelayed(a0, 500L);
                }
            }

            private static final void invoke$lambda$1(GrammarCheckActivity grammarCheckActivity0, GrammarRequest grammarRequest0) {
                A.checkNotNullParameter(grammarCheckActivity0, "this$0");
                grammarCheckActivity0.saveCDMData();
                grammarCheckActivity0.finishGrammarCheck(((FinishGrammarCheck)grammarRequest0).getCheckedAllErrors());
            }
        }));
    }

    @Override  // com.kakao.keditor.base.KeditorBaseAppCompatActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        W w0 = i.setContentView(this, layout.ke_activity_grammar_check);
        A.checkNotNullExpressionValue(w0, "setContentView(...)");
        KeActivityGrammarCheckBinding keActivityGrammarCheckBinding0 = (KeActivityGrammarCheckBinding)w0;
        this.binding = keActivityGrammarCheckBinding0;
        if(keActivityGrammarCheckBinding0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keActivityGrammarCheckBinding0 = null;
        }
        h h0 = new h(this, 15);
        keActivityGrammarCheckBinding0.keClose.setOnClickListener(h0);
        this.initViewModel();
        this.initEditorView();
        this.initBottomEditWindow();
    }

    private static final void onCreate$lambda$0(GrammarCheckActivity grammarCheckActivity0, View view0) {
        A.checkNotNullParameter(grammarCheckActivity0, "this$0");
        grammarCheckActivity0.showExitDialog();
    }

    private final void saveCDMData() {
        GrammarCheckViewModel grammarCheckViewModel0 = this.getVm();
        KeActivityGrammarCheckBinding keActivityGrammarCheckBinding0 = this.binding;
        if(keActivityGrammarCheckBinding0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keActivityGrammarCheckBinding0 = null;
        }
        grammarCheckViewModel0.saveCDMData(keActivityGrammarCheckBinding0.keGrammarEditorView.exportToJson());
    }

    private final void setGrammarError(KeditorGrammarError keditorGrammarError0) {
        ScrollTo viewRequest$ScrollTo0 = new ScrollTo(0, keditorGrammarError0.getItem(), true, new a(this) {
            final KeditorGrammarError $error;

            {
                this.$error = keditorGrammarError0;
                GrammarCheckActivity.this = grammarCheckActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                int v = this.$error.getItemInnerIndex();
                int v1 = this.$error.getStartIndex();
                ScrollToSpecificTextIndex viewRequest$ScrollToSpecificTextIndex0 = new ScrollToSpecificTextIndex(this.$error.getItem(), v, v1);
                KeEvent.INSTANCE.postInScope(viewRequest$ScrollToSpecificTextIndex0);
                GrammarCheckActivity.this.highlightGrammarError(this.$error, true);
            }
        }, 1, null);
        KeEvent.INSTANCE.postInScope(viewRequest$ScrollTo0);
        KeActivityGrammarCheckBinding keActivityGrammarCheckBinding0 = this.binding;
        if(keActivityGrammarCheckBinding0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keActivityGrammarCheckBinding0 = null;
        }
        keActivityGrammarCheckBinding0.keGrammarEditWindow.setGrammarError(keditorGrammarError0.getGrammarError());
    }

    @Override  // com.kakao.keditor.base.KeditorBaseAppCompatActivity
    public void setOnBackPressedCallback(G g0) {
        this.onBackPressedCallback = g0;
    }

    private final void showExitDialog() {
        Keditor.clickEvent$default(Keditor.INSTANCE, "kGrammarCheck", "close", null, 4, null);
        Integer integer0 = string.grammar_check_exit_title;
        Integer integer1 = string.grammar_check_exit_content;
        com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckActivity.showExitDialog.1 grammarCheckActivity$showExitDialog$10 = new a() {
            {
                GrammarCheckActivity.this = grammarCheckActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                GrammarCheckActivity.this.saveCDMData();
                GrammarCheckActivity.this.finishGrammarCheck(false);
            }
        };
        Companion.newInstance$default(KeditorAlertDialog.Companion, integer0, integer1, 0, 0, false, grammarCheckActivity$showExitDialog$10, 28, null).show(this.getSupportFragmentManager(), null);
    }
}

