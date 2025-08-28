package com.kakao.keditor.plugin.pluginspec.poll.creator;

import Bd.g;
import U7.a;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.f;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import androidx.recyclerview.widget.o0;
import com.kakao.common.view.SoftInputKt;
import com.kakao.common.widget.KeditorAlertDialog.Companion;
import com.kakao.common.widget.KeditorAlertDialog;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.databinding.KeActivityPollCreatorBinding;
import com.kakao.keditor.plugin.itemspec.poll.PollItem;
import com.kakao.keditor.plugin.itemspec.poll.PollSubItem;
import com.kakao.keditor.plugin.pluginspec.PluginSpecRequester;
import com.kakao.keditor.plugin.pluginspec.poll.OnPollImagePickerResult;
import com.kakao.keditor.plugin.pluginspec.poll.OpenPollImagePicker;
import com.kakao.keditor.standard.EditTextStandardKt;
import com.kakao.keditor.standard.TextStandardKt;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import j.p;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.n;
import l.w;
import n1.c;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000E\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001A\u00020\u00042\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H\u0002\u00A2\u0006\u0004\b\b\u0010\tJ\u000F\u0010\n\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\n\u0010\u0003J\u000F\u0010\u000B\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\r\u0010\fJ\u000F\u0010\u000F\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0013\u001A\u00020\u00042\u0006\u0010\u0012\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001A\u00020\u00042\u0006\u0010\u0017\u001A\u00020\u0016H\u0002\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u000F\u0010\u001A\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u001A\u0010\u0003J\u0019\u0010\u001D\u001A\u00020\u00042\b\u0010\u001C\u001A\u0004\u0018\u00010\u001BH\u0014\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0017\u0010 \u001A\u00020\u00042\u0006\u0010\u001F\u001A\u00020\u001BH\u0014\u00A2\u0006\u0004\b \u0010\u001EJ\u0015\u0010#\u001A\u00020\u00042\u0006\u0010\"\u001A\u00020!\u00A2\u0006\u0004\b#\u0010$J)\u0010)\u001A\u00020\u00042\u0006\u0010%\u001A\u00020\u00112\u0006\u0010&\u001A\u00020\u00112\b\u0010(\u001A\u0004\u0018\u00010\'H\u0014\u00A2\u0006\u0004\b)\u0010*R\u001B\u00100\u001A\u00020+8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b,\u0010-\u001A\u0004\b.\u0010/R\u0018\u00102\u001A\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b2\u00103R\"\u00105\u001A\u0002048\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\b5\u00106\u001A\u0004\b7\u00108\"\u0004\b9\u0010:R\u001E\u0010<\u001A\n\u0012\u0004\u0012\u00020\'\u0018\u00010;8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001A\u00020\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001A\u00020\u00118\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001A\u00020\u00118\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bB\u0010AR\u001B\u0010G\u001A\u00020C8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bD\u0010-\u001A\u0004\bE\u0010FR\u001B\u0010K\u001A\u00020\u00118BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bH\u0010-\u001A\u0004\bI\u0010JR\u001B\u0010N\u001A\u00020\u00118BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bL\u0010-\u001A\u0004\bM\u0010JR\u0014\u0010P\u001A\u00020\u00118BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bO\u0010J\u00A8\u0006Q"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorActivity;", "Ll/w;", "<init>", "()V", "Lkotlin/L;", "initViewModel", "Lcom/kakao/keditor/plugin/itemspec/poll/PollItem;", "pollModel", "setData", "(Lcom/kakao/keditor/plugin/itemspec/poll/PollItem;)V", "onAttachPoll", "createTempSaveItem", "()Lcom/kakao/keditor/plugin/itemspec/poll/PollItem;", "export", "", "isValidate", "()Z", "", "index", "onRemovePollImageClicked", "(I)V", "onRequestAddPollImage", "Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;", "request", "sendRequestToPollPlugin", "(Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;)V", "saveCurrentState", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/view/View;", "view", "onClick", "(Landroid/view/View;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorViewModel;", "viewModel$delegate", "Lkotlin/l;", "getViewModel", "()Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorViewModel;", "viewModel", "Landroid/widget/Toast;", "toast", "Landroid/widget/Toast;", "Lcom/kakao/keditor/plugin/databinding/KeActivityPollCreatorBinding;", "binding", "Lcom/kakao/keditor/plugin/databinding/KeActivityPollCreatorBinding;", "getBinding", "()Lcom/kakao/keditor/plugin/databinding/KeActivityPollCreatorBinding;", "setBinding", "(Lcom/kakao/keditor/plugin/databinding/KeActivityPollCreatorBinding;)V", "Landroidx/activity/result/f;", "pickerResultLauncher", "Landroidx/activity/result/f;", "isPickerIntentLauncher", "Z", "attachedOtherImageUploadableCount", "I", "attachedPollImageCount", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;", "pollAdapter$delegate", "getPollAdapter", "()Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;", "pollAdapter", "editorId$delegate", "getEditorId", "()I", "editorId", "keditorItemIndex$delegate", "getKeditorItemIndex", "keditorItemIndex", "getPickerRequestCode", "pickerRequestCode", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollCreatorActivity extends w {
    private int attachedOtherImageUploadableCount;
    private int attachedPollImageCount;
    public KeActivityPollCreatorBinding binding;
    private final l editorId$delegate;
    private boolean isPickerIntentLauncher;
    private final l keditorItemIndex$delegate;
    private f pickerResultLauncher;
    private final l pollAdapter$delegate;
    private Toast toast;
    private final l viewModel$delegate;

    public PollCreatorActivity() {
        super();
        com.kakao.keditor.plugin.pluginspec.poll.creator.PollCreatorActivity.special..inlined.viewModels.default.1 pollCreatorActivity$special$$inlined$viewModels$default$10 = new a() {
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
        this.viewModel$delegate = new ViewModelLazy(G.getOrCreateKotlinClass(PollCreatorViewModel.class), new a() {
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
        }, pollCreatorActivity$special$$inlined$viewModels$default$10, new a(this) {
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
        this.pollAdapter$delegate = n.lazy(new a() {
            {
                PollCreatorActivity.this = pollCreatorActivity0;
                super(0);
            }

            public final PollCreatorAdapter invoke() {
                com.kakao.keditor.plugin.pluginspec.poll.creator.PollCreatorActivity.pollAdapter.2.1 pollCreatorActivity$pollAdapter$2$10 = new U7.l() {
                    {
                        super(1, object0, PollCreatorActivity.class, "onRemovePollImageClicked", "onRemovePollImageClicked(I)V", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Number)object0).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(int v) {
                        PollCreatorActivity.access$onRemovePollImageClicked(((PollCreatorActivity)this.receiver), v);
                    }
                };
                com.kakao.keditor.plugin.pluginspec.poll.creator.PollCreatorActivity.pollAdapter.2.2 pollCreatorActivity$pollAdapter$2$20 = new a() {
                    {
                        super(0, object0, PollCreatorActivity.class, "onRequestAddPollImage", "onRequestAddPollImage()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        PollCreatorActivity.access$onRequestAddPollImage(((PollCreatorActivity)this.receiver));
                    }
                };
                return new PollCreatorAdapter(PollCreatorActivity.this, pollCreatorActivity$pollAdapter$2$10, pollCreatorActivity$pollAdapter$2$20);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.editorId$delegate = n.lazy(new a() {
            {
                PollCreatorActivity.this = pollCreatorActivity0;
                super(0);
            }

            public final Integer invoke() {
                return PollCreatorActivity.this.getIntent().getIntExtra("editor_id", -1);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.keditorItemIndex$delegate = n.lazy(new a() {
            {
                PollCreatorActivity.this = pollCreatorActivity0;
                super(0);
            }

            public final Integer invoke() {
                return PollCreatorActivity.this.getIntent().getIntExtra("keditor_item_index", -1);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public static final void access$onRemovePollImageClicked(PollCreatorActivity pollCreatorActivity0, int v) {
        pollCreatorActivity0.onRemovePollImageClicked(v);
    }

    public static final void access$onRequestAddPollImage(PollCreatorActivity pollCreatorActivity0) {
        pollCreatorActivity0.onRequestAddPollImage();
    }

    private final PollItem createTempSaveItem() {
        PollItem pollItem0 = new PollItem();
        pollItem0.setId(this.getPollAdapter().getPollId());
        pollItem0.setTitle(this.getBinding().titleInput.getText().toString());
        String s = PollCreatorConstKt.getCalendarDateFormat().format(this.getPollAdapter().getStartSelectedDate().getTime());
        A.checkNotNullExpressionValue(s, "format(...)");
        pollItem0.setStartDate(s);
        String s1 = PollCreatorConstKt.getCalendarDateFormat().format(this.getPollAdapter().getEndSelectedDate().getTime());
        A.checkNotNullExpressionValue(s1, "format(...)");
        pollItem0.setEndDate(s1);
        List list0 = this.getPollAdapter().getItems();
        pollItem0.getSubItems().addAll(list0);
        pollItem0.setSelectCount((this.getPollAdapter().getPickCount() > list0.size() ? list0.size() : this.getPollAdapter().getPickCount()));
        return pollItem0;
    }

    private final PollItem export() {
        PollItem pollItem0 = new PollItem();
        pollItem0.setId(this.getPollAdapter().getPollId());
        pollItem0.setTitle(this.getBinding().titleInput.getText().toString());
        String s = PollCreatorConstKt.getCalendarDateFormat().format(this.getPollAdapter().getStartSelectedDate().getTime());
        A.checkNotNullExpressionValue(s, "format(...)");
        pollItem0.setStartDate(s);
        String s1 = PollCreatorConstKt.getCalendarDateFormat().format(this.getPollAdapter().getEndSelectedDate().getTime());
        A.checkNotNullExpressionValue(s1, "format(...)");
        pollItem0.setEndDate(s1);
        List list0 = this.getPollAdapter().getValidItems();
        pollItem0.getSubItems().addAll(list0);
        pollItem0.setSelectCount((this.getPollAdapter().getPickCount() > list0.size() ? list0.size() : this.getPollAdapter().getPickCount()));
        return pollItem0;
    }

    public final KeActivityPollCreatorBinding getBinding() {
        KeActivityPollCreatorBinding keActivityPollCreatorBinding0 = this.binding;
        if(keActivityPollCreatorBinding0 != null) {
            return keActivityPollCreatorBinding0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    private final int getEditorId() {
        return ((Number)this.editorId$delegate.getValue()).intValue();
    }

    private final int getKeditorItemIndex() {
        return ((Number)this.keditorItemIndex$delegate.getValue()).intValue();
    }

    private final int getPickerRequestCode() {
        return this.getIntent().getIntExtra("request_code", -1);
    }

    private final PollCreatorAdapter getPollAdapter() {
        return (PollCreatorAdapter)this.pollAdapter$delegate.getValue();
    }

    private final PollCreatorViewModel getViewModel() {
        return (PollCreatorViewModel)this.viewModel$delegate.getValue();
    }

    private final void initViewModel() {
        this.getViewModel().getPollItem().observe(this, new PollCreatorActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                PollCreatorActivity.this = pollCreatorActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((PollItem)object0));
                return L.INSTANCE;
            }

            public final void invoke(PollItem pollItem0) {
                PollCreatorActivity.this.setData(pollItem0);
            }
        }));
    }

    private final boolean isValidate() {
        Editable editable0 = this.getBinding().titleInput.getText();
        A.checkNotNullExpressionValue(editable0, "getText(...)");
        if(editable0.length() == 0 || this.getPollAdapter().isInvalidItems()) {
            Toast toast0 = this.toast;
            if(toast0 != null) {
                toast0.cancel();
            }
            Toast toast1 = Toast.makeText(this, string.poll_validate_empty_form, 0);
            this.toast = toast1;
            if(toast1 != null) {
                toast1.show();
                return false;
            }
            return false;
        }
        return true;
    }

    @Override  // androidx.fragment.app.O
    public void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v == this.getPickerRequestCode() && intent0 != null && !this.isPickerIntentLauncher) {
            this.sendRequestToPollPlugin(new OnPollImagePickerResult("poll", this, this.getPollAdapter(), v1, intent0));
        }
    }

    private final void onAttachPoll() {
        if(this.isValidate()) {
            Intent intent0 = new Intent();
            intent0.putExtra("data", this.export());
            if(A.areEqual(this.getViewModel().isEditMode().getValue(), Boolean.TRUE)) {
                intent0.putExtra("is_edit_flag", true);
            }
            this.setResult(-1, intent0);
            this.finish();
        }
    }

    public final void onClick(View view0) {
        A.checkNotNullParameter(view0, "view");
        int v = view0.getId();
        if(v == id.close) {
            Keditor.clickEvent$default(Keditor.INSTANCE, "kPoll", "close", null, 4, null);
            this.finish();
            return;
        }
        if(v == id.title_del_btn) {
            this.getBinding().titleInput.setText("");
            return;
        }
        if(v == id.attach_poll) {
            Keditor.clickEvent$default(Keditor.INSTANCE, "kPoll", "confirm", null, 4, null);
            this.onAttachPoll();
        }
    }

    @Override  // androidx.fragment.app.O
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        W w0 = i.setContentView(this, layout.ke_activity_poll_creator);
        A.checkNotNullExpressionValue(w0, "setContentView(...)");
        this.setBinding(((KeActivityPollCreatorBinding)w0));
        this.initViewModel();
        KeActivityPollCreatorBinding keActivityPollCreatorBinding0 = this.getBinding();
        A.checkNotNull(keActivityPollCreatorBinding0.titleInput);
        EditTextStandardKt.applyCustomFont(keActivityPollCreatorBinding0.titleInput);
        com.kakao.keditor.plugin.pluginspec.poll.creator.PollCreatorActivity.onCreate.lambda.1..inlined.addTextChangedListener.default.1 pollCreatorActivity$onCreate$lambda$1$$inlined$addTextChangedListener$default$10 = new TextWatcher(this) {
            final EditText $this_apply$inlined;

            {
                this.$this_apply$inlined = editText0;
                PollCreatorActivity.this = pollCreatorActivity0;
                super();
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
                int v = TextStandardKt.getGraphemeLength(String.valueOf(editable0));
                if(v > 40) {
                    int v1 = this.$this_apply$inlined.getSelectionStart();
                    String s = TextStandardKt.getBreakIteratorSubstring(String.valueOf(editable0), 40);
                    this.$this_apply$inlined.setText(s);
                    if(v1 > s.length()) {
                        v1 = s.length();
                    }
                    this.$this_apply$inlined.setSelection(v1);
                }
                PollCreatorActivity.this.getBinding().titleDelBtn.setVisibility((v <= 0 ? 4 : 0));
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        };
        keActivityPollCreatorBinding0.titleInput.addTextChangedListener(pollCreatorActivity$onCreate$lambda$1$$inlined$addTextChangedListener$default$10);
        KeActivityPollCreatorBinding keActivityPollCreatorBinding1 = this.getBinding();
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(this);
        keActivityPollCreatorBinding1.pollItems.setLayoutManager(linearLayoutManager0);
        PollCreatorAdapter pollCreatorAdapter0 = this.getPollAdapter();
        pollCreatorAdapter0.setOnItemCountChangedListener(new U7.l() {
            {
                PollCreatorActivity.this = pollCreatorActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                SoftInputKt.hideSoftInput(PollCreatorActivity.this);
            }
        });
        keActivityPollCreatorBinding1.pollItems.setAdapter(pollCreatorAdapter0);
        com.kakao.keditor.plugin.pluginspec.poll.creator.PollCreatorActivity.onCreate.2.2 pollCreatorActivity$onCreate$2$20 = new k1() {
            {
                PollCreatorActivity.this = pollCreatorActivity0;
                super();
            }

            @Override  // androidx.recyclerview.widget.k1
            public void onScrollStateChanged(RecyclerView recyclerView0, int v) {
                A.checkNotNullParameter(recyclerView0, "recyclerView");
                super.onScrollStateChanged(recyclerView0, v);
                if(v == 1) {
                    SoftInputKt.hideSoftInput(PollCreatorActivity.this);
                }
            }
        };
        keActivityPollCreatorBinding1.pollItems.addOnScrollListener(pollCreatorActivity$onCreate$2$20);
        new o0(new PollItemTouchHelperCallback(this.getPollAdapter())).attachToRecyclerView(this.getBinding().pollItems);
        this.getPollAdapter().setOnItemCountChangedListener(new U7.l() {
            {
                PollCreatorActivity.this = pollCreatorActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                PollCreatorActivity.this.getBinding().scrollView.smoothScrollBy(0, v);
            }
        });
        boolean z = this.getIntent().getBooleanExtra("picker_is_intent_launcher", false);
        this.isPickerIntentLauncher = z;
        if(z) {
            this.pickerResultLauncher = this.registerForActivityResult(new p(), new g(this, 20));
        }
        this.attachedOtherImageUploadableCount = this.getIntent().getIntExtra("other_image_uploadable_count", 0);
        this.attachedPollImageCount = this.getIntent().getIntExtra("attached_poll_image_count", 0);
    }

    private static final void onCreate$lambda$5(PollCreatorActivity pollCreatorActivity0, ActivityResult activityResult0) {
        A.checkNotNullParameter(pollCreatorActivity0, "this$0");
        pollCreatorActivity0.sendRequestToPollPlugin(new OnPollImagePickerResult("poll", pollCreatorActivity0, pollCreatorActivity0.getPollAdapter(), activityResult0.getResultCode(), activityResult0.getData()));
    }

    private final void onRemovePollImageClicked(int v) {
        Integer integer0 = string.poll_image_remove;
        int v1 = string.common_dialog_remove;
        int v2 = string.common_dialog_cancel;
        com.kakao.keditor.plugin.pluginspec.poll.creator.PollCreatorActivity.onRemovePollImageClicked.1 pollCreatorActivity$onRemovePollImageClicked$10 = new a(v) {
            final int $index;

            {
                PollCreatorActivity.this = pollCreatorActivity0;
                this.$index = v;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                ((PollSubItem)PollCreatorActivity.this.getPollAdapter().getItems().get(this.$index)).setImage("");
                PollCreatorActivity.this.getPollAdapter().notifyItemChanged(this.$index);
            }
        };
        Companion.newInstance$default(KeditorAlertDialog.Companion, integer0, null, v1, v2, false, pollCreatorActivity$onRemovePollImageClicked$10, 18, null).show(this.getSupportFragmentManager(), null);
    }

    private final void onRequestAddPollImage() {
        int v = this.getKeditorItemIndex();
        Iterable iterable0 = this.getPollAdapter().getItems();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            String s = ((PollSubItem)object0).getPath();
            if(s != null && s.length() != 0) {
                arrayList0.add(object0);
            }
        }
        this.sendRequestToPollPlugin(new OpenPollImagePicker("poll", this, v, arrayList0));
    }

    @Override  // androidx.activity.ComponentActivity
    public void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        super.onSaveInstanceState(bundle0);
        this.saveCurrentState();
    }

    private final void saveCurrentState() {
        this.getViewModel().setItem(this.createTempSaveItem());
    }

    private final void sendRequestToPollPlugin(PluginSpecRequest pluginSpecRequest0) {
        int v = this.getEditorId();
        PluginSpecRequester.INSTANCE.request(pluginSpecRequest0, v);
    }

    public final void setBinding(KeActivityPollCreatorBinding keActivityPollCreatorBinding0) {
        A.checkNotNullParameter(keActivityPollCreatorBinding0, "<set-?>");
        this.binding = keActivityPollCreatorBinding0;
    }

    private final void setData(PollItem pollItem0) {
        if(pollItem0 == null) {
            return;
        }
        this.getBinding().navigationTitle.setText(com.kakao.keditor.R.string.title_poll_modify);
        this.getBinding().titleInput.setText(pollItem0.getTitle());
        Date date0 = PollCreatorConstKt.getCalendarDateFormat().parse(pollItem0.getStartDate());
        if(date0 != null) {
            this.getPollAdapter().getStartSelectedDate().setTime(date0);
        }
        Date date1 = PollCreatorConstKt.getCalendarDateFormat().parse(pollItem0.getEndDate());
        if(date1 != null) {
            this.getPollAdapter().getEndSelectedDate().setTime(date1);
        }
        this.getPollAdapter().setStartDate(PollCreatorConstKt.getCalendarDateDisplayFormat().format(this.getPollAdapter().getStartSelectedDate().getTime()));
        this.getPollAdapter().setEndDate(PollCreatorConstKt.getCalendarDateDisplayFormat().format(this.getPollAdapter().getEndSelectedDate().getTime()));
        this.getPollAdapter().setPickCount(pollItem0.getSelectCount());
        this.getPollAdapter().setPollId(pollItem0.getId());
        this.getPollAdapter().setItems(pollItem0.getSubItems());
        this.getPollAdapter().notifyDataSetChanged();
    }
}

