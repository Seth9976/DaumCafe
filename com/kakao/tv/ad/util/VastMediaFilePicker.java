package com.kakao.tv.ad.util;

import com.kakao.tv.ad.model.VastMediaFile;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000E2\u00020\u0001:\u0002\r\u000EB\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0007\u001A\u0004\u0018\u00010\b2\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0\nJ\u0016\u0010\u000B\u001A\u0004\u0018\u00010\f2\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0\nR\u000E\u0010\u0006\u001A\u00020\u0003X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0004\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/ad/util/VastMediaFilePicker;", "", "deviceWidth", "", "deviceHeight", "(II)V", "deviceArea", "pickMediaFile", "Lcom/kakao/tv/ad/model/VastMediaFile;", "mediaFileList", "", "pickMediaFileUrl", "", "AreaComparator", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class VastMediaFilePicker {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/kakao/tv/ad/util/VastMediaFilePicker$AreaComparator;", "Ljava/util/Comparator;", "Lcom/kakao/tv/ad/model/VastMediaFile;", "(Lcom/kakao/tv/ad/util/VastMediaFilePicker;)V", "compare", "", "file1", "file2", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    final class AreaComparator implements Comparator {
        public AreaComparator(VastMediaFilePicker vastMediaFilePicker0) {
            VastMediaFilePicker.this = vastMediaFilePicker0;
            super();
        }

        public int compare(VastMediaFile vastMediaFile0, VastMediaFile vastMediaFile1) {
            A.checkNotNullParameter(vastMediaFile0, "file1");
            A.checkNotNullParameter(vastMediaFile1, "file2");
            int v = Math.abs(vastMediaFile0.getHeight() * vastMediaFile0.getWidth() - VastMediaFilePicker.this.deviceArea);
            int v1 = Math.abs(vastMediaFile1.getHeight() * vastMediaFile1.getWidth() - VastMediaFilePicker.this.deviceArea);
            if(v < v1) {
                return -1;
            }
            return v <= v1 ? vastMediaFile0.getBitrate() - vastMediaFile1.getBitrate() : 1;
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.compare(((VastMediaFile)object0), ((VastMediaFile)object1));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/util/VastMediaFilePicker$Companion;", "", "()V", "TAG", "", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String TAG = "VastMediaFilePicker";
    private int deviceArea;
    private final int deviceHeight;
    private final int deviceWidth;

    static {
        VastMediaFilePicker.Companion = new Companion(null);
    }

    public VastMediaFilePicker(int v, int v1) {
        super();
        this.deviceWidth = v;
        this.deviceHeight = v1;
        this.deviceArea = v * v1;
    }

    public static final void access$setDeviceArea$p(VastMediaFilePicker vastMediaFilePicker0, int v) {
        vastMediaFilePicker0.deviceArea = v;
    }

    public final VastMediaFile pickMediaFile(List list0) {
        A.checkNotNullParameter(list0, "mediaFileList");
        Iterator iterator0 = list0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            String s = ((VastMediaFile)object0).getUrl();
            if(s == null || s.length() == 0) {
                iterator0.remove();
            }
        }
        switch(list0.size()) {
            case 0: {
                return null;
            }
            case 1: {
                return (VastMediaFile)list0.get(0);
            }
            default: {
                Collections.sort(list0, new AreaComparator(this));
                return (VastMediaFile)list0.get(0);
            }
        }
    }

    public final String pickMediaFileUrl(List list0) {
        A.checkNotNullParameter(list0, "mediaFileList");
        VastMediaFile vastMediaFile0 = this.pickMediaFile(list0);
        return vastMediaFile0 == null ? null : vastMediaFile0.getUrl();
    }
}

