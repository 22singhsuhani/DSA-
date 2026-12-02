class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans= new ArrayList<>();

        for(int i=0;i<numRows;i++){
            ans.add(getrow(i));
        }

        return ans;
    }
public List<Integer>getrow(int n){
    List<Integer> row=new ArrayList<>();
    if(n==0){
        row.add(1);
        return row;
    }
    List<Integer>prev =getrow(n-1);
    row.add(1);
    for(int i=1;i<n;i++){
        row.add(prev.get(i-1)+prev.get(i));
    }
    row.add(1);
    return row;
    }
       

}