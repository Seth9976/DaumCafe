package androidx.glance.appwidget;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001F\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001F¨\u0006 "}, d2 = {"Landroidx/glance/appwidget/LayoutType;", "", "(Ljava/lang/String;I)V", "Row", "Column", "Box", "Text", "List", "CheckBox", "CheckBoxBackport", "Button", "Frame", "LinearProgressIndicator", "CircularProgressIndicator", "VerticalGridOneColumn", "VerticalGridTwoColumns", "VerticalGridThreeColumns", "VerticalGridFourColumns", "VerticalGridFiveColumns", "VerticalGridAutoFit", "Swtch", "SwtchBackport", "ImageCrop", "ImageFit", "ImageFillBounds", "ImageCropDecorative", "ImageFitDecorative", "ImageFillBoundsDecorative", "RadioButton", "RadioButtonBackport", "RadioRow", "RadioColumn", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class LayoutType extends Enum {
    private static final LayoutType[] $VALUES;
    public static final enum LayoutType Box;
    public static final enum LayoutType Button;
    public static final enum LayoutType CheckBox;
    public static final enum LayoutType CheckBoxBackport;
    public static final enum LayoutType CircularProgressIndicator;
    public static final enum LayoutType Column;
    public static final enum LayoutType Frame;
    public static final enum LayoutType ImageCrop;
    public static final enum LayoutType ImageCropDecorative;
    public static final enum LayoutType ImageFillBounds;
    public static final enum LayoutType ImageFillBoundsDecorative;
    public static final enum LayoutType ImageFit;
    public static final enum LayoutType ImageFitDecorative;
    public static final enum LayoutType LinearProgressIndicator;
    public static final enum LayoutType List;
    public static final enum LayoutType RadioButton;
    public static final enum LayoutType RadioButtonBackport;
    public static final enum LayoutType RadioColumn;
    public static final enum LayoutType RadioRow;
    public static final enum LayoutType Row;
    public static final enum LayoutType Swtch;
    public static final enum LayoutType SwtchBackport;
    public static final enum LayoutType Text;
    public static final enum LayoutType VerticalGridAutoFit;
    public static final enum LayoutType VerticalGridFiveColumns;
    public static final enum LayoutType VerticalGridFourColumns;
    public static final enum LayoutType VerticalGridOneColumn;
    public static final enum LayoutType VerticalGridThreeColumns;
    public static final enum LayoutType VerticalGridTwoColumns;

    private static final LayoutType[] $values() [...] // Inlined contents

    static {
        LayoutType.Row = new LayoutType("Row", 0);
        LayoutType.Column = new LayoutType("Column", 1);
        LayoutType.Box = new LayoutType("Box", 2);
        LayoutType.Text = new LayoutType("Text", 3);
        LayoutType.List = new LayoutType("List", 4);
        LayoutType.CheckBox = new LayoutType("CheckBox", 5);
        LayoutType.CheckBoxBackport = new LayoutType("CheckBoxBackport", 6);
        LayoutType.Button = new LayoutType("Button", 7);
        LayoutType.Frame = new LayoutType("Frame", 8);
        LayoutType.LinearProgressIndicator = new LayoutType("LinearProgressIndicator", 9);
        LayoutType.CircularProgressIndicator = new LayoutType("CircularProgressIndicator", 10);
        LayoutType.VerticalGridOneColumn = new LayoutType("VerticalGridOneColumn", 11);
        LayoutType.VerticalGridTwoColumns = new LayoutType("VerticalGridTwoColumns", 12);
        LayoutType.VerticalGridThreeColumns = new LayoutType("VerticalGridThreeColumns", 13);
        LayoutType.VerticalGridFourColumns = new LayoutType("VerticalGridFourColumns", 14);
        LayoutType.VerticalGridFiveColumns = new LayoutType("VerticalGridFiveColumns", 15);
        LayoutType.VerticalGridAutoFit = new LayoutType("VerticalGridAutoFit", 16);
        LayoutType.Swtch = new LayoutType("Swtch", 17);
        LayoutType.SwtchBackport = new LayoutType("SwtchBackport", 18);
        LayoutType.ImageCrop = new LayoutType("ImageCrop", 19);
        LayoutType.ImageFit = new LayoutType("ImageFit", 20);
        LayoutType.ImageFillBounds = new LayoutType("ImageFillBounds", 21);
        LayoutType.ImageCropDecorative = new LayoutType("ImageCropDecorative", 22);
        LayoutType.ImageFitDecorative = new LayoutType("ImageFitDecorative", 23);
        LayoutType.ImageFillBoundsDecorative = new LayoutType("ImageFillBoundsDecorative", 24);
        LayoutType.RadioButton = new LayoutType("RadioButton", 25);
        LayoutType.RadioButtonBackport = new LayoutType("RadioButtonBackport", 26);
        LayoutType.RadioRow = new LayoutType("RadioRow", 27);
        LayoutType.RadioColumn = new LayoutType("RadioColumn", 28);
        LayoutType.$VALUES = new LayoutType[]{LayoutType.Row, LayoutType.Column, LayoutType.Box, LayoutType.Text, LayoutType.List, LayoutType.CheckBox, LayoutType.CheckBoxBackport, LayoutType.Button, LayoutType.Frame, LayoutType.LinearProgressIndicator, LayoutType.CircularProgressIndicator, LayoutType.VerticalGridOneColumn, LayoutType.VerticalGridTwoColumns, LayoutType.VerticalGridThreeColumns, LayoutType.VerticalGridFourColumns, LayoutType.VerticalGridFiveColumns, LayoutType.VerticalGridAutoFit, LayoutType.Swtch, LayoutType.SwtchBackport, LayoutType.ImageCrop, LayoutType.ImageFit, LayoutType.ImageFillBounds, LayoutType.ImageCropDecorative, LayoutType.ImageFitDecorative, LayoutType.ImageFillBoundsDecorative, LayoutType.RadioButton, LayoutType.RadioButtonBackport, LayoutType.RadioRow, LayoutType.RadioColumn};
    }

    private LayoutType(String s, int v) {
        super(s, v);
    }

    public static LayoutType valueOf(String s) {
        return (LayoutType)Enum.valueOf(LayoutType.class, s);
    }

    public static LayoutType[] values() {
        return (LayoutType[])LayoutType.$VALUES.clone();
    }
}

