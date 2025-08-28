package com.kakao.keditor.plugin.attrs.item;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001B\u0010\b\u001A\u00020\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006R\u0016\u0010\u000B\u001A\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001A\u0004\b\t\u0010\nR\u001C\u0010\u0011\u001A\u00020\f8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/item/Uploadable;", "", "", "src", "Lkotlin/L;", "uploadSucceed", "(Ljava/lang/String;)V", "reason", "uploadFailed", "getPath", "()Ljava/lang/String;", "path", "Lcom/kakao/keditor/plugin/attrs/item/Location;", "getLocation", "()Lcom/kakao/keditor/plugin/attrs/item/Location;", "setLocation", "(Lcom/kakao/keditor/plugin/attrs/item/Location;)V", "location", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface Uploadable {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void uploadFailed(Uploadable uploadable0, String s) {
            uploadable0.setLocation(Location.FAILED);
        }

        public static void uploadFailed$default(Uploadable uploadable0, String s, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadFailed");
            }
            if((v & 1) != 0) {
                s = null;
            }
            uploadable0.uploadFailed(s);
        }

        public static void uploadSucceed(Uploadable uploadable0, String s) {
            A.checkNotNullParameter(s, "src");
            uploadable0.setLocation(Location.UPLOADED);
        }
    }

    Location getLocation();

    String getPath();

    void setLocation(Location arg1);

    void uploadFailed(String arg1);

    void uploadSucceed(String arg1);
}

