package com.kakao.keditor.plugin.attrs.item;

import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001A\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\f\u001A\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/item/RepresentativeImageProvider;", "", "", "representativeImageSrc", "", "hasImage", "(Ljava/lang/String;)Z", "", "getImageSrcList", "()Ljava/util/List;", "getRepresentativeImage", "()Ljava/lang/String;", "containsRepresentativeImage", "()Z", "representativeImage", "Lkotlin/L;", "setRepresentativeImage", "(Ljava/lang/String;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface RepresentativeImageProvider {
    boolean containsRepresentativeImage();

    List getImageSrcList();

    String getRepresentativeImage();

    boolean hasImage(String arg1);

    void setRepresentativeImage(String arg1);
}

