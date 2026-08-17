
public class usingArray {
    int[] arr;
    int top;

    usingArray(int size){
        arr = new int[size];
        top = -1;
    }

    public void push(int value){
        if(top == arr.length-1){
            return;
        }
        top++;
        arr[top]=value;
    }

    public int pop(){
        if(top ==-1){
            return -1;
        }
        int value = arr[top];
        top--;
        return value;
    }

    public static void main(String[] args) {
        usingArray s = new usingArray(5);
        s.push(67);
        System.out.println(s.pop());
    }
}
