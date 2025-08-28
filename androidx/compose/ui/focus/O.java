package androidx.compose.ui.focus;

public final class o {
    public static final int $stable = 8;
    public final FocusProperties a;

    public o() {
        this(new FocusPropertiesImpl());
    }

    public o(FocusProperties focusProperties0) {
        super();
        this.a = focusProperties0;
    }

    public final FocusRequester getDown() {
        return this.a.getDown();
    }

    public final FocusRequester getEnd() {
        return this.a.getEnd();
    }

    public final FocusRequester getLeft() {
        return this.a.getLeft();
    }

    public final FocusRequester getNext() {
        return this.a.getNext();
    }

    public final FocusRequester getPrevious() {
        return this.a.getPrevious();
    }

    public final FocusRequester getRight() {
        return this.a.getRight();
    }

    public final FocusRequester getStart() {
        return this.a.getStart();
    }

    public final FocusRequester getUp() {
        return this.a.getUp();
    }

    public final void setDown(FocusRequester focusRequester0) {
        this.a.setDown(focusRequester0);
    }

    public final void setEnd(FocusRequester focusRequester0) {
        this.a.setEnd(focusRequester0);
    }

    public final void setLeft(FocusRequester focusRequester0) {
        this.a.setLeft(focusRequester0);
    }

    public final void setNext(FocusRequester focusRequester0) {
        this.a.setNext(focusRequester0);
    }

    public final void setPrevious(FocusRequester focusRequester0) {
        this.a.setPrevious(focusRequester0);
    }

    public final void setRight(FocusRequester focusRequester0) {
        this.a.setRight(focusRequester0);
    }

    public final void setStart(FocusRequester focusRequester0) {
        this.a.setStart(focusRequester0);
    }

    public final void setUp(FocusRequester focusRequester0) {
        this.a.setUp(focusRequester0);
    }
}

