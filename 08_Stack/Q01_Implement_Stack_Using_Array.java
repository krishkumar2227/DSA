
  public class Q01_Implement_Stack_Using_Array {
    public static class myStack {
        public int[] arr;
        public int capacity;
        public int top;

        public myStack(int capacity) {
            this.capacity = capacity;
            this.arr = new int[capacity];
            this.top = -1;
        }

        public void push(int value) {
            if (top == capacity - 1) {
                System.out.println("Stack overflow");
            } else {
                top++;
                arr[top] = value;
            }
        }

        public void pop() {
            if (top == -1) {
                System.out.println("Stack underflow");
            } else {
                top--;
            }
        }

        public int getSize() {
            return top + 1;
        }

        public int peek() {
            if (top == -1) {
                System.out.println("Stack is empty");
                return -1;
            }
            return arr[top];
        }

        public boolean isEmpty() {
            return top == -1;
        }
    }

    public static void main(String[] args) {

        myStack st = new myStack(3);

        st.push(10);

        System.out.println(st.peek());
    }
}

