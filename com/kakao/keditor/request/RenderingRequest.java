package com.kakao.keditor.request;

import X7.c;
import X7.g;
import androidx.compose.ui.contentcapture.a;
import com.kakao.keditor.KeditorItem;
import kotlin.Metadata;
import kotlin.reflect.z;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\f\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00048V@VX\u0096\u008E\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR$\u0010\u000E\u001A\u0004\u0018\u00010\r8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/keditor/request/RenderingRequest;", "Lcom/kakao/keditor/request/FocusedRequest;", "<init>", "()V", "", "<set-?>", "focusedPosition$delegate", "LX7/g;", "getFocusedPosition", "()I", "setFocusedPosition", "(I)V", "focusedPosition", "Lcom/kakao/keditor/KeditorItem;", "focusedItem", "Lcom/kakao/keditor/KeditorItem;", "getFocusedItem", "()Lcom/kakao/keditor/KeditorItem;", "setFocusedItem", "(Lcom/kakao/keditor/KeditorItem;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class RenderingRequest implements FocusedRequest {
    static final z[] $$delegatedProperties;
    private KeditorItem focusedItem;
    private final g focusedPosition$delegate;

    static {
        RenderingRequest.$$delegatedProperties = new z[]{a.z(RenderingRequest.class, "focusedPosition", "getFocusedPosition()I", 0)};
    }

    public RenderingRequest() {
        super();
        this.focusedPosition$delegate = c.INSTANCE.notNull();
    }

    @Override  // com.kakao.keditor.request.FocusedRequest
    public KeditorItem getFocusedItem() {
        return this.focusedItem;
    }

    @Override  // com.kakao.keditor.request.FocusedRequest
    public int getFocusedPosition() {
        return ((Number)this.focusedPosition$delegate.getValue(this, RenderingRequest.$$delegatedProperties[0])).intValue();
    }

    @Override  // com.kakao.keditor.request.FocusedRequest
    public void setFocusedItem(KeditorItem keditorItem0) {
        this.focusedItem = keditorItem0;
    }

    @Override  // com.kakao.keditor.request.FocusedRequest
    public void setFocusedPosition(int v) {
        this.focusedPosition$delegate.setValue(this, RenderingRequest.$$delegatedProperties[0], v);
    }
}

