package Model;

public class StackList {
    private StackNode top;

    public StackList() {
        top = null;
    }

    public void pushStack(Object element) {
        StackNode newNode = new StackNode(element);
        newNode.setNext(top);
        top = newNode;
    }

    // Verify if the stack has elements
    public boolean isEmpty() {
        return top == null;
    }

    // Operation that deletes from the stack
    public Object popStack() throws Exception {
        if (isEmpty()) {
            throw new Exception("Empty stack, cannot pop. / Pila vacía, no se puede extraer.");
        }
        Object aux = top.getElement();
        top = top.getNext();
        return aux;
    }

    public Object topStack() throws Exception {
        if (isEmpty()) {
            throw new Exception("Empty stack, cannot read top. / Pila vacía, no se puede leer cima.");
        }
        return top.getElement();
    }

    public StackNode topStackNode() {
        StackNode aux = null;
        if (!isEmpty()) {
            aux = top;
        }
        return aux;
    }

    public void clearStack() {
        top = null;
    }
}