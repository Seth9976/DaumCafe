package com.kakao.keditor.plugin.itemspec;

import T7.a;
import U7.l;
import android.content.Context;
import com.kakao.keditor.BR;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItemSpec;
import com.kakao.keditor.plugin.itemspec.paragraph.TextItem;
import com.kakao.keditor.plugin.itemspec.unsupport.UnsupportItemSpec;
import com.kakao.keditor.toolbar.category.ToolbarCategory.Idle;
import com.kakao.keditor.util.eventbus.ItemSpecRequest.FocusCategory;
import com.kakao.keditor.util.eventbus.ItemSpecRequest.UpdateItemSpec;
import com.kakao.keditor.util.eventbus.ItemSpecRequest;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshAll;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.p0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\r\u001A\u00020\f\"\f\b\u0000\u0010\u0007*\u0006\u0012\u0002\b\u00030\u00062\f\u0010\t\u001A\b\u0012\u0004\u0012\u00028\u00000\b2\u0010\u0010\u000B\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\nH\u0002¢\u0006\u0004\b\r\u0010\u000EJ\u0015\u0010\u0011\u001A\u00020\f2\u0006\u0010\u0010\u001A\u00020\u000F¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0014\u001A\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001A\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u0014\u001A\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001AJ\u0019\u0010\u001C\u001A\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u001B\u001A\u00020\u000F¢\u0006\u0004\b\u001C\u0010\u001DJ\u0015\u0010\u001E\u001A\u00020\u000F2\u0006\u0010\u0014\u001A\u00020\u0013¢\u0006\u0004\b\u001E\u0010\u001FJ\u001F\u0010!\u001A\u00020\f2\u0010\u0010 \u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\n¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001A\u00020\fH\u0086@¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001A\u0004\b&\u0010\'R!\u0010\u000B\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180(8\u0006¢\u0006\f\n\u0004\b\u000B\u0010)\u001A\u0004\b*\u0010+R\u0011\u0010.\u001A\u00020\u000F8F¢\u0006\u0006\u001A\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/kakao/keditor/plugin/itemspec/ItemSpec;", "T", "Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$UpdateItemSpec;", "request", "", "itemSpecList", "Lkotlin/L;", "handleUpdateItemSpec", "(Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$UpdateItemSpec;Ljava/util/List;)V", "", "editorId", "initItemSpecs", "(I)V", "", "type", "", "hasType", "(Ljava/lang/String;)Z", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "byType", "(Ljava/lang/String;)Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "index", "byIndex", "(I)Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "indexByType", "(Ljava/lang/String;)I", "itemSpecs", "add", "(Ljava/util/List;)V", "startFlow", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljava/util/List;", "getItemSpecList", "()Ljava/util/List;", "getSize", "()I", "size", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ItemSpecs {
    private final Context context;
    private final List itemSpecList;

    public ItemSpecs(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.context = context0;
        this.itemSpecList = h0.mutableListOf(new RootItemSpec[]{new ParagraphItemSpec(), new UnsupportItemSpec()});
    }

    public final void add(List list0) {
        A.checkNotNullParameter(list0, "itemSpecs");
        for(Object object0: list0) {
            RootItemSpec rootItemSpec0 = (RootItemSpec)object0;
            for(Object object1: this.itemSpecList) {
                if(!A.areEqual(((RootItemSpec)object1).type(), rootItemSpec0.type())) {
                    continue;
                }
                goto label_11;
            }
            object1 = null;
        label_11:
            if(((RootItemSpec)object1) != null) {
                this.itemSpecList.remove(((RootItemSpec)object1));
            }
            this.itemSpecList.add(rootItemSpec0);
        }
        String s = s0.joinToString$default(list0, null, null, null, 0, null, com.kakao.keditor.plugin.itemspec.ItemSpecs.add.2.INSTANCE, 0x1F, null);
        Keditor.INSTANCE.log(this, "Added itemSpecs " + s);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\n\u0010\u0002\u001A\u0006\u0012\u0002\b\u00030\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.keditor.plugin.itemspec.ItemSpecs.add.2 extends Lambda implements l {
            public static final com.kakao.keditor.plugin.itemspec.ItemSpecs.add.2 INSTANCE;

            static {
                com.kakao.keditor.plugin.itemspec.ItemSpecs.add.2.INSTANCE = new com.kakao.keditor.plugin.itemspec.ItemSpecs.add.2();
            }

            public com.kakao.keditor.plugin.itemspec.ItemSpecs.add.2() {
                super(1);
            }

            public final CharSequence invoke(RootItemSpec rootItemSpec0) {
                A.checkNotNullParameter(rootItemSpec0, "it");
                return rootItemSpec0.type();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((RootItemSpec)object0));
            }
        }

    }

    public final RootItemSpec byIndex(int v) {
        return v < 0 && v >= this.getSize() ? new UnsupportItemSpec() : ((RootItemSpec)this.itemSpecList.get(v));
    }

    public final RootItemSpec byType(String s) {
        Object object0 = null;
        A.checkNotNullParameter(s, "type");
        for(Object object1: this.itemSpecList) {
            if(((RootItemSpec)object1).typeOf(s)) {
                object0 = object1;
                break;
            }
        }
        return ((RootItemSpec)object0) == null ? new UnsupportItemSpec() : ((RootItemSpec)object0);
    }

    public final Context getContext() {
        return this.context;
    }

    public final List getItemSpecList() {
        return this.itemSpecList;
    }

    public final int getSize() {
        return this.itemSpecList.size();
    }

    private final void handleUpdateItemSpec(UpdateItemSpec itemSpecRequest$UpdateItemSpec0, List list0) {
        ItemSpec itemSpec0 = (ItemSpec)s0.firstOrNull(p0.filterIsInstance(list0, a.getJavaClass(itemSpecRequest$UpdateItemSpec0.getType())));
        if(itemSpec0 != null) {
            itemSpecRequest$UpdateItemSpec0.getUpdate().invoke(itemSpec0);
            KeEvent.INSTANCE.postInScope(RefreshAll.INSTANCE);
        }
    }

    public final boolean hasType(String s) {
        A.checkNotNullParameter(s, "type");
        for(Object object0: this.itemSpecList) {
            if(((RootItemSpec)object0).typeOf(s)) {
                return object0 != null;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public final int indexByType(String s) {
        A.checkNotNullParameter(s, "type");
        int v = 0;
        int v1 = 0;
        Iterator iterator0 = this.itemSpecList.iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                v1 = -1;
                break;
            }
            Object object0 = iterator0.next();
            if(((RootItemSpec)object0).typeOf(s)) {
                break;
            }
            ++v1;
        }
        if(v1 == -1) {
            for(Object object1: this.itemSpecList) {
                if(((RootItemSpec)object1).typeOf("unsupported")) {
                    return v;
                }
                ++v;
            }
            return -1;
        }
        return v1;
    }

    public final void initItemSpecs(int v) {
        for(Object object0: this.itemSpecList) {
            ((RootItemSpec)object0).setEditorId(v);
            ((RootItemSpec)object0).createContextMenu(this.context);
        }
    }

    public final Object startFlow(d d0) {
        Object object0 = new h() {
            final h $this_unsafeTransform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.2.2 itemSpecs$startFlow$$inlined$subscribe$2$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.2.2.1 itemSpecs$startFlow$$inlined$subscribe$2$2$10;
                        if(d0 instanceof com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.2.2.1) {
                            itemSpecs$startFlow$$inlined$subscribe$2$2$10 = (com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.2.2.1)d0;
                            int v = itemSpecs$startFlow$$inlined$subscribe$2$2$10.label;
                            if((v & 0x80000000) == 0) {
                                itemSpecs$startFlow$$inlined$subscribe$2$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.2.2.this = itemSpecs$startFlow$$inlined$subscribe$2$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.2.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                itemSpecs$startFlow$$inlined$subscribe$2$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            itemSpecs$startFlow$$inlined$subscribe$2$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                int label;
                                Object result;

                                {
                                    com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.2.2.this = itemSpecs$startFlow$$inlined$subscribe$2$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.2.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = itemSpecs$startFlow$$inlined$subscribe$2$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(itemSpecs$startFlow$$inlined$subscribe$2$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                i i0 = this.$this_unsafeFlow;
                                if(object0 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.kakao.keditor.util.eventbus.ItemSpecRequest");
                                }
                                itemSpecs$startFlow$$inlined$subscribe$2$2$10.label = 1;
                                return i0.emit(((ItemSpecRequest)object0), itemSpecs$startFlow$$inlined$subscribe$2$2$10) == object2 ? object2 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object1);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(itemSpecs$startFlow$$inlined$subscribe$2$20, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }.collect(new i() {
            {
                ItemSpecs.this = itemSpecs0;
                super();
            }

            public final Object emit(ItemSpecRequest itemSpecRequest0, d d0) {
                String s1;
                Keditor.INSTANCE.log(ItemSpecs.this, "ItemSpecRequest : " + itemSpecRequest0);
                if(itemSpecRequest0 instanceof FocusCategory) {
                    for(Object object0: ItemSpecs.this.getItemSpecList()) {
                        RootItemSpec rootItemSpec0 = (RootItemSpec)object0;
                        KeditorView keditorView0 = rootItemSpec0.findKeditorView();
                        if(keditorView0 != null && keditorView0.isReadOnly()) {
                            return L.INSTANCE;
                        }
                        KeditorItem keditorItem0 = ((FocusCategory)itemSpecRequest0).getItem();
                        if(keditorItem0 == null) {
                            s1 = "";
                        }
                        else {
                            String s = keditorItem0.getType();
                            if(s != null) {
                                s1 = s;
                            }
                        }
                        boolean z = rootItemSpec0.typeOf(s1);
                        rootItemSpec0.getContextMenuBinding().setVariable(BR.displayMenu, O7.a.boxBoolean(z));
                        if(z) {
                            rootItemSpec0.bind(((FocusCategory)itemSpecRequest0).getItem(), (((FocusCategory)itemSpecRequest0).getItem() instanceof TextItem ? ((FocusCategory)itemSpecRequest0).getView() : null));
                        }
                    }
                    if(((FocusCategory)itemSpecRequest0).getItem() == null) {
                        com.kakao.keditor.util.eventbus.ToolbarRequest.FocusCategory toolbarRequest$FocusCategory0 = new com.kakao.keditor.util.eventbus.ToolbarRequest.FocusCategory(Idle.INSTANCE);
                        KeEvent.INSTANCE.postInScope(toolbarRequest$FocusCategory0);
                        return L.INSTANCE;
                    }
                }
                else if(itemSpecRequest0 instanceof UpdateItemSpec) {
                    ItemSpecs.this.handleUpdateItemSpec(((UpdateItemSpec)itemSpecRequest0), ItemSpecs.this.getItemSpecList());
                }
                return L.INSTANCE;
            }

            @Override  // kotlinx.coroutines.flow.i
            public Object emit(Object object0, d d0) {
                return this.emit(((ItemSpecRequest)object0), d0);
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001A\u00020\u00042\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/h;", "Lkotlinx/coroutines/flow/i;", "collector", "Lkotlin/L;", "collect", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/d;)Ljava/lang/Object;", "com/kakao/keditor/util/eventbus/KeEvent$subscribe$$inlined$filter$1", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1 implements h {
            final h $this_unsafeTransform$inlined;

            public com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1(h h0) {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1.2 itemSpecs$startFlow$$inlined$subscribe$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1.2.1 itemSpecs$startFlow$$inlined$subscribe$1$2$10;
                        if(d0 instanceof com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1.2.1) {
                            itemSpecs$startFlow$$inlined$subscribe$1$2$10 = (com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1.2.1)d0;
                            int v = itemSpecs$startFlow$$inlined$subscribe$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                itemSpecs$startFlow$$inlined$subscribe$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1.2.this = itemSpecs$startFlow$$inlined$subscribe$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                itemSpecs$startFlow$$inlined$subscribe$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            itemSpecs$startFlow$$inlined$subscribe$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                Object L$1;
                                int label;
                                Object result;

                                {
                                    com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1.2.this = itemSpecs$startFlow$$inlined$subscribe$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.keditor.plugin.itemspec.ItemSpecs.startFlow..inlined.subscribe.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = itemSpecs$startFlow$$inlined$subscribe$1$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(itemSpecs$startFlow$$inlined$subscribe$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                i i0 = this.$this_unsafeFlow;
                                if(object0 instanceof ItemSpecRequest) {
                                    itemSpecs$startFlow$$inlined$subscribe$1$2$10.label = 1;
                                    if(i0.emit(object0, itemSpecs$startFlow$$inlined$subscribe$1$2$10) == object2) {
                                        return object2;
                                    }
                                }
                                return L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object1);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(itemSpecs$startFlow$$inlined$subscribe$1$20, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }

    }
}

