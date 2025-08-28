package com.kakao.tv.ad.util;

import U7.l;
import U7.p;
import com.kakao.tv.ad.model.AdBreak;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\u001A1\u0010\u0006\u001A\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001A[\u0010\u0010\u001A\u00020\u0005*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00012\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\t2\u0012\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u00022\u001C\b\u0002\u0010\u000F\u001A\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000E¢\u0006\u0004\b\u0010\u0010\u0011\u001A\'\u0010\u0014\u001A\u00020\f2\u0006\u0010\u0012\u001A\u00020\f2\u0006\u0010\u0013\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001A\u0013\u0010\u0017\u001A\u00020\u0016*\u0004\u0018\u00010\f¢\u0006\u0004\b\u0017\u0010\u0018\u001A\u0013\u0010\u0019\u001A\u00020\t*\u0004\u0018\u00010\f¢\u0006\u0004\b\u0019\u0010\u001A\u001A\u0011\u0010\u001B\u001A\u00020\f*\u00020\u0016¢\u0006\u0004\b\u001B\u0010\u001C\u001A\u001B\u0010\u001E\u001A\u00020\f*\u00020\u00162\b\b\u0002\u0010\u001D\u001A\u00020\f¢\u0006\u0004\b\u001E\u0010\u001F¨\u0006 "}, d2 = {"E", "", "Lkotlin/Function1;", "", "isMatchConsumer", "Lkotlin/L;", "removeIfMatch", "(Ljava/util/List;LU7/l;)V", "Lcom/kakao/tv/ad/model/AdBreak;", "", "target", "offset", "", "left", "Lkotlin/Function2;", "right", "closest", "(Ljava/util/List;IILU7/l;LU7/p;)V", "value1", "value2", "getClosest", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "", "toMillis", "(Ljava/lang/String;)J", "toSeconds", "(Ljava/lang/String;)I", "toTimeFormat", "(J)Ljava/lang/String;", "format", "toDateFormat", "(JLjava/lang/String;)Ljava/lang/String;", "kakaotv-ad-release"}, k = 2, mv = {1, 4, 1})
public final class KotlinUtilsKt {
    public static final void closest(List list0, int v, int v1, l l0, p p0) {
        A.checkNotNullParameter(l0, "left");
        if(list0 != null) {
            int v2 = list0.size();
            if(v2 > 0) {
                if(v <= KotlinUtilsKt.toSeconds(((AdBreak)list0.get(0)).getTimeOffset())) {
                    int v3 = KotlinUtilsKt.toSeconds(((AdBreak)list0.get(0)).getTimeOffset()) - v;
                    if(v3 < 0 || v1 < v3) {
                        goto label_10;
                    }
                    else if(p0 == null || ((L)p0.invoke(((AdBreak)list0.get(0)).getTimeOffset(), v3)) == null) {
                        L l1 = (L)l0.invoke(((AdBreak)list0.get(0)).getTimeOffset());
                    }
                }
                else {
                label_10:
                    int v4 = v2 - 1;
                    if(v >= KotlinUtilsKt.toSeconds(((AdBreak)list0.get(v4)).getTimeOffset())) {
                        l0.invoke(((AdBreak)list0.get(v4)).getTimeOffset());
                        return;
                    }
                    int v5 = 0;
                    while(v5 < v2) {
                        int v6 = (v5 + v2) / 2;
                        if(KotlinUtilsKt.toSeconds(((AdBreak)list0.get(v6)).getTimeOffset()) == v) {
                            if(p0 != null && ((L)p0.invoke(((AdBreak)list0.get(v6)).getTimeOffset(), 0)) != null) {
                                break;
                            }
                            L l2 = (L)l0.invoke(((AdBreak)list0.get(v6)).getTimeOffset());
                            return;
                        }
                        if(v < KotlinUtilsKt.toSeconds(((AdBreak)list0.get(v6)).getTimeOffset())) {
                            if(v6 > 0 && v > KotlinUtilsKt.toSeconds(((AdBreak)list0.get(v6 - 1)).getTimeOffset())) {
                                String s = KotlinUtilsKt.getClosest(((AdBreak)list0.get(v6 - 1)).getTimeOffset(), ((AdBreak)list0.get(v6)).getTimeOffset(), v);
                                int v7 = KotlinUtilsKt.toSeconds(s) - v;
                                if(v7 >= 0 && v1 >= v7) {
                                    if(p0 != null && ((L)p0.invoke(s, v7)) != null) {
                                        break;
                                    }
                                    L l3 = (L)l0.invoke(((AdBreak)list0.get(v6 - 1)).getTimeOffset());
                                    return;
                                }
                                l0.invoke(((AdBreak)list0.get(v6 - 1)).getTimeOffset());
                                return;
                            }
                            v2 = v6;
                        }
                        else {
                            if(v6 < v4 && v < KotlinUtilsKt.toSeconds(((AdBreak)list0.get(v6 + 1)).getTimeOffset())) {
                                String s1 = KotlinUtilsKt.getClosest(((AdBreak)list0.get(v6)).getTimeOffset(), ((AdBreak)list0.get(v6 + 1)).getTimeOffset(), v);
                                int v8 = KotlinUtilsKt.toSeconds(s1) - v;
                                if(v8 >= 0 && v1 >= v8) {
                                    if(p0 != null && ((L)p0.invoke(s1, v8)) != null) {
                                        break;
                                    }
                                    L l4 = (L)l0.invoke(((AdBreak)list0.get(v6)).getTimeOffset());
                                    return;
                                }
                                l0.invoke(((AdBreak)list0.get(v6)).getTimeOffset());
                                return;
                            }
                            v5 = v6 + 1;
                        }
                    }
                }
            }
        }
    }

    public static void closest$default(List list0, int v, int v1, l l0, p p0, int v2, Object object0) {
        if((v2 & 8) != 0) {
            p0 = null;
        }
        KotlinUtilsKt.closest(list0, v, v1, l0, p0);
    }

    private static final String getClosest(String s, String s1, int v) {
        return v - KotlinUtilsKt.toSeconds(s) < KotlinUtilsKt.toSeconds(s1) - v ? s : s1;
    }

    public static final void removeIfMatch(List list0, l l0) {
        A.checkNotNullParameter(list0, "$this$removeIfMatch");
        A.checkNotNullParameter(l0, "isMatchConsumer");
        int v = list0.size() - 1;
        int v1 = 0;
        while(v1 <= v && v >= 0) {
            if(((Boolean)l0.invoke(list0.get(v1))).booleanValue()) {
                list0.remove(v1);
                --v;
            }
            else {
                ++v1;
            }
        }
    }

    public static final String toDateFormat(long v, String s) {
        A.checkNotNullParameter(s, "format");
        Date date0 = new Date(v);
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat(s, Locale.US);
        simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("UTC"));
        String s1 = simpleDateFormat0.format(date0);
        A.checkNotNullExpressionValue(s1, "formatter.format(date)");
        return s1;
    }

    public static String toDateFormat$default(long v, String s, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = "HH:mm:ss.SSS";
        }
        return KotlinUtilsKt.toDateFormat(v, s);
    }

    public static final long toMillis(String s) {
        if(s != null) {
            SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("HH:mm:ss", Locale.US);
            simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("UTC"));
            try {
                Date date0 = simpleDateFormat0.parse(s);
                return date0 == null ? 0L : date0.getTime();
            }
            catch(ParseException unused_ex) {
            }
        }
        return 0L;
    }

    public static final int toSeconds(String s) {
        return (int)(KotlinUtilsKt.toMillis(s) / 1000L);
    }

    public static final String toTimeFormat(long v) {
        Date date0 = new Date(v);
        SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("HH:mm:ss", Locale.US);
        simpleDateFormat0.setTimeZone(TimeZone.getTimeZone("UTC"));
        String s = simpleDateFormat0.format(date0);
        A.checkNotNullExpressionValue(s, "formatter.format(date)");
        return s;
    }
}

