package STACKS;
import java .util.Stack;
public class TrappingrainwaterIII {
    public static int trap(int[] heights){
        Stack<Integer> s = new Stack<>();
        int trapped_water = 0;
        for(int i = 0; i < heights.length; i++){
            while (!s.isEmpty() && (heights[s.peek()] < heights[i])) {
                int top = heights[s.peek()];
                s.pop();
                if(s.isEmpty()){
                    break;
                }
                int width = i - s.peek() - 1;
                int height = Math.min(heights[i], heights[s.peek()]) - top;
                trapped_water += height * width;
            }
            s.push(i);
        }
        return trapped_water;
    }
    public static void main(String[] args) {
        int[] heights = {7,0,4,2,5,0,6,4,0,5};
        System.out.println(trap(heights));
    }
}
