package com.kakao.keditor.plugin.itemspec;

import android.view.View;
import com.kakao.keditor.util.eventbus.ViewRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001A\u00020\u00062\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/RenderingRequestHandler;", "", "Landroid/view/View;", "itemView", "Lcom/kakao/keditor/util/eventbus/ViewRequest;", "request", "Lkotlin/L;", "onRenderingRequest", "(Landroid/view/View;Lcom/kakao/keditor/util/eventbus/ViewRequest;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface RenderingRequestHandler {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void onRenderingRequest(RenderingRequestHandler renderingRequestHandler0, View view0, ViewRequest viewRequest0) {
            A.checkNotNullParameter(viewRequest0, "request");
        }

        public static void onRenderingRequest$default(RenderingRequestHandler renderingRequestHandler0, View view0, ViewRequest viewRequest0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRenderingRequest");
            }
            if((v & 1) != 0) {
                view0 = null;
            }
            renderingRequestHandler0.onRenderingRequest(view0, viewRequest0);
        }
    }

    void onRenderingRequest(View arg1, ViewRequest arg2);
}

