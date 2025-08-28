package com.kakao.keditor.plugin;

import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.request.PluginRequest;
import com.kakao.keditor.request.RenderingRequestHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\f\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001A\u00020\u000B2\u0006\u0010\u000F\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001A\u00020\u00128&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/kakao/keditor/plugin/Plugin;", "Lcom/kakao/keditor/KeditorItem;", "T", "Lcom/kakao/keditor/plugin/ModelConverter;", "Lcom/kakao/keditor/plugin/ItemViewHandler;", "Lcom/kakao/keditor/request/RenderingRequestHandler;", "", "type", "", "typeOf", "(Ljava/lang/String;)Z", "Lkotlin/L;", "onItemDeleted", "()V", "Lcom/kakao/keditor/request/PluginRequest;", "request", "onPluginRequest", "(Lcom/kakao/keditor/request/PluginRequest;)V", "Lcom/kakao/keditor/event/EventFlow;", "getFlow", "()Lcom/kakao/keditor/event/EventFlow;", "flow", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface Plugin extends ItemViewHandler, ModelConverter, RenderingRequestHandler {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void onItemDeleted(Plugin plugin0) {
        }

        public static void onPluginRequest(Plugin plugin0, PluginRequest pluginRequest0) {
            A.checkNotNullParameter(pluginRequest0, "request");
        }
    }

    EventFlow getFlow();

    void onItemDeleted();

    void onPluginRequest(PluginRequest arg1);

    boolean typeOf(String arg1);
}

