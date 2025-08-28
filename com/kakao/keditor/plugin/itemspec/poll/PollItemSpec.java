package com.kakao.keditor.plugin.itemspec.poll;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.recyclerview.widget.a1;
import com.kakao.common.util.UnitConversionKt;
import com.kakao.common.widget.a;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorState;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.delegate.ImageLoader.DefaultImpls;
import com.kakao.keditor.delegate.ImageLoader;
import com.kakao.keditor.plugin.HasItemDecoration;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.AlignmentType.Others;
import com.kakao.keditor.plugin.databinding.KeItemPollBinding;
import com.kakao.keditor.plugin.databinding.KeItemPollSubBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarPollMenuBinding;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener;
import com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener;
import com.kakao.keditor.standard.EditTextStandardKt;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.EditKeditorItem;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.S0;
import kotlin.jvm.internal.A;
import kotlin.t;
import y0.j;
import y0.k;

@KeditorItemType(type = "poll")
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u001B\u0010\n\u001A\u00020\t*\u00020\u00062\u0006\u0010\b\u001A\u00020\u0007H\u0002\u00A2\u0006\u0004\b\n\u0010\u000BJ3\u0010\u0014\u001A\u00020\u00022\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000E2\u0012\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0014\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001A\u00020\u000E2\u0006\u0010\u000F\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0019\u001A\u00020\u0018H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u001F\u0010 \u001A\u00020\u001F2\u0006\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016\u00A2\u0006\u0004\b \u0010!J/\u0010(\u001A\u00020\t2\u0006\u0010\"\u001A\u00020\u001F2\u0006\u0010\u000F\u001A\u00020#2\u0006\u0010%\u001A\u00020$2\u0006\u0010\'\u001A\u00020&H\u0016\u00A2\u0006\u0004\b(\u0010)J\u0017\u0010*\u001A\u00020\t2\u0006\u0010\r\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b*\u0010+J#\u0010,\u001A\u00020\t2\b\u0010\u000F\u001A\u0004\u0018\u00010#2\b\u0010\"\u001A\u0004\u0018\u00010\u001FH\u0016\u00A2\u0006\u0004\b,\u0010-J\u000F\u0010/\u001A\u00020.H\u0016\u00A2\u0006\u0004\b/\u00100R\"\u00101\u001A\u00020$8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b1\u00102\u001A\u0004\b3\u00104\"\u0004\b5\u00106R \u00109\u001A\b\u0012\u0004\u0012\u000208078\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b9\u0010:\u001A\u0004\b;\u0010<R,\u0010>\u001A\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0011070=8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b>\u0010?\u001A\u0004\b@\u0010AR\"\u0010B\u001A\u00020$8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bB\u00102\u001A\u0004\bC\u00104\"\u0004\bD\u00106R\"\u0010E\u001A\u00020$8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bE\u00102\u001A\u0004\bF\u00104\"\u0004\bG\u00106R\"\u0010H\u001A\u00020\u001F8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\bH\u0010I\u001A\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001A\u00020N8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bO\u0010P\u001A\u0004\bQ\u0010R\"\u0004\bS\u0010T\u00A8\u0006U"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/poll/PollItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/poll/PollItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "Landroid/widget/ImageView;", "", "radius", "Lkotlin/L;", "convertRoundedDrawable", "(Landroid/widget/ImageView;F)V", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/poll/PollItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/poll/PollItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroidx/recyclerview/widget/a1;", "itemDecoration", "()Landroidx/recyclerview/widget/a1;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "Lcom/kakao/keditor/KeditorItem;", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "Lcom/kakao/keditor/plugin/itemspec/ItemValidator;", "childValidators", "Ljava/util/Set;", "getChildValidators", "()Ljava/util/Set;", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarPollMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarPollMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarPollMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarPollMenuBinding;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollItemSpec extends RootItemSpec implements HasItemDecoration {
    private final Set childValidators;
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private final Map knownEnumValues;
    private int layout;
    public KeToolbarPollMenuBinding menuBinding;

    public PollItemSpec() {
        super();
        this.childValidators = S0.setOf(PollSubItemSpec.INSTANCE);
        this.knownEnumValues = F0.mapOf(t.to("align", Alignment.Companion.typeSet()));
        this.layout = layout.ke_item_poll;
        this.contextMenulayout = layout.ke_toolbar_poll_menu;
    }

    public static void a(ImageView imageView0, float f) {
        PollItemSpec.convertRoundedDrawable$lambda$11(imageView0, f);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.poll.PollItem");
        int v = this.indexOf(keditorItem0);
        this.getMenuBinding().setAlignment(((PollItem)keditorItem0).getAlignment());
        this.getMenuBinding().setCodeMenuListener(new CodeMenuClickListener(this) {
            final int $currentPosition;

            {
                this.$currentPosition = v;
                PollItemSpec.this = pollItemSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener
            public void onItemEditClicked() {
                KeditorItem keditorItem0 = PollItemSpec.this.getItem(this.$currentPosition);
                EditKeditorItem pluginSpecRequest$EditKeditorItem0 = new EditKeditorItem("poll", this.$currentPosition, keditorItem0);
                KeEvent.INSTANCE.postInScope(pluginSpecRequest$EditKeditorItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "poll-toolbar", "edit", null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.CodeMenuClickListener
            public void onRemoveMenuClicked() {
            }
        });
        this.getMenuBinding().setAlignMenuClickListener(new SimpleAlignMenuClickListener(this, v) {
            final int $currentPosition;
            final KeditorItem $item;

            {
                this.$item = keditorItem0;
                PollItemSpec.this = pollItemSpec0;
                this.$currentPosition = v;
                super();
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener
            public void onAlignmentClicked(Alignment alignment0) {
                A.checkNotNullParameter(alignment0, "alignment");
                Alignment alignment1 = alignment0.next(Others.INSTANCE);
                ((PollItem)this.$item).setAlignment(alignment1);
                PollItemSpec.this.getMenuBinding().setAlignment(((PollItem)this.$item).getAlignment());
                String s = ((PollItem)this.$item).getAlignment().toCdmValue(Others.INSTANCE);
                Keditor.clickEvent$default(Keditor.INSTANCE, "poll-toolbar", s, null, 4, null);
            }

            @Override  // com.kakao.keditor.plugin.itemspec.menulistener.SimpleAlignMenuClickListener
            public void onRemoveMenuClicked() {
                RemoveItem viewRequest$RemoveItem0 = new RemoveItem(this.$currentPosition, false, 2, null);
                KeEvent.INSTANCE.postInScope(viewRequest$RemoveItem0);
                Keditor.clickEvent$default(Keditor.INSTANCE, "poll-toolbar", "remove", null, 4, null);
            }
        });
    }

    private final void convertRoundedDrawable(ImageView imageView0, float f) {
        imageView0.post(new a(imageView0, f, 1));
    }

    private static final void convertRoundedDrawable$lambda$11(ImageView imageView0, float f) {
        A.checkNotNullParameter(imageView0, "$this_convertRoundedDrawable");
        Drawable drawable0 = imageView0.getDrawable();
        if(drawable0 != null && drawable0 instanceof BitmapDrawable) {
            j j0 = k.create(imageView0.getContext().getResources(), ((BitmapDrawable)drawable0).getBitmap());
            j0.setCornerRadius(UnitConversionKt.dp2px(f));
            A.checkNotNullExpressionValue(j0, "apply(...)");
            imageView0.setImageDrawable(j0);
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        A.checkNotNullParameter(context0, "context");
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.setMenuBinding(((KeToolbarPollMenuBinding)w0));
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemSpec
    public Set getChildValidators() {
        return this.childValidators;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public W getContextMenuBinding() {
        return this.getMenuBinding();
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public View getContextMenuLayoutView() {
        View view0 = this.contextMenuLayoutView;
        if(view0 != null) {
            return view0;
        }
        A.throwUninitializedPropertyAccessException("contextMenuLayoutView");
        return null;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public int getContextMenulayout() {
        return this.contextMenulayout;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public int getEditorId() {
        return this.editorId;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemSpec
    public Map getKnownEnumValues() {
        return this.knownEnumValues;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public int getLayout() {
        return this.layout;
    }

    public final KeToolbarPollMenuBinding getMenuBinding() {
        KeToolbarPollMenuBinding keToolbarPollMenuBinding0 = this.menuBinding;
        if(keToolbarPollMenuBinding0 != null) {
            return keToolbarPollMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return PollItemDecoration.INSTANCE;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemPollBinding keItemPollBinding0 = (KeItemPollBinding)i.bind(view0);
        if(keItemPollBinding0 != null) {
            keItemPollBinding0.setPollItem(((PollItem)keditorItem0));
            keItemPollBinding0.setHasFocus(v == keditorState0.getFocusedItemPosition());
            if(keItemPollBinding0.kePluginPollItemOptionSelect.getChildCount() > 0) {
                keItemPollBinding0.kePluginPollItemOptionSelect.removeAllViews();
            }
            for(Object object0: ((PollItem)keditorItem0).getSubItems()) {
                PollSubItem pollSubItem0 = (PollSubItem)object0;
                KeItemPollSubBinding keItemPollSubBinding0 = (KeItemPollSubBinding)i.inflate(LayoutInflater.from(view0.getContext()), layout.ke_item_poll_sub, keItemPollBinding0.kePluginPollItemOptionSelect, true);
                keItemPollSubBinding0.setPollSubItem(pollSubItem0);
                ImageLoader imageLoader0 = Keditor.INSTANCE.getImageLoader();
                if(imageLoader0 != null) {
                    A.checkNotNullExpressionValue(keItemPollSubBinding0.kePluginPollItemImage, "kePluginPollItemImage");
                    com.kakao.keditor.plugin.itemspec.poll.PollItemSpec.onItemBound.1.1 pollItemSpec$onItemBound$1$10 = new U7.a(keItemPollSubBinding0) {
                        final KeItemPollSubBinding $binding;

                        {
                            PollItemSpec.this = pollItemSpec0;
                            this.$binding = keItemPollSubBinding0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            A.checkNotNullExpressionValue(this.$binding.kePluginPollItemImage, "kePluginPollItemImage");
                            PollItemSpec.this.convertRoundedDrawable(this.$binding.kePluginPollItemImage, 2.0f);
                        }
                    };
                    DefaultImpls.loadImage$default(imageLoader0, keItemPollSubBinding0.kePluginPollItemImage, pollSubItem0.getImage(), "poll", null, null, pollItemSpec$onItemBound$1$10, null, null, false, 472, null);
                }
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        KeItemPollBinding keItemPollBinding0 = (KeItemPollBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false);
        A.checkNotNullExpressionValue(keItemPollBinding0.kePluginPollTitle, "kePluginPollTitle");
        EditTextStandardKt.applyCustomFont(keItemPollBinding0.kePluginPollTitle);
        A.checkNotNullExpressionValue(keItemPollBinding0.kePluginPollType, "kePluginPollType");
        EditTextStandardKt.applyCustomFont(keItemPollBinding0.kePluginPollType);
        View view0 = keItemPollBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setContextMenuLayoutView(View view0) {
        A.checkNotNullParameter(view0, "<set-?>");
        this.contextMenuLayoutView = view0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setContextMenulayout(int v) {
        this.contextMenulayout = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public void setEditorId(int v) {
        this.editorId = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setLayout(int v) {
        this.layout = v;
    }

    public final void setMenuBinding(KeToolbarPollMenuBinding keToolbarPollMenuBinding0) {
        A.checkNotNullParameter(keToolbarPollMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarPollMenuBinding0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((PollItem)keditorItem0));
    }

    public Item toCdmItem(PollItem pollItem0) {
        A.checkNotNullParameter(pollItem0, "item");
        String s = pollItem0.getType();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("id", pollItem0.getId());
        linkedHashMap0.put("selectCount", pollItem0.getSelectCount());
        linkedHashMap0.put("title", pollItem0.getTitle());
        linkedHashMap0.put("startDate", pollItem0.getStartDate());
        linkedHashMap0.put("endDate", pollItem0.getEndDate());
        linkedHashMap0.put("editable", Boolean.valueOf(pollItem0.getEditable()));
        linkedHashMap0.put("align", pollItem0.getValueOrBypass("align", pollItem0.getAlignment().toCdmValue(Others.INSTANCE)));
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: pollItem0.getSubItems()) {
            arrayList0.add(PollSubItemSpec.INSTANCE.convertToCdmItem(((PollSubItem)object0)));
        }
        return new Item(s, linkedHashMap0, arrayList0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public PollItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        boolean z;
        String s3;
        String s2;
        String s1;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        PollItem pollItem0 = new PollItem();
        Double double0 = null;
        Object object0 = ItemValidatorKt.pop$default(map0, "id", false, 2, null);
        String s = "";
        if(object0 == null) {
            s1 = "";
        }
        else {
            s1 = object0.toString();
            if(s1 == null) {
                s1 = "";
            }
        }
        pollItem0.setId(s1);
        Object object1 = ItemValidatorKt.pop(map0, "selectCount", true);
        if(object1 instanceof Double) {
            double0 = (Double)object1;
        }
        pollItem0.setSelectCount((double0 == null ? 1 : ((int)(((double)double0)))));
        Object object2 = ItemValidatorKt.pop(map0, "title", true);
        if(object2 == null) {
            s2 = "";
        }
        else {
            s2 = object2.toString();
            if(s2 == null) {
                s2 = "";
            }
        }
        pollItem0.setTitle(s2);
        Object object3 = ItemValidatorKt.pop(map0, "startDate", true);
        if(object3 == null) {
            s3 = "";
        }
        else {
            s3 = object3.toString();
            if(s3 == null) {
                s3 = "";
            }
        }
        pollItem0.setStartDate(s3);
        Object object4 = ItemValidatorKt.pop(map0, "endDate", true);
        if(object4 != null) {
            String s4 = object4.toString();
            if(s4 != null) {
                s = s4;
            }
        }
        pollItem0.setEndDate(s);
        Object object5 = ItemValidatorKt.pop(map0, "editable", true);
        if(object5 == null) {
            z = true;
        }
        else {
            String s5 = object5.toString();
            z = s5 == null ? true : Boolean.parseBoolean(s5);
        }
        pollItem0.setEditable(z);
        String s6 = this.popValueOrDefault(map0, "align", Alignment.Companion.defaultCDM(Others.INSTANCE), true);
        pollItem0.setAlignment(Alignment.Companion.byNameText(s6, Others.INSTANCE));
        List list0 = cDM$Item0.getChildren();
        if(list0 != null) {
            for(Object object6: list0) {
                pollItem0.getSubItems().add(PollSubItemSpec.INSTANCE.convertToKeditorItem(context0, ((Item)object6)));
            }
        }
        return pollItem0;
    }
}

