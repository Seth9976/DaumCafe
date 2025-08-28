package com.kakao.kandinsky.core.filter.info;

import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.core.kdphoto.FilterAdjustment;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.t;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/filter/info/FilterInfo;", "", "()V", "list", "", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "getList", "()Ljava/util/List;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FilterInfo {
    public static final FilterInfo INSTANCE;
    private static final List list;

    static {
        FilterInfo.INSTANCE = new FilterInfo();
        FilterInfo.list = h0.listOf(new Filter[]{Filter.Companion.getDefault(), new Filter("부드러운", "soft", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "aq02.png")), "1", "lookup512"))), new Filter("깨끗한", "clean", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "aq05.png")), "1", "lookup512"))), new Filter("그겨울", "winter", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "aq04.png")), "1", "lookup512"))), new Filter("따스한", "warm", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "so11.png")), "1", "lookup512"))), new Filter("빛나는", "shine", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "cl02.png")), "1", "lookup512"))), new Filter("달빛", "moonlight", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "cl01.png")), "1", "lookup512"))), new Filter("샴페인", "champagne", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "aq01.png")), "1", "lookup512"))), new Filter("선명", "clear", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "re01.png")), "1", "lookup512"))), new Filter("단아함", "monotonousness", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "cl09.png")), "1", "lookup512"))), new Filter("일상", "dailylife", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "aq07.png")), "1", "lookup512"))), new Filter("아련한", "dimly", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "re08.png")), "1", "lookup512"))), new Filter("달콤", "sweet", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "so01.png")), "1", "lookup512"))), new Filter("그레이", "gray", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "bw04.png")), "1", "lookup512"))), new Filter("우아한", "elegant", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "cl10.png")), "1", "lookup512"))), new Filter("따뜻함", "warmth", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "so02.png")), "1", "lookup512"))), new Filter("화사", "brightcolors", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "aq10.png")), "1", "lookup512"))), new Filter("솜사탕", "cottoncandy", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "aq09.png")), "1", "lookup512"))), new Filter("회상", "recollection", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "bw02.png")), "1", "lookup512"))), new Filter("필름", "film", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "cl07.png")), "1", "lookup512"))), new Filter("가을날", "autumn", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "re03.png")), "1", "lookup512"))), new Filter("로맨틱", "romantic", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "re05.png")), "1", "lookup512"))), new Filter("늦은 오후", "lateafternoon", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "so04.png")), "1", "lookup512"))), new Filter("빛바랜", "faded", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "so05.png")), "1", "lookup512"))), new Filter("안개", "mist", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "bw09.png")), "1", "lookup512"))), new Filter("블루베리", "blueberry", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "po09.png")), "1", "lookup512"))), new Filter("옐로우", "yellow", f0.listOf(new FilterAdjustment(F0.mapOf(t.to("lookup", "po10.png")), "1", "lookup512")))});
    }

    private FilterInfo() {
        super();
    }

    public final List getList() {
        return FilterInfo.list;
    }
}

