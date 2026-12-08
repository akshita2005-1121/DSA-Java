class Solution {
    public List<Integer> getRow(int rowIndex) {
        ArrayList<Integer>list=new ArrayList<>();
        int i;
        int r=rowIndex;
        long ans=1;
        for(i=0;i<=rowIndex;i++){
        list.add((int)ans);
        ans=ans*r/(i+1);
        r--;
        }
        return list;
        
    }
}