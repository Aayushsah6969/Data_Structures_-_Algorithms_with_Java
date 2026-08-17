import java.util.ArrayList;
public class StackUsingArrayList {
    ArrayList<Integer> stack = new ArrayList<>();

    public void push(int value){
        stack.add(value);
    }
    public int pop(){
        if(stack.isEmpty()){
            return -1;
        }
        return stack.get(stack.size()-1);
    }
}
