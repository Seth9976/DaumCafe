package androidx.compose.material3;

public final class m {
    public static final int $stable;
    public final SheetState a;
    public final SnackbarHostState b;

    public m(SheetState sheetState0, SnackbarHostState snackbarHostState0) {
        super();
        this.a = sheetState0;
        this.b = snackbarHostState0;
    }

    public final SheetState getBottomSheetState() {
        return this.a;
    }

    public final SnackbarHostState getSnackbarHostState() {
        return this.b;
    }
}

