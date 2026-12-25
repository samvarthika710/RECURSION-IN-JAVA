import java.util.ArrayList;
class Main{
    public static void main(String[] args){
        int[] arr = {4,6,74,6,4,5};
        System.out.println(linear(arr,4,0));
        System.out.println(firstindexlinear(arr,4,0));
        System.out.println(lastindexlinear(arr,4,arr.length - 1));
        allindexlinear(arr,4,0);
        System.out.println(list);
    }
    static boolean linear(int[] arr,int target,int index){
        if(index == arr.length){
            return false;
        }
        return (arr[index] == target) || linear(arr,target,index + 1);
    }
    static int firstindexlinear(int[] arr,int target,int index){
        if(index == arr.length){
            return -1;
        }
        if(arr[index] == target){ 
            return index;
        }else{
            return firstindexlinear(arr,target,index + 1);
        }
    }
    static int lastindexlinear(int[] arr,int target,int index){
        if(index == -1){
            return -1;
        }
        if(arr[index] == target){ 
            return index;
        }else{
            return lastindexlinear(arr,target,index - 1);
        }
    }
    
    static ArrayList<Integer> list = new ArrayList<>();
    static void allindexlinear(int[] arr,int target,int index){
        if(index == arr.length){
            return;
        }
        if(arr[index] == target){ 
            list.add(index);
        }
        allindexlinear(arr,target,index + 1);
        
    }
    
    
}
