package com.kakao.keditor.plugin.attrs;

import android.os.Build.VERSION;
import android.widget.TextView;
import com.kakao.keditor.plugin.itemspec.EnumList;
import java.io.Serializable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0005\u001A\u0019\u001B\u001C\u001DB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000B\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000EJ\r\u0010\u0010\u001A\u00020\u000F¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0013\u001A\u00020\u0012H\u0086\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001A\u00020\u00002\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0001\u0004\u001E\u001F !¨\u0006\""}, d2 = {"Lcom/kakao/keditor/plugin/attrs/Alignment;", "Lcom/kakao/keditor/plugin/attrs/ToStyle;", "Ljava/io/Serializable;", "<init>", "()V", "Lcom/kakao/keditor/plugin/attrs/Style;", "toStyle", "()Lcom/kakao/keditor/plugin/attrs/Style;", "Lcom/kakao/keditor/plugin/attrs/AlignmentType;", "type", "", "toCdmValue", "(Lcom/kakao/keditor/plugin/attrs/AlignmentType;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "toGravity", "()I", "Landroid/widget/TextView;", "editText", "Lkotlin/L;", "into", "(Landroid/widget/TextView;)V", "next", "(Lcom/kakao/keditor/plugin/attrs/AlignmentType;)Lcom/kakao/keditor/plugin/attrs/Alignment;", "Companion", "Center", "Justify", "Left", "Right", "Lcom/kakao/keditor/plugin/attrs/Alignment$Center;", "Lcom/kakao/keditor/plugin/attrs/Alignment$Justify;", "Lcom/kakao/keditor/plugin/attrs/Alignment$Left;", "Lcom/kakao/keditor/plugin/attrs/Alignment$Right;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class Alignment implements ToStyle, Serializable {
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/Alignment$Center;", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "()V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Center extends Alignment {
        public static final Center INSTANCE;

        static {
            Center.INSTANCE = new Center();
        }

        private Center() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001A\u00020\bJ\u000E\u0010\t\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\bJ\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00060\u000BJ\u000E\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00060\u000BH\u0016¨\u0006\r"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/Alignment$Companion;", "Lcom/kakao/keditor/plugin/itemspec/EnumList;", "()V", "byNameText", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "name", "", "type", "Lcom/kakao/keditor/plugin/attrs/AlignmentType;", "defaultCDM", "textTypeSet", "", "typeSet", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion implements EnumList {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Alignment byNameText(String s, AlignmentType alignmentType0) {
            A.checkNotNullParameter(alignmentType0, "type");
            Alignment alignment0 = Center.INSTANCE;
            if(!A.areEqual(s, alignment0.toCdmValue(alignmentType0))) {
                alignment0 = Right.INSTANCE;
                if(!A.areEqual(s, alignment0.toCdmValue(alignmentType0))) {
                    alignment0 = Left.INSTANCE;
                    if(!A.areEqual(s, alignment0.toCdmValue(alignmentType0))) {
                        return Justify.INSTANCE;
                    }
                }
            }
            return alignment0;
        }

        public final String defaultCDM(AlignmentType alignmentType0) {
            A.checkNotNullParameter(alignmentType0, "type");
            return alignmentType0 instanceof Others ? "alignCenter" : "justify";
        }

        public final Set textTypeSet() {
            return T0.setOf(new String[]{"left", "right", "justify", "center"});
        }

        @Override  // com.kakao.keditor.plugin.itemspec.EnumList
        public Set typeSet() {
            return T0.setOf(new String[]{"alignLeft", "alignRight", "alignCenter"});
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/Alignment$Justify;", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "()V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Justify extends Alignment {
        public static final Justify INSTANCE;

        static {
            Justify.INSTANCE = new Justify();
        }

        private Justify() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/Alignment$Left;", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "()V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Left extends Alignment {
        public static final Left INSTANCE;

        static {
            Left.INSTANCE = new Left();
        }

        private Left() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/Alignment$Right;", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "()V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Right extends Alignment {
        public static final Right INSTANCE;

        static {
            Right.INSTANCE = new Right();
        }

        private Right() {
            super(null);
        }
    }

    public static final Companion Companion;

    static {
        Alignment.Companion = new Companion(null);
    }

    private Alignment() {
        super();
    }

    public Alignment(s s0) {
        this();
    }

    public final void into(TextView textView0) {
        A.checkNotNullParameter(textView0, "editText");
        textView0.setGravity(this.toGravity());
        if(Build.VERSION.SDK_INT >= 29) {
            if(this instanceof Justify) {
                textView0.setJustificationMode(1);
                return;
            }
            textView0.setJustificationMode(0);
        }
    }

    public final Alignment next(AlignmentType alignmentType0) {
        A.checkNotNullParameter(alignmentType0, "type");
        Alignment alignment0 = Center.INSTANCE;
        if(A.areEqual(this, alignment0)) {
            return Right.INSTANCE;
        }
        if(A.areEqual(this, Right.INSTANCE)) {
            return A.areEqual(alignmentType0, Text.INSTANCE) ? Justify.INSTANCE : Left.INSTANCE;
        }
        return A.areEqual(this, Justify.INSTANCE) ? Left.INSTANCE : alignment0;
    }

    public final String toCdmValue(AlignmentType alignmentType0) {
        A.checkNotNullParameter(alignmentType0, "type");
        if(A.areEqual(alignmentType0, Text.INSTANCE)) {
            String s = this.getClass().getSimpleName();
            A.checkNotNullExpressionValue(s, "getSimpleName(...)");
            String s1 = s.toLowerCase();
            A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
            return s1;
        }
        return A.areEqual(this, Justify.INSTANCE) ? "align" + Left.class.getSimpleName() : "align" + this.getClass().getSimpleName();
    }

    public final int toGravity() {
        if(this instanceof Center) {
            return 1;
        }
        if(this instanceof Right) {
            return 5;
        }
        return this instanceof Justify ? 0 : 3;
    }

    @Override
    public String toString() {
        String s = this.getClass().getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        return s;
    }

    @Override  // com.kakao.keditor.plugin.attrs.ToStyle
    public Style toStyle() {
        if(this instanceof Left) {
            return com.kakao.keditor.plugin.attrs.Style.Left.INSTANCE;
        }
        return this instanceof Right ? com.kakao.keditor.plugin.attrs.Style.Right.INSTANCE : com.kakao.keditor.plugin.attrs.Style.Center.INSTANCE;
    }
}

