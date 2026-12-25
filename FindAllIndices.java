import java.util.*;
class Main{
    public static void main(String[] args){
        int[] arr = {3,4,3,6,54,48};
        System.out.println(findAllIndexarg(arr,3,0,new ArrayList<>()));
        System.out.println(findAllIndex(arr,3,0));
        
    }
    
    static ArrayList<Integer> findAllIndexarg(int[] arr,int target,int index,ArrayList<Integer> list){
        if(index == arr.length){
            return list;
        }
        if(arr[index] == target){ 
            list.add(index);
        }
        return findAllIndexarg(arr,target,index + 1,list);
        
    }
    static ArrayList<Integer> findAllIndex(int[] arr,int target,int index){
        ArrayList<Integer> list = new ArrayList<>();
        if(index == arr.length){
            return list;
        }
        if(arr[index] == target){ 
            list.add(index);
        }
        ArrayList<Integer> belowcallsvalues = findAllIndex(arr,target,index + 1);
        list.addAll(belowcallsvalues);
        return list;
        
    }
}
