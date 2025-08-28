package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.LabelItemModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.e;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostActivity;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B\u001B\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\r\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u001F\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeLabel;", "", "title", "", "action", "Lnet/daum/android/cafe/v5/presentation/model/OcafeLabel$ActionType;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeLabel$ActionType;)V", "getTitle", "()Ljava/lang/String;", "getAction", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeLabel$ActionType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "ActionType", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeLabel {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\tH&J\u000F\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¢\u0006\u0002\u0010\fJ\b\u0010\r\u001A\u00020\u000BH&j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeLabel$ActionType;", "", "<init>", "(Ljava/lang/String;I)V", "POPULAR_TABLE", "LATEST_POST", "click", "", "context", "Landroid/content/Context;", "icon", "", "()Ljava/lang/Integer;", "label", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static abstract class ActionType extends Enum {
        @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016J\b\u0010\u0006\u001A\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"net/daum/android/cafe/v5/presentation/model/OcafeLabel.ActionType.LATEST_POST", "Lnet/daum/android/cafe/v5/presentation/model/OcafeLabel$ActionType;", "click", "", "context", "Landroid/content/Context;", "label", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        static final class LATEST_POST extends ActionType {
            public LATEST_POST(String s, int v) {
                super(s, v, null);
            }

            @Override  // net.daum.android.cafe.v5.presentation.model.OcafeLabel$ActionType
            public void click(Context context0) {
                A.checkNotNullParameter(context0, "context");
                context0.startActivity(OcafeLatestPostActivity.Companion.newIntent(context0));
                t.click$default(Section.top, Page.table, Layer.recent_all_btn, null, null, null, 56, null);
            }

            @Override  // net.daum.android.cafe.v5.presentation.model.OcafeLabel$ActionType
            public int label() {
                return Z0.cafe_label_all_latest;
            }
        }

        @Metadata(d1 = {"\u0000\u001F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016J\b\u0010\u0006\u001A\u00020\u0007H\u0016J\r\u0010\b\u001A\u00020\u0007H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"net/daum/android/cafe/v5/presentation/model/OcafeLabel.ActionType.POPULAR_TABLE", "Lnet/daum/android/cafe/v5/presentation/model/OcafeLabel$ActionType;", "click", "", "context", "Landroid/content/Context;", "label", "", "icon", "()Ljava/lang/Integer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        static final class POPULAR_TABLE extends ActionType {
            public POPULAR_TABLE(String s, int v) {
                super(s, v, null);
            }

            @Override  // net.daum.android.cafe.v5.presentation.model.OcafeLabel$ActionType
            public void click(Context context0) {
                A.checkNotNullParameter(context0, "context");
                context0.startActivity(e.newIntent$default(OcafeTableExploreActivity.Companion, context0, null, 2, null));
                t.click$default(Section.top, Page.table, Layer.table_explore_btn, null, null, null, 56, null);
            }

            @Override  // net.daum.android.cafe.v5.presentation.model.OcafeLabel$ActionType
            public Integer icon() {
                return S0.ic_18_table_line;
            }

            @Override  // net.daum.android.cafe.v5.presentation.model.OcafeLabel$ActionType
            public int label() {
                return Z0.cafe_label_table_explore;
            }
        }

        private static final a $ENTRIES;
        private static final ActionType[] $VALUES;
        public static final enum ActionType LATEST_POST;
        public static final enum ActionType POPULAR_TABLE;

        private static final ActionType[] $values() [...] // Inlined contents

        static {
            ActionType.POPULAR_TABLE = new POPULAR_TABLE("POPULAR_TABLE", 0);
            ActionType.LATEST_POST = new LATEST_POST("LATEST_POST", 1);
            ActionType[] arr_ocafeLabel$ActionType = {ActionType.POPULAR_TABLE, ActionType.LATEST_POST};
            ActionType.$VALUES = arr_ocafeLabel$ActionType;
            A.checkNotNullParameter(arr_ocafeLabel$ActionType, "entries");
            ActionType.$ENTRIES = new EnumEntriesList(arr_ocafeLabel$ActionType);
        }

        private ActionType(String s, int v) {
            super(s, v);
        }

        public ActionType(String s, int v, s s1) {
            this(s, v);
        }

        public abstract void click(Context arg1);

        public static a getEntries() {
            return ActionType.$ENTRIES;
        }

        public Integer icon() {
            return null;
        }

        public abstract int label();

        public static ActionType valueOf(String s) {
            return (ActionType)Enum.valueOf(ActionType.class, s);
        }

        public static ActionType[] values() {
            return (ActionType[])ActionType.$VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeLabel$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$LabelItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeLabel;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements net.daum.android.cafe.v5.presentation.base.a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((LabelItemModel)a0));
        }

        public OcafeLabel from(LabelItemModel ocafeMainHomeItemModel$LabelItemModel0) {
            A.checkNotNullParameter(ocafeMainHomeItemModel$LabelItemModel0, "model");
            String s = ocafeMainHomeItemModel$LabelItemModel0.getName();
            ActionType[] arr_ocafeLabel$ActionType = ActionType.values();
            for(int v = 0; v < arr_ocafeLabel$ActionType.length; ++v) {
                ActionType ocafeLabel$ActionType0 = arr_ocafeLabel$ActionType[v];
                if(A.areEqual(ocafeLabel$ActionType0.name(), ocafeMainHomeItemModel$LabelItemModel0.getDataType())) {
                    return new OcafeLabel(s, ocafeLabel$ActionType0);
                }
            }
            return new OcafeLabel(s, null);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final ActionType action;
    private final String title;

    static {
        OcafeLabel.Companion = new Companion(null);
    }

    public OcafeLabel(String s, ActionType ocafeLabel$ActionType0) {
        A.checkNotNullParameter(s, "title");
        super();
        this.title = s;
        this.action = ocafeLabel$ActionType0;
    }

    public OcafeLabel(String s, ActionType ocafeLabel$ActionType0, int v, s s1) {
        if((v & 2) != 0) {
            ocafeLabel$ActionType0 = null;
        }
        this(s, ocafeLabel$ActionType0);
    }

    public final String component1() {
        return this.title;
    }

    public final ActionType component2() {
        return this.action;
    }

    public final OcafeLabel copy(String s, ActionType ocafeLabel$ActionType0) {
        A.checkNotNullParameter(s, "title");
        return new OcafeLabel(s, ocafeLabel$ActionType0);
    }

    public static OcafeLabel copy$default(OcafeLabel ocafeLabel0, String s, ActionType ocafeLabel$ActionType0, int v, Object object0) {
        if((v & 1) != 0) {
            s = ocafeLabel0.title;
        }
        if((v & 2) != 0) {
            ocafeLabel$ActionType0 = ocafeLabel0.action;
        }
        return ocafeLabel0.copy(s, ocafeLabel$ActionType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeLabel)) {
            return false;
        }
        return A.areEqual(this.title, ((OcafeLabel)object0).title) ? this.action == ((OcafeLabel)object0).action : false;
    }

    public final ActionType getAction() {
        return this.action;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        int v = this.title.hashCode();
        return this.action == null ? v * 0x1F : v * 0x1F + this.action.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeLabel(title=" + this.title + ", action=" + this.action + ")";
    }
}

