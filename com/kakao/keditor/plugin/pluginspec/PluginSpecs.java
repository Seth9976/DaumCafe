package com.kakao.keditor.plugin.pluginspec;

import U7.l;
import android.content.Context;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.pluginspec.paragraph.ParagraphPluginSpec;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.CreateItem;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.RunIconClick;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000B\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001D\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u0010\u001A\u0004\u0018\u00010\u000F2\u0006\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001A\u00020\u00062\u0006\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u001B\u0010\u0016\u001A\u00020\n2\f\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u000F0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\nH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\u0004\b\u001A\u0010\u001BJ\u0015\u0010\u001C\u001A\u00020\u00062\u0006\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u001C\u0010\u0013R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001D\u001A\u0004\b\u001E\u0010\u001FR\u001D\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u000F0 8\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001A\u0004\b\"\u0010\u001BR\u0011\u0010%\u001A\u00020\u00068F¢\u0006\u0006\u001A\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/PluginSpecs;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "editorId", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lkotlin/L;", "initPlugins", "(ILcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "", "type", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "byType", "(Ljava/lang/String;)Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "indexByType", "(Ljava/lang/String;)I", "", "plugins", "add", "(Ljava/util/List;)V", "startFlow", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "allTypes", "()Ljava/util/List;", "pluginId", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "Ljava/util/List;", "getPlugins", "getSize", "()I", "size", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PluginSpecs {
    private final Context context;
    private final List plugins;

    public PluginSpecs(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.context = context0;
        this.plugins = h0.mutableListOf(new PluginSpec[]{new ParagraphPluginSpec()});
    }

    public final void add(List list0) {
        A.checkNotNullParameter(list0, "plugins");
        for(Object object0: list0) {
            PluginSpec pluginSpec0 = (PluginSpec)object0;
            for(Object object1: this.plugins) {
                if(!A.areEqual(((PluginSpec)object1).type(), pluginSpec0.type())) {
                    continue;
                }
                goto label_11;
            }
            object1 = null;
        label_11:
            if(((PluginSpec)object1) != null) {
                this.plugins.remove(((PluginSpec)object1));
            }
            this.plugins.add(pluginSpec0);
        }
        String s = s0.joinToString$default(list0, null, null, null, 0, null, com.kakao.keditor.plugin.pluginspec.PluginSpecs.add.2.INSTANCE, 0x1F, null);
        Keditor.INSTANCE.log(this, "Added plugins " + s);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.keditor.plugin.pluginspec.PluginSpecs.add.2 extends Lambda implements l {
            public static final com.kakao.keditor.plugin.pluginspec.PluginSpecs.add.2 INSTANCE;

            static {
                com.kakao.keditor.plugin.pluginspec.PluginSpecs.add.2.INSTANCE = new com.kakao.keditor.plugin.pluginspec.PluginSpecs.add.2();
            }

            public com.kakao.keditor.plugin.pluginspec.PluginSpecs.add.2() {
                super(1);
            }

            public final CharSequence invoke(PluginSpec pluginSpec0) {
                A.checkNotNullParameter(pluginSpec0, "it");
                return pluginSpec0.type();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((PluginSpec)object0));
            }
        }

    }

    public final List allTypes() {
        List list0 = new ArrayList(i0.collectionSizeOrDefault(this.plugins, 10));
        for(Object object0: this.plugins) {
            list0.add(((PluginSpec)object0).type());
        }
        return list0;
    }

    public final PluginSpec byType(String s) {
        A.checkNotNullParameter(s, "type");
        for(Object object0: this.plugins) {
            if(((PluginSpec)object0).typeOf(s)) {
                return (PluginSpec)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final Context getContext() {
        return this.context;
    }

    public final List getPlugins() {
        return this.plugins;
    }

    public final int getSize() {
        return this.plugins.size();
    }

    public final int indexByType(String s) {
        A.checkNotNullParameter(s, "type");
        int v = 0;
        Iterator iterator0 = this.plugins.iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                v = -1;
                break;
            }
            Object object0 = iterator0.next();
            if(A.areEqual(((PluginSpec)object0).type(), s)) {
                break;
            }
            ++v;
        }
        return v == -1 ? this.indexByType("unsupported") : v;
    }

    public final void initPlugins(int v, ItemSpecs itemSpecs0) {
        A.checkNotNullParameter(itemSpecs0, "itemSpecs");
        for(Object object0: this.plugins) {
            ((PluginSpec)object0).setEditorId(v);
            ((PluginSpec)object0).initPluginSpec(this.context, itemSpecs0);
        }
    }

    public final int pluginId(String s) {
        A.checkNotNullParameter(s, "type");
        return this.indexByType(s);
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
                com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.2.2 pluginSpecs$startFlow$$inlined$subscribe$2$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.2.2.1 pluginSpecs$startFlow$$inlined$subscribe$2$2$10;
                        if(d0 instanceof com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.2.2.1) {
                            pluginSpecs$startFlow$$inlined$subscribe$2$2$10 = (com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.2.2.1)d0;
                            int v = pluginSpecs$startFlow$$inlined$subscribe$2$2$10.label;
                            if((v & 0x80000000) == 0) {
                                pluginSpecs$startFlow$$inlined$subscribe$2$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.2.2.this = pluginSpecs$startFlow$$inlined$subscribe$2$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.2.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                pluginSpecs$startFlow$$inlined$subscribe$2$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            pluginSpecs$startFlow$$inlined$subscribe$2$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                int label;
                                Object result;

                                {
                                    com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.2.2.this = pluginSpecs$startFlow$$inlined$subscribe$2$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.2.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = pluginSpecs$startFlow$$inlined$subscribe$2$2$10.result;
                        Object object2 = a.getCOROUTINE_SUSPENDED();
                        switch(pluginSpecs$startFlow$$inlined$subscribe$2$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                i i0 = this.$this_unsafeFlow;
                                if(object0 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.kakao.keditor.util.eventbus.PluginSpecRequest");
                                }
                                pluginSpecs$startFlow$$inlined$subscribe$2$2$10.label = 1;
                                return i0.emit(((PluginSpecRequest)object0), pluginSpecs$startFlow$$inlined$subscribe$2$2$10) == object2 ? object2 : L.INSTANCE;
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
                Object object0 = this.$this_unsafeTransform$inlined.collect(pluginSpecs$startFlow$$inlined$subscribe$2$20, d0);
                return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }.collect(new i() {
            {
                PluginSpecs.this = pluginSpecs0;
                super();
            }

            public final Object emit(PluginSpecRequest pluginSpecRequest0, d d0) {
                L l0;
                Keditor.INSTANCE.log(PluginSpecs.this, "PluginSpecRequest : " + pluginSpecRequest0);
                PluginSpec pluginSpec0 = PluginSpecs.this.byType(pluginSpecRequest0.getRequestType());
                if(pluginSpec0 == null) {
                    l0 = null;
                }
                else {
                    KeditorView keditorView0 = pluginSpec0.findKeditorView();
                    if(keditorView0 != null && keditorView0.isReadOnly()) {
                        return L.INSTANCE;
                    }
                    if(pluginSpecRequest0 instanceof CreateItem) {
                        AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(pluginSpec0.createKeditorItems(pluginSpecRequest0.getFocusedPosition()), 0, false, false, 14, null);
                        KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
                    }
                    else if(pluginSpecRequest0 instanceof RunIconClick) {
                        pluginSpec0.runIconClick();
                    }
                    else {
                        pluginSpec0.onRequest(pluginSpecRequest0);
                    }
                    l0 = L.INSTANCE;
                }
                if(l0 == null) {
                    for(Object object0: PluginSpecs.this.getPlugins()) {
                        KeditorView keditorView1 = ((PluginSpec)object0).findKeditorView();
                        if(keditorView1 != null && keditorView1.isReadOnly()) {
                            return L.INSTANCE;
                        }
                        ((PluginSpec)object0).onRequest(pluginSpecRequest0);
                    }
                }
                return L.INSTANCE;
            }

            @Override  // kotlinx.coroutines.flow.i
            public Object emit(Object object0, d d0) {
                return this.emit(((PluginSpecRequest)object0), d0);
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001A\u00020\u00042\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/h;", "Lkotlinx/coroutines/flow/i;", "collector", "Lkotlin/L;", "collect", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/d;)Ljava/lang/Object;", "com/kakao/keditor/util/eventbus/KeEvent$subscribe$$inlined$filter$1", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1 implements h {
            final h $this_unsafeTransform$inlined;

            public com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1(h h0) {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1.2 pluginSpecs$startFlow$$inlined$subscribe$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1.2.1 pluginSpecs$startFlow$$inlined$subscribe$1$2$10;
                        if(d0 instanceof com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1.2.1) {
                            pluginSpecs$startFlow$$inlined$subscribe$1$2$10 = (com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1.2.1)d0;
                            int v = pluginSpecs$startFlow$$inlined$subscribe$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                pluginSpecs$startFlow$$inlined$subscribe$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1.2.this = pluginSpecs$startFlow$$inlined$subscribe$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                pluginSpecs$startFlow$$inlined$subscribe$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            pluginSpecs$startFlow$$inlined$subscribe$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                Object L$1;
                                int label;
                                Object result;

                                {
                                    com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1.2.this = pluginSpecs$startFlow$$inlined$subscribe$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.keditor.plugin.pluginspec.PluginSpecs.startFlow..inlined.subscribe.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = pluginSpecs$startFlow$$inlined$subscribe$1$2$10.result;
                        Object object2 = a.getCOROUTINE_SUSPENDED();
                        switch(pluginSpecs$startFlow$$inlined$subscribe$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                i i0 = this.$this_unsafeFlow;
                                if(object0 instanceof PluginSpecRequest) {
                                    pluginSpecs$startFlow$$inlined$subscribe$1$2$10.label = 1;
                                    if(i0.emit(object0, pluginSpecs$startFlow$$inlined$subscribe$1$2$10) == object2) {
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
                Object object0 = this.$this_unsafeTransform$inlined.collect(pluginSpecs$startFlow$$inlined$subscribe$1$20, d0);
                return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }

    }
}

