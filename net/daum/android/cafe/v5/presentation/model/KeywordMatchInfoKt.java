package net.daum.android.cafe.v5.presentation.model;

import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.x0;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlin.text.Y;
import net.daum.android.cafe.util.l0;
import ud.c;

@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001Au\u0010\u0000\u001A\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u00052K\u0010\u0006\u001AG\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000B¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u000B¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u0002H\u00020\u0007\u001A\u0015\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"mapKeywordMatchInfo", "", "T", "Lnet/daum/android/cafe/v5/presentation/model/KeywordMatchInfo;", "keyword", "", "factory", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "item", "", "matchStartIndex", "keywordLength", "buildHighlightByKeywordMatchInfo", "Landroidx/compose/ui/text/AnnotatedString;", "info", "(Lnet/daum/android/cafe/v5/presentation/model/KeywordMatchInfo;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/AnnotatedString;", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class KeywordMatchInfoKt {
    public static final i buildHighlightByKeywordMatchInfo(KeywordMatchInfo keywordMatchInfo0, o o0, int v) {
        A.checkNotNullParameter(keywordMatchInfo0, "info");
        ((s)o0).startReplaceGroup(-688600542);
        e e0 = new e(0, 1, null);
        if(keywordMatchInfo0.getKeywordLength() <= 0) {
            ((s)o0).startReplaceGroup(0x438B0552);
            ((s)o0).endReplaceGroup();
            e0.append(keywordMatchInfo0.getName());
        }
        else {
            ((s)o0).startReplaceGroup(1133236790);
            if(keywordMatchInfo0.getMatchStartIndex() > 0) {
                String s = keywordMatchInfo0.getName().substring(0, keywordMatchInfo0.getMatchStartIndex());
                A.checkNotNullExpressionValue(s, "substring(...)");
                e0.append(s);
            }
            int v1 = keywordMatchInfo0.getMatchStartIndex();
            int v2 = Math.min(keywordMatchInfo0.getKeywordLength() + v1, keywordMatchInfo0.getName().length());
            int v3 = e0.pushStyle(new S(c.INSTANCE.getColors(((s)o0), 6).getTypeRed(((s)o0), 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0xFFFE, null));
            try {
                String s1 = keywordMatchInfo0.getName().substring(keywordMatchInfo0.getMatchStartIndex(), v2);
                A.checkNotNullExpressionValue(s1, "substring(...)");
                e0.append(s1);
            }
            catch(Throwable throwable0) {
                e0.pop(v3);
                throw throwable0;
            }
            e0.pop(v3);
            if(v2 <= T.getLastIndex(keywordMatchInfo0.getName())) {
                String s2 = keywordMatchInfo0.getName().substring(v2);
                A.checkNotNullExpressionValue(s2, "substring(...)");
                e0.append(s2);
            }
            ((s)o0).endReplaceGroup();
        }
        i i0 = e0.toAnnotatedString();
        ((s)o0).endReplaceGroup();
        return i0;
    }

    public static final List mapKeywordMatchInfo(List list0, String s, q q0) {
        Object object5;
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(s, "keyword");
        A.checkNotNullParameter(q0, "factory");
        List list1 = new ArrayList();
        for(Object object0: list0) {
            KeywordMatchInfo keywordMatchInfo0 = (KeywordMatchInfo)object0;
            int v = l0.getMatchStartIndex(keywordMatchInfo0.getName(), s);
            if(v >= 0) {
                int v1 = new Regex("\\s+").replace(s, "").length();
                Iterable iterable0 = Y.withIndex(keywordMatchInfo0.getName());
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: iterable0) {
                    if(((Character)((x0)object1).getValue()).charValue() == 0x20) {
                        arrayList0.add(object1);
                    }
                }
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
                for(Object object2: arrayList0) {
                    arrayList1.add(((x0)object2).getIndex());
                }
                for(Object object3: arrayList1) {
                    if(v >= ((Number)object3).intValue()) {
                        ++v;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for(Object object4: arrayList1) {
                    int v2 = ((Number)object4).intValue();
                    if(v2 > v && v2 <= v + v1) {
                        arrayList2.add(object4);
                    }
                }
                object5 = (KeywordMatchInfo)q0.invoke(keywordMatchInfo0, v, ((int)(arrayList2.size() + v1)));
            }
            else {
                object5 = null;
            }
            if(object5 != null) {
                list1.add(object5);
            }
        }
        return list1;
    }
}

