package com.kakao.keditor.plugin;

import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.event.Event;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.request.PluginRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000E\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001A\u00020\u00112\u0006\u0010\u0015\u001A\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001A\u0010\u0005\u001A\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001A\u0004\b\u0019\u0010\u001AR\u001A\u0010\u0007\u001A\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001B\u001A\u0004\b\u001C\u0010\u001DR\u001C\u0010!\u001A\u00020\u00048&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u001E\u0010\u001A\"\u0004\b\u001F\u0010 ¨\u0006\""}, d2 = {"Lcom/kakao/keditor/plugin/KeditorPlugin;", "Lcom/kakao/keditor/KeditorItem;", "T", "Lcom/kakao/keditor/plugin/Plugin;", "", "editorId", "Lcom/kakao/keditor/event/EventFlow;", "flow", "<init>", "(ILcom/kakao/keditor/event/EventFlow;)V", "Lcom/kakao/keditor/event/Event;", "event", "Lkotlin/L;", "post", "(Lcom/kakao/keditor/event/Event;)V", "", "type", "", "typeOf", "(Ljava/lang/String;)Z", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "isSupport", "(Lcom/kakao/keditor/cdm/CDM$Item;)Z", "I", "getEditorId", "()I", "Lcom/kakao/keditor/event/EventFlow;", "getFlow", "()Lcom/kakao/keditor/event/EventFlow;", "getLayout", "setLayout", "(I)V", "layout", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class KeditorPlugin implements Plugin {
    private final int editorId;
    private final EventFlow flow;

    public KeditorPlugin(int v, EventFlow eventFlow0) {
        A.checkNotNullParameter(eventFlow0, "flow");
        super();
        this.editorId = v;
        this.flow = eventFlow0;
    }

    public int getEditorId() {
        return this.editorId;
    }

    @Override  // com.kakao.keditor.plugin.Plugin
    public EventFlow getFlow() {
        return this.flow;
    }

    public abstract int getLayout();

    @Override  // com.kakao.keditor.plugin.ModelConverter
    public boolean isSupport(Item cDM$Item0) {
        A.checkNotNullParameter(cDM$Item0, "item");
        return true;
    }

    @Override  // com.kakao.keditor.plugin.Plugin
    public void onItemDeleted() {
    }

    @Override  // com.kakao.keditor.plugin.Plugin
    public void onPluginRequest(PluginRequest pluginRequest0) {
        DefaultImpls.onPluginRequest(this, pluginRequest0);
    }

    public final void post(Event event0) {
        A.checkNotNullParameter(event0, "event");
        this.getFlow().post(event0);
    }

    public abstract void setLayout(int arg1);

    @Override  // com.kakao.keditor.plugin.Plugin
    public boolean typeOf(String s) {
        A.checkNotNullParameter(s, "type");
        return A.areEqual(s, KeditorPluginKt.type(this.getClass()));
    }
}

