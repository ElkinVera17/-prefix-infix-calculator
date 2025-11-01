package Model;

public class StackNode {
    private Object element;
    private StackNode next;

    // Constructor
    StackNode(Object x) {
        element = x;
        next = null;
    }

    public StackNode(Object element, StackNode next) {
        this.element = element;
        this.next = next;
    }

    // Setters and Getters
    public Object getElement() {
        return element;
    }

    public void setElement(Object element) {
        this.element = element;
    }

    public StackNode getNext() {
        return next;
    }

    public void setNext(StackNode next) {
        this.next = next;
    }
}
