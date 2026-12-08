class Solution {
    public List<List<Integer>> generate(int numRows) {
        int i;
          List<List<Integer>>anslist=new ArrayList<>();
        for(i=1;i<=numRows;i++){
         anslist.add(Perrow(i));
        }
       return anslist;
    }

        

        public List<Integer>Perrow(int row){
            int r=row-1;
             ArrayList<Integer>list=new ArrayList<>();
             int i;
             long ans=1;
             for(i=0;i<row;i++){
                list.add((int)ans);
                ans=ans*r/(i+1);
                r--;
             }
             return list;
        }
}