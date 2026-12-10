class Solution {
    public List<List<Integer>> generate(int numRows) {
        int i;
        List<List<Integer>>anslist=new ArrayList<>();
        for(i=1;i<=numRows;i++){
            anslist.add(Rowgenerator(i));
        }
  return anslist;
        }

public List<Integer> Rowgenerator(int row){
    long ans=1;
    int r=row-1;
    int i;
    ArrayList<Integer>list=new ArrayList<>();
    for(i=0;i<row;i++){
        list.add((int)ans);
        ans=ans*r/(i+1);
        r--;
    }
    return list;
}


}