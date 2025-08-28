package com.kakao.keditor.plugin.pluginspec;

import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001D\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u000B\u0010\fJ\u001D\u0010\u000E\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u000E\u0010\u000FR(\u0010\u0013\u001A\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00108\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/PluginSpecRequester;", "", "<init>", "()V", "", "editorId", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpecs;", "pluginSpecs", "Lkotlin/L;", "registerPlugins", "(ILcom/kakao/keditor/plugin/pluginspec/PluginSpecs;)V", "unregisterPlugins", "(I)V", "Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;", "request", "(Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;I)V", "", "", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "requestHandlers", "Ljava/util/Map;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PluginSpecRequester {
    public static final PluginSpecRequester INSTANCE;
    private static Map requestHandlers;

    static {
        PluginSpecRequester.INSTANCE = new PluginSpecRequester();
        PluginSpecRequester.requestHandlers = new LinkedHashMap();
    }

    private PluginSpecRequester() {
        super();
    }

    public final void registerPlugins(int v, PluginSpecs pluginSpecs0) {
        A.checkNotNullParameter(pluginSpecs0, "pluginSpecs");
        if(!PluginSpecRequester.requestHandlers.containsKey(v)) {
            PluginSpecRequester.requestHandlers.put(v, new ArrayList());
        }
        List list0 = (List)PluginSpecRequester.requestHandlers.get(v);
        if(list0 != null) {
            list0.addAll(pluginSpecs0.getPlugins());
        }
    }

    public final void request(PluginSpecRequest pluginSpecRequest0, int v) {
        A.checkNotNullParameter(pluginSpecRequest0, "request");
        List list0 = (List)PluginSpecRequester.requestHandlers.get(v);
        if(list0 != null) {
            Object object0 = null;
            for(Object object1: list0) {
                if(((PluginSpec)object1).typeOf(pluginSpecRequest0.getRequestType())) {
                    object0 = object1;
                    break;
                }
            }
            if(((PluginSpec)object0) != null) {
                ((PluginSpec)object0).onRequest(pluginSpecRequest0);
            }
        }
    }

    public final void unregisterPlugins(int v) {
        PluginSpecRequester.requestHandlers.remove(v);
    }
}

