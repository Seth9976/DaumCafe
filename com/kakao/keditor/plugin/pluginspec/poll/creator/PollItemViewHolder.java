package com.kakao.keditor.plugin.pluginspec.poll.creator;

import U7.a;
import Va.b;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import com.kakao.common.util.TextCounterKt;
import com.kakao.common.view.SoftInputKt;
import com.kakao.common.widget.CommonViewUtilKt;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.delegate.ImageLoader.DefaultImpls;
import com.kakao.keditor.delegate.ImageLoader;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.extension.ContentDescriptionKt;
import com.kakao.keditor.plugin.extension.CustomAction;
import com.kakao.keditor.plugin.itemspec.poll.PollSubItem;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000E\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u000BH\u0002¢\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0011\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001D\u0010\u0014\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0013\u001A\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001B\u001A\u00020\u001A8\u0006¢\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u001D\u0010\u001ER\u0014\u0010 \u001A\u00020\u001F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0017R\u0014\u0010#\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0017¨\u0006$"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemViewHolder;", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollViewHolder;", "Lcom/kakao/keditor/plugin/itemspec/poll/PollSubItem;", "Landroid/view/View;", "view", "Landroid/graphics/Typeface;", "typeface", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;", "itemListener", "<init>", "(Landroid/view/View;Landroid/graphics/Typeface;Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;)V", "", "position", "Lkotlin/L;", "updateAccessibilityText", "(I)V", "pollItem", "bind", "(Lcom/kakao/keditor/plugin/itemspec/poll/PollSubItem;)V", "item", "updateAccessibilityDescriptions", "(ILcom/kakao/keditor/plugin/itemspec/poll/PollSubItem;)V", "borderLayout", "Landroid/view/View;", "getBorderLayout", "()Landroid/view/View;", "Landroid/widget/EditText;", "text", "Landroid/widget/EditText;", "getText", "()Landroid/widget/EditText;", "Landroid/widget/ImageView;", "image", "Landroid/widget/ImageView;", "emptyImage", "remove", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollItemViewHolder extends PollViewHolder {
    private final View borderLayout;
    private final View emptyImage;
    private final ImageView image;
    private final View remove;
    private final EditText text;

    public PollItemViewHolder(View view0, Typeface typeface0, PollItemListener pollItemListener0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(pollItemListener0, "itemListener");
        super(view0);
        View view1 = view0.findViewById(id.poll_item_border_layout);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.borderLayout = view1;
        View view2 = view0.findViewById(id.poll_item_text);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.text = (EditText)view2;
        View view3 = view0.findViewById(id.poll_item_image);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.image = (ImageView)view3;
        View view4 = view0.findViewById(id.poll_item_image_empty);
        A.checkNotNullExpressionValue(view4, "findViewById(...)");
        this.emptyImage = view4;
        View view5 = view0.findViewById(id.poll_item_remove);
        A.checkNotNullExpressionValue(view5, "findViewById(...)");
        this.remove = view5;
        view5.setOnClickListener(new d(pollItemListener0, this, 0));
        if(typeface0 != null) {
            ((EditText)view2).setTypeface(typeface0);
        }
        ((EditText)view2).setOnFocusChangeListener(new b(this, 5));
        ((EditText)view2).addTextChangedListener(new TextWatcher(pollItemListener0) {
            final PollItemListener $itemListener;

            {
                PollItemViewHolder.this = pollItemViewHolder0;
                this.$itemListener = pollItemListener0;
                super();
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                if(TextCounterKt.getGraphemeLength(String.valueOf(charSequence0)) > 40) {
                    int v3 = PollItemViewHolder.this.getText().getSelectionStart();
                    String s = TextCounterKt.getBreakIteratorSubstring(String.valueOf(charSequence0), 40);
                    PollItemViewHolder.this.getText().setText(s);
                    if(v3 > s.length()) {
                        v3 = s.length();
                    }
                    PollItemViewHolder.this.getText().setSelection(v3);
                    return;
                }
                int v4 = PollItemViewHolder.this.getAdapterPosition();
                this.$itemListener.updateText(String.valueOf(charSequence0), v4);
            }
        });
        view4.setOnClickListener(new d(pollItemListener0, this, 1));
    }

    private static final void _init_$lambda$0(PollItemListener pollItemListener0, PollItemViewHolder pollItemViewHolder0, View view0) {
        A.checkNotNullParameter(pollItemListener0, "$itemListener");
        A.checkNotNullParameter(pollItemViewHolder0, "this$0");
        pollItemListener0.remove(pollItemViewHolder0.getAdapterPosition(), pollItemViewHolder0.itemView.getHeight());
    }

    private static final void _init_$lambda$2(PollItemViewHolder pollItemViewHolder0, View view0, boolean z) {
        A.checkNotNullParameter(pollItemViewHolder0, "this$0");
        pollItemViewHolder0.updateAccessibilityText(pollItemViewHolder0.getAdapterPosition());
        pollItemViewHolder0.borderLayout.setBackgroundResource((z ? drawable.ke_border_poll_item_focused : drawable.ke_border_poll_radius_3));
    }

    private static final void _init_$lambda$3(PollItemListener pollItemListener0, PollItemViewHolder pollItemViewHolder0, View view0) {
        A.checkNotNullParameter(pollItemListener0, "$itemListener");
        A.checkNotNullParameter(pollItemViewHolder0, "this$0");
        pollItemListener0.clickImage(pollItemViewHolder0.getAdapterPosition());
    }

    public void bind(PollSubItem pollSubItem0) {
        A.checkNotNullParameter(pollSubItem0, "pollItem");
        this.text.setText(pollSubItem0.getTitle());
        if(pollSubItem0.getImage().length() > 0) {
            ImageLoader imageLoader0 = Keditor.INSTANCE.getImageLoader();
            if(imageLoader0 != null) {
                com.kakao.keditor.plugin.pluginspec.poll.creator.PollItemViewHolder.bind.1 pollItemViewHolder$bind$10 = new a() {
                    {
                        PollItemViewHolder.this = pollItemViewHolder0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        CommonViewUtilKt.convertRoundedDrawable(PollItemViewHolder.this.image, 2.0f);
                        PollItemViewHolder.this.image.setVisibility(0);
                    }
                };
                DefaultImpls.loadImage$default(imageLoader0, this.image, pollSubItem0.getImage(), "poll", null, null, null, null, pollItemViewHolder$bind$10, false, 376, null);
            }
        }
        else {
            this.image.setVisibility(8);
        }
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollViewHolder
    public void bind(Object object0) {
        this.bind(((PollSubItem)object0));
    }

    public final View getBorderLayout() {
        return this.borderLayout;
    }

    public final EditText getText() {
        return this.text;
    }

    public final void updateAccessibilityDescriptions(int v, PollSubItem pollSubItem0) {
        A.checkNotNullParameter(pollSubItem0, "item");
        this.updateAccessibilityText(v);
        A.checkNotNullExpressionValue(this.itemView, "itemView");
        kotlin.reflect.d d0 = G.getOrCreateKotlinClass(Button.class);
        CustomAction customAction0 = new CustomAction(id.accessibility_custom_action_0, string.action_poll_item_edit, new a() {
            {
                PollItemViewHolder.this = pollItemViewHolder0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PollItemViewHolder.this.getText().requestFocus();
                Context context0 = PollItemViewHolder.this.getText().getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                SoftInputKt.showSoftInput$default(context0, false, 1, null);
            }
        });
        CustomAction customAction1 = new CustomAction(id.accessibility_custom_action_1, string.action_poll_item_remove, new a() {
            {
                PollItemViewHolder.this = pollItemViewHolder0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PollItemViewHolder.this.remove.callOnClick();
            }
        });
        int v1 = id.accessibility_custom_action_2;
        int v2 = pollSubItem0.getImage().length() == 0 ? string.action_poll_item_add_image : string.action_poll_item_remove_image;
        ContentDescriptionKt.applyAccessibilityInfo$default(this.itemView, d0, null, null, h0.listOf(new CustomAction[]{customAction0, customAction1, new CustomAction(v1, v2, new a() {
            {
                PollItemViewHolder.this = pollItemViewHolder0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PollItemViewHolder.this.emptyImage.callOnClick();
            }
        })}), null, 22, null);
    }

    private final void updateAccessibilityText(int v) {
        Editable editable0 = this.text.getText();
        A.checkNotNullExpressionValue(editable0, "getText(...)");
        if(editable0.length() == 0) {
            A.checkNotNullExpressionValue(this.itemView, "itemView");
            ContentDescriptionKt.setContentDescriptionWith(this.itemView, string.cd_poll_edit_item_empty, new Object[]{((int)(v + 1))});
            return;
        }
        A.checkNotNullExpressionValue(this.itemView, "itemView");
        int v1 = string.cd_poll_edit_item;
        Object[] arr_object = {this.text.getText().toString(), ((int)(v + 1))};
        ContentDescriptionKt.setContentDescriptionWith(this.itemView, v1, arr_object);
    }
}

