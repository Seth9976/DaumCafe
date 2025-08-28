package net.daum.android.cafe.v5.presentation.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.WriteSelectTableInfoModel;
import net.daum.android.cafe.v5.domain.model.WriteSelectTableItemInfoModel;
import net.daum.android.cafe.v5.domain.model.WriteSelectTableModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0010\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B[\u0012\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\b\u001A\u00020\t\u0012\b\b\u0002\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u000B\u0010\fJ\u0014\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001A\u00020\tR\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000ER\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000ER\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableItem;", "", "recommendTables", "", "Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableInfo;", "recentVisitTables", "favoriteTables", "createdTables", "title", "", "parsedContent", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getRecommendTables", "()Ljava/util/List;", "getRecentVisitTables", "getFavoriteTables", "getCreatedTables", "getTitle", "()Ljava/lang/String;", "getParsedContent", "allTables", "getSearchResultTables", "keyword", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteSelectTableItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\u0006\u0010\b\u001A\u00020\u0003¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/WriteSelectTableModel;", "Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableItem;", "<init>", "()V", "from", "model", "empty", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final WriteSelectTableItem empty() {
            return new WriteSelectTableItem(null, null, null, null, null, null, 0x3F, null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((WriteSelectTableModel)a0));
        }

        public WriteSelectTableItem from(WriteSelectTableModel writeSelectTableModel0) {
            List list5;
            List list3;
            List list1;
            Object object1;
            Object object0 = null;
            A.checkNotNullParameter(writeSelectTableModel0, "model");
            Iterator iterator0 = writeSelectTableModel0.getPlaces().iterator();
            while(true) {
                object1 = null;
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object2 = iterator0.next();
                if(A.areEqual(((WriteSelectTableItemInfoModel)object2).getType(), WriteSelectTableListType.Recommend.getKey())) {
                    object0 = object2;
                    break;
                }
            }
            if(((WriteSelectTableItemInfoModel)object0) == null) {
                list1 = h0.emptyList();
            }
            else {
                List list0 = ((WriteSelectTableItemInfoModel)object0).getTables();
                if(list0 == null) {
                    list1 = h0.emptyList();
                }
                else {
                    list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                    for(Object object3: list0) {
                        list1.add(WriteSelectTableInfo.Companion.from(((WriteSelectTableInfoModel)object3)));
                    }
                }
            }
            Object object4 = null;
            for(Object object5: writeSelectTableModel0.getPlaces()) {
                if(A.areEqual(((WriteSelectTableItemInfoModel)object5).getType(), WriteSelectTableListType.CreatedTables.getKey())) {
                    object4 = object5;
                    break;
                }
            }
            if(((WriteSelectTableItemInfoModel)object4) == null) {
                list3 = h0.emptyList();
            }
            else {
                List list2 = ((WriteSelectTableItemInfoModel)object4).getTables();
                if(list2 == null) {
                    list3 = h0.emptyList();
                }
                else {
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list2, 10));
                    for(Object object6: list2) {
                        arrayList0.add(WriteSelectTableInfo.Companion.from(((WriteSelectTableInfoModel)object6)));
                    }
                    list3 = arrayList0;
                }
            }
            Object object7 = null;
            for(Object object8: writeSelectTableModel0.getPlaces()) {
                if(A.areEqual(((WriteSelectTableItemInfoModel)object8).getType(), WriteSelectTableListType.RecentlyVisited.getKey())) {
                    object7 = object8;
                    break;
                }
            }
            if(((WriteSelectTableItemInfoModel)object7) == null) {
                list5 = h0.emptyList();
            }
            else {
                List list4 = ((WriteSelectTableItemInfoModel)object7).getTables();
                if(list4 == null) {
                    list5 = h0.emptyList();
                }
                else {
                    ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list4, 10));
                    for(Object object9: list4) {
                        arrayList1.add(WriteSelectTableInfo.Companion.from(((WriteSelectTableInfoModel)object9)));
                    }
                    list5 = arrayList1;
                }
            }
            for(Object object10: writeSelectTableModel0.getPlaces()) {
                if(A.areEqual(((WriteSelectTableItemInfoModel)object10).getType(), WriteSelectTableListType.Favorite.getKey())) {
                    object1 = object10;
                    break;
                }
                if(false) {
                    break;
                }
            }
            if(((WriteSelectTableItemInfoModel)object1) != null) {
                List list6 = ((WriteSelectTableItemInfoModel)object1).getTables();
                if(list6 != null) {
                    ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(list6, 10));
                    for(Object object11: list6) {
                        arrayList2.add(WriteSelectTableInfo.Companion.from(((WriteSelectTableInfoModel)object11)));
                    }
                    return new WriteSelectTableItem(list1, list5, arrayList2, list3, writeSelectTableModel0.getTitle(), writeSelectTableModel0.getParsedContent());
                }
            }
            return new WriteSelectTableItem(list1, list5, h0.emptyList(), list3, writeSelectTableModel0.getTitle(), writeSelectTableModel0.getParsedContent());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List allTables;
    private final List createdTables;
    private final List favoriteTables;
    private final String parsedContent;
    private final List recentVisitTables;
    private final List recommendTables;
    private final String title;

    static {
        WriteSelectTableItem.Companion = new Companion(null);
        WriteSelectTableItem.$stable = 8;
    }

    public WriteSelectTableItem() {
        this(null, null, null, null, null, null, 0x3F, null);
    }

    public WriteSelectTableItem(List list0, List list1, List list2, List list3, String s, String s1) {
        A.checkNotNullParameter(list0, "recommendTables");
        A.checkNotNullParameter(list1, "recentVisitTables");
        A.checkNotNullParameter(list2, "favoriteTables");
        A.checkNotNullParameter(list3, "createdTables");
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "parsedContent");
        super();
        this.recommendTables = list0;
        this.recentVisitTables = list1;
        this.favoriteTables = list2;
        this.createdTables = list3;
        this.title = s;
        this.parsedContent = s1;
        Iterable iterable0 = s0.plus(s0.plus(s0.plus(list0, list1), list2), list3);
        HashSet hashSet0 = new HashSet();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(hashSet0.add(((WriteSelectTableInfo)object0).getTableId())) {
                arrayList0.add(object0);
            }
        }
        this.allTables = arrayList0;
    }

    public WriteSelectTableItem(List list0, List list1, List list2, List list3, String s, String s1, int v, s s2) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 2) != 0) {
            list1 = h0.emptyList();
        }
        if((v & 4) != 0) {
            list2 = h0.emptyList();
        }
        if((v & 8) != 0) {
            list3 = h0.emptyList();
        }
        this(list0, list1, list2, list3, ((v & 16) == 0 ? s : ""), ((v & 0x20) == 0 ? s1 : ""));
    }

    public static WriteSelectTableInfo a(WriteSelectTableInfo writeSelectTableInfo0, int v, int v1) {
        return WriteSelectTableItem.getSearchResultTables$lambda$1(writeSelectTableInfo0, v, v1);
    }

    public final List getCreatedTables() {
        return this.createdTables;
    }

    public final List getFavoriteTables() {
        return this.favoriteTables;
    }

    public final String getParsedContent() {
        return this.parsedContent;
    }

    public final List getRecentVisitTables() {
        return this.recentVisitTables;
    }

    public final List getRecommendTables() {
        return this.recommendTables;
    }

    public final List getSearchResultTables(String s) {
        A.checkNotNullParameter(s, "keyword");
        Ca.a a0 = new Ca.a(19);
        return KeywordMatchInfoKt.mapKeywordMatchInfo(this.allTables, s, a0);
    }

    private static final WriteSelectTableInfo getSearchResultTables$lambda$1(WriteSelectTableInfo writeSelectTableInfo0, int v, int v1) {
        A.checkNotNullParameter(writeSelectTableInfo0, "item");
        return WriteSelectTableInfo.copy$default(writeSelectTableInfo0, 0L, null, null, null, 0, v, v1, 0x1F, null);
    }

    public final String getTitle() {
        return this.title;
    }
}

