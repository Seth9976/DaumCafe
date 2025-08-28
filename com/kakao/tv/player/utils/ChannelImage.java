package com.kakao.tv.player.utils;

import com.kakao.tv.player.R.drawable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001A\u0004\u0018\u00010\u0007J\r\u0010\n\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000BR\u0016\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000E¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0005X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/kakao/tv/player/utils/ChannelImage;", "", "()V", "channelDefaultImages", "", "", "channelNoImages", "", "index", "getChannelNoImage", "getDefaultChannelImage", "()Ljava/lang/Integer;", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ChannelImage {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001B\u0010\t\u001A\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001A\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/kakao/tv/player/utils/ChannelImage$Companion;", "", "<init>", "()V", "Lcom/kakao/tv/player/utils/ChannelImage;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/tv/player/utils/ChannelImage;", "instance", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final ChannelImage getInstance() {
            return (ChannelImage)ChannelImage.instance$delegate.getValue();
        }
    }

    public static final Companion Companion;
    private List channelDefaultImages;
    private List channelNoImages;
    private int index;
    private static final l instance$delegate;

    static {
        ChannelImage.Companion = new Companion(null);
        ChannelImage.instance$delegate = n.lazy(ChannelImage.Companion.instance.2.INSTANCE);
    }

    private ChannelImage() {
        super();
        ArrayList arrayList0 = new ArrayList(3);
        this.channelDefaultImages = arrayList0;
        arrayList0.add(drawable.ktv_channel_1);
        List list0 = this.channelDefaultImages;
        if(list0 != null) {
            list0.add(drawable.ktv_channel_2);
        }
        List list1 = this.channelDefaultImages;
        if(list1 != null) {
            list1.add(drawable.ktv_channel_3);
        }
        List list2 = this.channelDefaultImages;
        if(list2 != null) {
            Collections.shuffle(list2, new Random(System.currentTimeMillis()));
        }
        ArrayList arrayList1 = new ArrayList(6);
        this.channelNoImages = arrayList1;
        arrayList1.add("img_profile01.png");
        List list3 = this.channelNoImages;
        if(list3 != null) {
            list3.add("img_profile02.png");
        }
        List list4 = this.channelNoImages;
        if(list4 != null) {
            list4.add("img_profile03.png");
        }
        List list5 = this.channelNoImages;
        if(list5 != null) {
            list5.add("img_profile04.png");
        }
        List list6 = this.channelNoImages;
        if(list6 != null) {
            list6.add("img_profile05.png");
        }
        List list7 = this.channelNoImages;
        if(list7 != null) {
            list7.add("img_profile06.png");
        }
    }

    public ChannelImage(s s0) {
        this();
    }

    public final String getChannelNoImage() {
        if(this.channelNoImages != null && this.index == this.channelNoImages.size()) {
            this.index = 0;
        }
        List list0 = this.channelNoImages;
        if(list0 != null) {
            int v = this.index;
            this.index = v + 1;
            return (String)list0.get(v);
        }
        return null;
    }

    public final Integer getDefaultChannelImage() {
        if(this.channelDefaultImages != null && this.index == this.channelDefaultImages.size()) {
            this.index = 0;
        }
        List list0 = this.channelDefaultImages;
        if(list0 != null) {
            int v = this.index;
            this.index = v + 1;
            return (Integer)list0.get(v);
        }
        return null;
    }
}

