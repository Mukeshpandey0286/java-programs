package DSA.Stack.Implementation;

public class DynamicStack extends Stack {

    public DynamicStack(){
        super();//it will call the parent class {stack} empty constructur
    }

    public DynamicStack(int size){
        super(size); //it will call the parent class {stack} pramiterized constructur
    }

    @Override 
    public void push(int x) throws Exception{
        if (this.isFull()) {
            int temp[] = new int[arr.length * 2];//expend the old array size by twice
            int j =0;
            for(int i : arr){
                temp[j] = i;
            }
            arr = temp;
        }
        super.push(x);
    }
}
